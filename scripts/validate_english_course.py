#!/usr/bin/env python3
"""Validador do curso de inglês (regras de 31/12/2026, correção do Marcos
depois de conferir o Level 0: aulas curtas, sem explicação por palavra e
Desafio de cenas com uma cena só).

Rejeita (erro = não publica):
  - Desafio de cenas com cena única (ou 0/2 cenas; mínimo 3, meta 5;
    3-4 só com belowTargetReason registrado, reportado como alerta);
  - cena com videoId fora do formato, corte inválido/implausível,
    transcrição ou tradução vazia, corte repetido do mesmo vídeo;
  - palavra sem explicação própria (words[].usageNote < 250 caracteres);
  - aula curta: profundidade didática < 530 caracteres por palavra
    ensinada (75% da referência do Level 0 corrigido, ~710/palavra;
    medido só no conteúdo didático, sem caminhos de áudio/fontes);
  - explanationSection sem intro/caution substantivos ou sem rows;
  - áudio referenciado (palavra, exemplo, row, diálogo) ausente no repo;
  - aula sem Fontes.

Uso:
  validate_english_course.py                  # curso inteiro (dívida
                                              # retroativa aparece como erro)
  validate_english_course.py --level 0        # só um nível (portão de
                                              # publicação da correção)
  validate_english_course.py --level 0 --course caminho/course.json

Código de saída != 0 quando há erro. Alertas (3-4 cenas com motivo,
usageNote repetida) são reportados e não bloqueiam sozinhos.
A auditoria de vocabulário conhecido continua em
scripts/audit_english_known_vocab.py (obrigatória, separada).
"""
import argparse
import json
import re
import sys
from pathlib import Path

REPO = Path(__file__).resolve().parent.parent
TARGET_SCENES = 5
MIN_SCENES = 3
MIN_USAGE_NOTE = 250
MIN_DIDACTIC_PER_WORD = 530
MIN_INTRO = 300
MIN_CAUTION = 150
MIN_ROWS = 4
YOUTUBE_ID = re.compile(r"^[A-Za-z0-9_-]{6,20}$")


def didactic_chars(les):
    parts = [les.get("explanation", ""), les.get("reviewChallenge", "")]
    for w in les.get("words", []):
        parts += [w.get("en", ""), w.get("translation", ""),
                  w.get("example", ""), w.get("exampleTranslation", ""),
                  w.get("mouthTip", ""), w.get("usageNote", "")]
    es = les.get("explanationSection") or {}
    parts += [es.get("intro", ""), es.get("caution", "")]
    for r in es.get("rows", []):
        parts += [r.get("en", ""), r.get("translation", "")]
    if es.get("example"):
        parts += [es["example"].get("en", ""),
                  es["example"].get("translation", "")]
    for p in les.get("practice", []):
        parts += [p.get("sentence", ""), p.get("translation", ""),
                  p.get("feedbackCorrect", ""), p.get("feedbackWrong", "")]
        parts += p.get("options", [])
    for ln in (les.get("dialogue") or {}).get("lines", []):
        parts += [ln.get("en", ""), ln.get("translation", "")]
    return sum(len(p or "") for p in parts)


def audio_refs(les):
    refs = []
    for w in les.get("words", []):
        refs += [w.get("audio", ""), w.get("exampleAudio", "")]
    es = les.get("explanationSection") or {}
    for r in es.get("rows", []):
        refs.append(r.get("audio", ""))
    if es.get("example"):
        refs.append(es["example"].get("audio", ""))
    dlg = les.get("dialogue") or {}
    if dlg.get("lines"):
        refs.append(dlg.get("audio", ""))
    for ln in dlg.get("lines", []):
        refs.append(ln.get("audio", ""))
    return refs


def validate(course, levels=None, repo=REPO):
    errors, warnings = [], []
    for lv in course.get("levels", []):
        if levels is not None and lv.get("number") not in levels:
            continue
        for les in lv.get("lessons", []):
            lid = les.get("id", "?")
            words = les.get("words", [])
            notes = []
            for w in words:
                note = (w.get("usageNote") or "").strip()
                notes.append(note)
                if len(note) < MIN_USAGE_NOTE:
                    errors.append(
                        f"{lid} word[{w.get('en')}]: usageNote com "
                        f"{len(note)} caracteres (mínimo {MIN_USAGE_NOTE}) "
                        f"— palavra sem explicação própria")
            seen = {}
            for w, note in zip(words, notes):
                if note and note in seen:
                    warnings.append(
                        f"{lid} word[{w.get('en')}]: usageNote idêntica à "
                        f"de [{seen[note]}] (genérica?)")
                elif note:
                    seen[note] = w.get("en")
            if words:
                per_word = didactic_chars(les) / len(words)
                if per_word < MIN_DIDACTIC_PER_WORD:
                    errors.append(
                        f"{lid}: aula curta — {per_word:.0f} caracteres "
                        f"didáticos/palavra (piso {MIN_DIDACTIC_PER_WORD})")
            es = les.get("explanationSection") or {}
            if len(es.get("intro", "")) < MIN_INTRO:
                errors.append(f"{lid}: explanationSection.intro abaixo do "
                              f"piso ({len(es.get('intro', ''))} < {MIN_INTRO})")
            if len(es.get("caution", "")) < MIN_CAUTION:
                errors.append(f"{lid}: explanationSection.caution abaixo do "
                              f"piso ({len(es.get('caution', ''))} < {MIN_CAUTION})")
            if len(es.get("rows", [])) < MIN_ROWS:
                errors.append(f"{lid}: explanationSection.rows = "
                              f"{len(es.get('rows', []))} (mínimo {MIN_ROWS})")
            if not les.get("sources"):
                errors.append(f"{lid}: sem Fontes")
            for ref in audio_refs(les):
                if not ref:
                    errors.append(f"{lid}: referência de áudio vazia")
                elif not (repo / ref).is_file():
                    errors.append(f"{lid}: áudio referenciado ausente: {ref}")
        for node in lv.get("nodes", []):
            if node.get("type") != "scene_challenge":
                continue
            nid = node.get("id", "?")
            challenge = node.get("sceneChallenge") or {}
            scenes = challenge.get("scenes", [])
            if len(scenes) == 1:
                errors.append(f"{nid}: Desafio de cenas com CENA ÚNICA "
                              f"(meta {TARGET_SCENES}, mínimo {MIN_SCENES})")
            elif len(scenes) < MIN_SCENES:
                errors.append(f"{nid}: Desafio de cenas com {len(scenes)} "
                              f"cena(s) (mínimo {MIN_SCENES})")
            elif len(scenes) < TARGET_SCENES:
                reason = (challenge.get("belowTargetReason") or "").strip()
                if reason:
                    warnings.append(f"{nid}: {len(scenes)} cenas (abaixo da "
                                    f"meta {TARGET_SCENES}) com motivo "
                                    f"registrado")
                else:
                    errors.append(f"{nid}: {len(scenes)} cenas (abaixo da "
                                  f"meta {TARGET_SCENES}) sem "
                                  f"belowTargetReason registrado")
            cuts = set()
            for s in scenes:
                vid = s.get("videoId", "")
                if not YOUTUBE_ID.match(vid or ""):
                    errors.append(f"{nid}: videoId inválido: {vid!r}")
                start, end = s.get("startSeconds"), s.get("endSeconds")
                if (not isinstance(start, (int, float))
                        or not isinstance(end, (int, float))
                        or start < 0 or end <= start
                        or not 0.4 <= end - start <= 30):
                    errors.append(f"{nid}: corte inválido {vid} "
                                  f"{start}..{end}")
                if not (s.get("transcript") or "").strip():
                    errors.append(f"{nid}: cena {vid} sem transcrição")
                if not (s.get("translation") or "").strip():
                    errors.append(f"{nid}: cena {vid} sem tradução")
                cut = (vid, round(start or 0, 1), round(end or 0, 1))
                if cut in cuts:
                    errors.append(f"{nid}: corte repetido {vid} "
                                  f"{start}..{end}")
                cuts.add(cut)
    return errors, warnings


def main():
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("--course", default=str(REPO / "content/english/course.json"))
    ap.add_argument("--level", type=int, action="append", dest="levels",
                    help="validar só este nível (repetível)")
    args = ap.parse_args()
    course = json.load(open(args.course))
    errors, warnings = validate(course, levels=args.levels)
    scope = (f"nível(is) {args.levels}" if args.levels else "curso inteiro")
    for w in warnings:
        print(f"ALERTA {w}")
    for e in errors:
        print(f"ERRO {e}")
    print(f"Validador inglês ({scope}): {len(errors)} erro(s), "
          f"{len(warnings)} alerta(s)")
    return 1 if errors else 0


if __name__ == "__main__":
    sys.exit(main())
