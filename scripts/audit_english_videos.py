#!/usr/bin/env python3
"""
Audita todos os vídeos do YouTube do curso de inglês (Desafio de cenas +
Material sugerido) quanto a existência, embed permitido e disponibilidade
regional no Brasil.

Origem (31/12/2026): Marcos abriu a cena 4 de "Cenas · O dia a dia"
(Nível 0) e o YouTube mostrou que o vídeo não foi disponibilizado no país
dele. O vídeo era do canal oficial Friends (Warner), com bloqueio regional
para o Brasil — mas o oEmbed respondia 200, porque oEmbed só prova que o
vídeo existe e aceita embed, não que ele toca no Brasil. A curadoria só
verificava oEmbed/legenda; esta auditoria fecha esse buraco.

Método:
1. oEmbed oficial: vídeo existe, é público e aceita embed (401/404 =
   removido, privado ou embed proibido).
2. Disponibilidade no Brasil: YouTube Data API v3
   `videos.list?part=contentDetails,status` —
   `contentDetails.regionRestriction` (allowed/blocked) e
   `status.embeddable`. Requer chave em YOUTUBE_API_KEY (gratuita, projeto
   Google Cloud do Marcos; nunca commitar a chave).
3. Sem chave: canais sabidamente com bloqueio regional no Brasil entram
   numa blocklist (BLOCKED_CHANNELS) e qualquer vídeo deles reprova.
   Vídeo fora da blocklist sem checagem de região fica "regiao_nao_verificada"
   — com --strict isso reprova: cena nova só entra com região verificada.

Uso:
  python3 scripts/audit_english_videos.py [--strict] [--json saida.json]
  YOUTUBE_API_KEY=... python3 scripts/audit_english_videos.py --strict

Reauditoria periódica: bloqueio regional pode surgir depois da publicação
(direitos mudam). Rodar a cada nível novo e ao menos 1x/mês no catálogo.
"""

from __future__ import annotations

import argparse
import json
import os
import sys
import urllib.error
import urllib.parse
import urllib.request
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path

COURSE = Path(__file__).resolve().parent.parent / "content" / "english" / "course.json"
COUNTRY = "BR"

# Canais cujos vídeos são bloqueados no Brasil (confirmado em aparelho no BR).
# Friends (Warner): y8QEATxV-8M bloqueado no BR em 31/12/2026, oEmbed 200.
BLOCKED_CHANNELS = {"Friends", "Free Documentary Nature"}


def collect_refs(course: dict) -> list[tuple[str, str]]:
    refs: list[tuple[str, str]] = []
    for lv in course.get("levels", []):
        for node in lv.get("nodes", []):
            if node.get("type") == "scene_challenge":
                for scene in node.get("sceneChallenge", {}).get("scenes", []):
                    if scene.get("videoId"):
                        refs.append((scene["videoId"], f"L{lv['number']} {node['id']}"))
        for lesson in lv.get("lessons", []):
            material = lesson.get("suggestedMaterial") or {}
            for video in material.get("videos", []):
                if video.get("videoId"):
                    refs.append((video["videoId"], f"L{lv['number']} {lesson['id']} material"))
    return refs


def http_json(url: str) -> tuple[int, dict | None]:
    req = urllib.request.Request(url, headers={"User-Agent": "Mimesis-Video-Audit/1.0"})
    try:
        with urllib.request.urlopen(req, timeout=20) as resp:
            return resp.status, json.loads(resp.read().decode("utf-8"))
    except urllib.error.HTTPError as e:
        return e.code, None
    except (urllib.error.URLError, TimeoutError, OSError, ValueError):
        return 0, None


def check_oembed(video_id: str) -> dict:
    watch = f"https://www.youtube.com/watch?v={video_id}"
    url = "https://www.youtube.com/oembed?url=" + urllib.parse.quote(watch, safe="") + "&format=json"
    status, data = http_json(url)
    if status == 200 and data:
        return {"oembed": 200, "title": data.get("title"), "channel": data.get("author_name")}
    return {"oembed": status, "title": None, "channel": None}


def check_region_data_api(video_ids: list[str], api_key: str) -> dict[str, dict]:
    """regionRestriction + embeddable via Data API v3 (50 ids por chamada)."""
    results: dict[str, dict] = {}
    for i in range(0, len(video_ids), 50):
        batch = video_ids[i : i + 50]
        params = urllib.parse.urlencode(
            {"part": "contentDetails,status", "id": ",".join(batch), "key": api_key}
        )
        status, data = http_json(f"https://www.googleapis.com/youtube/v3/videos?{params}")
        if status != 200 or not data:
            for vid in batch:
                results[vid] = {"region": "erro_api", "embeddable": None}
            continue
        found = {item["id"]: item for item in data.get("items", [])}
        for vid in batch:
            item = found.get(vid)
            if not item:  # removido/privado: não volta na listagem
                results[vid] = {"region": "nao_encontrado", "embeddable": False}
                continue
            restriction = item.get("contentDetails", {}).get("regionRestriction") or {}
            allowed = restriction.get("allowed")
            blocked = restriction.get("blocked")
            if allowed is not None:
                region = "ok" if COUNTRY in allowed else "bloqueado_br"
            elif blocked is not None:
                region = "bloqueado_br" if COUNTRY in blocked else "ok"
            else:
                region = "ok"
            results[vid] = {
                "region": region,
                "embeddable": item.get("status", {}).get("embeddable"),
            }
    return results


def check_region_polsy(video_id: str) -> str:
    """Fallback sem chave: polsy.org.uk consulta a Data API com a chave dele
    e expõe os países bloqueados. Baixo volume, com cache do chamador."""
    import re as _re
    url = "https://polsy.org.uk/stuff/ytrestrict.cgi?" + urllib.parse.urlencode(
        {"agreed": "on", "ytid": video_id})
    req = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0"})
    try:
        with urllib.request.urlopen(req, timeout=30) as resp:
            body = resp.read().decode("utf-8", "replace")
    except (urllib.error.URLError, TimeoutError, OSError):
        return "erro_rede"
    if "Video does not exist" in body:
        return "nao_encontrado"
    if "Video is unrestricted" in body:
        return "ok"
    if _re.search(r"BRA:\s*\{\s*fillKey:\s*'Disallowed'", body):
        return "bloqueado_br"
    if "fillKey: 'Disallowed'" in body:
        return "ok"
    return "nao_reconhecido"


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--strict", action="store_true",
                        help="reprova também vídeo sem região verificada (portão de publicação)")
    parser.add_argument("--json", default=None, help="grava o relatório completo neste arquivo")
    parser.add_argument("--course", default=str(COURSE))
    args = parser.parse_args()

    course = json.loads(Path(args.course).read_text(encoding="utf-8"))
    refs = collect_refs(course)
    locations: dict[str, list[str]] = {}
    for vid, where in refs:
        locations.setdefault(vid, []).append(where)
    video_ids = sorted(locations)

    api_key = os.environ.get("YOUTUBE_API_KEY", "").strip()
    if api_key:
        region = check_region_data_api(video_ids, api_key)
    else:
        with ThreadPoolExecutor(4) as pool:
            region = {vid: {"region": r, "embeddable": None}
                      for vid, r in zip(video_ids, pool.map(check_region_polsy, video_ids))}

    with ThreadPoolExecutor(12) as pool:
        oembeds = dict(zip(video_ids, pool.map(check_oembed, video_ids)))
    report = []
    failures = []
    for vid in video_ids:
        entry = {"videoId": vid, "refs": len(locations[vid]), "locations": locations[vid]}
        entry.update(oembeds[vid])
        if entry["oembed"] != 200:
            entry["verdict"] = "removido_ou_embed_proibido"
        elif entry.get("channel") in BLOCKED_CHANNELS:
            entry["verdict"] = "bloqueado_br_canal_conhecido"
        elif vid in region:
            entry.update(region[vid])
            if region[vid]["region"] == "bloqueado_br":
                entry["verdict"] = "bloqueado_br"
            elif region[vid]["region"] != "ok" or region[vid]["embeddable"] is False:
                entry["verdict"] = "indisponivel"
            else:
                entry["verdict"] = "ok"
        else:
            entry["verdict"] = "regiao_nao_verificada"
        report.append(entry)
        if entry["verdict"] not in ("ok",) and (args.strict or entry["verdict"] != "regiao_nao_verificada"):
            failures.append(entry)

    ok = sum(1 for e in report if e["verdict"] == "ok")
    unverified = sum(1 for e in report if e["verdict"] == "regiao_nao_verificada")
    print(f"Vídeos únicos: {len(report)} ({len(refs)} referências) · ok: {ok} · "
          f"região não verificada: {unverified} · reprovados: {len(failures)}")
    if not api_key:
        print("Sem YOUTUBE_API_KEY: região conferida via polsy.org.uk (fallback sem chave). "
              "Para o portão em lote, defina a chave (Data API v3, gratuita).")
    for e in failures:
        print(f"[{e['verdict']}] {e['videoId']} · {e.get('channel')} · {e.get('title')} · "
              f"{e['refs']} cena(s): {', '.join(e['locations'][:4])}")
    if args.json:
        Path(args.json).write_text(json.dumps(report, ensure_ascii=False, indent=1), encoding="utf-8")
        print(f"Relatório em {args.json}")
    return 1 if failures else 0


if __name__ == "__main__":
    raise SystemExit(main())
