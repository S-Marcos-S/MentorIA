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
  - diálogo sem voices com voz distinta por lado presente nas falas, ou
    sem repeatPause com uma pausa de repetição por fala entre 2,0s e
    5,0s (regra do Marcos, 31/12/2026; protocolo, seção 14);
  - aula sem Fontes.

Pronúncia tocável (regra do Marcos, 31/12/2026; protocolo, seção 15):
toda palavra solta e toda frase em inglês nas explicações são tocáveis
em TTS simples estilo Google Tradutor (Piper en_US-amy-medium;
proibido humanizar/processar -- rejeição do Marcos em 31/12/2026),
com áudios deduplicados no registro
content/english/pronunciation.json (gerado em lotes por nível por
scripts/build_english_pronunciation.py). Como o registro ainda está
sendo gerado em lotes, essa checagem NÃO reprova por padrão: sem flag
ela é só um aviso resumido do que falta no escopo validado. Com
--pronunciation ela vira erro (portão de publicação de nível cujo lote
já foi gerado): registro ausente/inválido, voice diferente de
piper:en_US-amy-medium, palavra de card (words[].en) fora de words, frase
estruturada (explanationSection.rows[].en, explanationSection.example.en
e words[].example) fora de phrases, ou entrada sem áudio no caminho
R2 pron2/ (áudio de pronúncia mora só no R2/Cloudflare, nunca no
repositório Git -- decisão do Marcos, 31/12/2026). A chave é a mesma normalização do gerador: minúsculas, apóstrofo
tipográfico -> ', espaços colapsados, pontuação das bordas removida.

Uso:
  validate_english_course.py                  # curso inteiro (dívida
                                              # retroativa aparece como erro)
  validate_english_course.py --level 0        # só um nível (portão de
                                              # publicação da correção)
  validate_english_course.py --level 0 --course caminho/course.json
  validate_english_course.py --level 0 --pronunciation
                                              # + portão da pronúncia
                                              # tocável (erro, não aviso)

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
MIN_REPEAT_PAUSE = 2.0
MAX_REPEAT_PAUSE = 5.0
PRONUNCIATION_VOICE = "piper:en_US-amy-medium"  # TTS simples estilo Google Tradutor
PRONUNCIATION_REGISTRY = "content/english/pronunciation.json"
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


def validate_dialogue(les, lid, errors):
    """Diálogo: voz distinta por lado + pausa de repetição por fala.

    Regra do Marcos (31/12/2026, protocolo seção 14): cada lado presente
    nas falas tem voz própria e consistente (dialogue.voices, lado ->
    voice id, sem repetir voice id entre lados) e dialogue.repeatPause
    traz pausesSeconds com uma pausa por fala, cada uma entre 2,0s e
    5,0s (pausa = duração da fala, limitada a essa faixa).
    """
    dlg = les.get("dialogue")
    if not dlg:
        return
    if not isinstance(dlg, dict):
        errors.append(f"{lid}: dialogue inválido (esperado objeto com "
                      f"lines, voices e repeatPause)")
        return
    lines = dlg.get("lines") or []
    if not lines:
        return
    sides = []
    for i, ln in enumerate(lines, 1):
        side = (ln or {}).get("side")
        if not side:
            errors.append(f"{lid}: diálogo fala {i} sem side "
                          f"(lado/personagem)")
        elif side not in sides:
            sides.append(side)
    voices = dlg.get("voices")
    if not isinstance(voices, dict) or not voices:
        errors.append(f"{lid}: diálogo sem dialogue.voices "
                      f"(mapa lado -> voice id; lados nas falas: "
                      f"{', '.join(sides) or '?'})")
    else:
        by_voice = {}
        for side in sides:
            voice = voices.get(side)
            if not isinstance(voice, str) or not voice.strip():
                errors.append(f"{lid}: diálogo sem voz para o lado "
                              f"'{side}' em dialogue.voices")
            elif voice in by_voice:
                errors.append(f"{lid}: diálogo com a mesma voz "
                              f"({voice}) para os lados "
                              f"'{by_voice[voice]}' e '{side}' — cada "
                              f"lado/personagem precisa de voz distinta")
            else:
                by_voice[voice] = side
    repeat = dlg.get("repeatPause")
    if not isinstance(repeat, dict):
        errors.append(f"{lid}: diálogo sem dialogue.repeatPause "
                      f"(pausa de repetição após cada fala)")
        return
    if repeat.get("rule") != "line-duration-clamped":
        errors.append(f"{lid}: dialogue.repeatPause.rule = "
                      f"{repeat.get('rule')!r} (esperado "
                      f"'line-duration-clamped')")
    if (repeat.get("minSeconds") != MIN_REPEAT_PAUSE
            or repeat.get("maxSeconds") != MAX_REPEAT_PAUSE):
        errors.append(f"{lid}: dialogue.repeatPause minSeconds/"
                      f"maxSeconds = {repeat.get('minSeconds')!r}/"
                      f"{repeat.get('maxSeconds')!r} (esperado "
                      f"{MIN_REPEAT_PAUSE}/{MAX_REPEAT_PAUSE})")
    pauses = repeat.get("pausesSeconds")
    if not isinstance(pauses, list):
        errors.append(f"{lid}: diálogo sem "
                      f"dialogue.repeatPause.pausesSeconds "
                      f"(uma pausa por fala)")
    elif len(pauses) != len(lines):
        errors.append(f"{lid}: dialogue.repeatPause.pausesSeconds com "
                      f"{len(pauses)} pausa(s) para {len(lines)} "
                      f"fala(s) do diálogo (uma pausa por fala)")
    else:
        for i, pause in enumerate(pauses, 1):
            if (isinstance(pause, bool)
                    or not isinstance(pause, (int, float))
                    or not MIN_REPEAT_PAUSE <= pause <= MAX_REPEAT_PAUSE):
                errors.append(f"{lid}: pausa de repetição da fala {i} "
                              f"do diálogo = {pause!r}s (esperado entre "
                              f"{MIN_REPEAT_PAUSE}s e "
                              f"{MAX_REPEAT_PAUSE}s)")


def normalize_pronunciation(text):
    """Chave do registro de pronúncia (mesma normalização do gerador
    scripts/build_english_pronunciation.py): minúsculas, apóstrofo
    tipográfico -> ', espaços colapsados, pontuação das bordas
    removida (a frase mantém a pontuação interna)."""
    t = (text or "").replace("’", "'").lower()
    t = re.sub(r"\s+", " ", t).strip()
    return t.strip(" .!?;:,\"“”‘’()[]")


def pronunciation_requirements(les):
    """(kind, texto) que a aula exige no registro de pronúncia:
    palavra de card em words; frase estruturada (rows, example da
    explanationSection e exemplo de cada palavra) em phrases."""
    reqs = []
    for w in les.get("words", []):
        reqs.append(("words", w.get("en", "")))
        reqs.append(("phrases", w.get("example", "")))
    es = les.get("explanationSection") or {}
    for r in es.get("rows", []):
        reqs.append(("phrases", r.get("en", "")))
    if es.get("example"):
        reqs.append(("phrases", es["example"].get("en", "")))
    return reqs


def validate_pronunciation(course, levels, repo, registry_path, strict,
                           errors, warnings):
    """Pronúncia tocável deduplicada (protocolo, seção 15).

    strict (--pronunciation): problema vira erro, um por aula/item.
    Sem strict: um único aviso resumido, para não reprovar nível cujo
    lote do registro ainda não foi gerado.
    """
    repo = Path(repo)
    problems = []
    registry = {}
    if not registry_path.is_file():
        problems.append(f"registro de pronúncia ausente: {registry_path} "
                        f"(gerar com scripts/build_english_pronunciation.py)")
    else:
        try:
            registry = json.loads(registry_path.read_text(encoding="utf-8"))
        except (OSError, ValueError) as exc:
            problems.append(f"registro de pronúncia ilegível "
                            f"({registry_path}): {exc}")
            registry = {}
        if not isinstance(registry, dict):
            problems.append(f"registro de pronúncia inválido "
                            f"({registry_path}): esperado objeto JSON")
            registry = {}
    if registry:
        if registry.get("version") != 2:
            problems.append(f"pronunciation.json version = "
                            f"{registry.get('version')!r} (esperado 2)")
        if registry.get("voice") != PRONUNCIATION_VOICE:
            problems.append(f"pronunciation.json voice = "
                            f"{registry.get('voice')!r} (esperado "
                            f"{PRONUNCIATION_VOICE!r}, voz robotizada "
                            f"padrão)")
        for kind in ("words", "phrases"):
            if not isinstance(registry.get(kind), dict):
                problems.append(f"pronunciation.json sem tabela {kind!r} "
                                f"(objeto chave normalizada -> entrada)")
    tables = {kind: registry.get(kind) if isinstance(registry.get(kind), dict)
              else {} for kind in ("words", "phrases")}

    missing_unique = {"words": set(), "phrases": set()}
    for lv in course.get("levels", []):
        if levels is not None and lv.get("number") not in levels:
            continue
        for les in lv.get("lessons", []):
            lid = les.get("id", "?")
            seen = set()
            for kind, text in pronunciation_requirements(les):
                key = normalize_pronunciation(text)
                if not key or (kind, key) in seen:
                    continue
                seen.add((kind, key))
                entry = tables[kind].get(key)
                if entry is None:
                    reason = (f"fora do registro de pronúncia "
                              f"({kind}[{key!r}])")
                elif not isinstance(entry, dict) or not entry.get("audio"):
                    reason = (f"entrada {kind}[{key!r}] do registro de "
                              f"pronúncia sem áudio")
                elif not entry["audio"].startswith(
                        "content/english/audio/pron2/"):
                    # Pronunciation audio lives ONLY on R2 (Marcos,
                    # 2026-12-31); the registry path is the R2 key and
                    # the MP3 must never be committed to the repo.
                    reason = (f"áudio de pronúncia fora do caminho R2 "
                              f"pron2/: {entry['audio']} ({kind}[{key!r}])")
                else:
                    continue
                missing_unique[kind].add(key)
                if strict:
                    label = ("palavra de card" if kind == "words"
                             else "frase estruturada")
                    errors.append(f"{lid}: {label} {text!r} {reason} — "
                                  f"pronúncia tocável deduplicada "
                                  f"(protocolo, seção 15)")
    if strict:
        for problem in problems:
            errors.append(problem)
    elif problems or missing_unique["words"] or missing_unique["phrases"]:
        detail = "; ".join(problems)
        counts = (f"{len(missing_unique['words'])} palavra(s) de card e "
                  f"{len(missing_unique['phrases'])} frase(s) estruturada(s) "
                  f"única(s) fora do registro no escopo validado")
        warnings.append(
            "pronúncia tocável (protocolo, seção 15): "
            + (detail + "; " if detail else "") + counts
            + " — aviso apenas; rode com --pronunciation para reprovar "
              "(registro gerado em lotes por nível)")


def validate(course, levels=None, repo=REPO, pronunciation=False,
             pronunciation_registry=None):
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
            validate_dialogue(les, lid, errors)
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
    registry_path = (Path(pronunciation_registry)
                     if pronunciation_registry
                     else Path(repo) / PRONUNCIATION_REGISTRY)
    validate_pronunciation(course, levels, repo, registry_path,
                           strict=pronunciation, errors=errors,
                           warnings=warnings)
    return errors, warnings


def main():
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("--course", default=str(REPO / "content/english/course.json"))
    ap.add_argument("--level", type=int, action="append", dest="levels",
                    help="validar só este nível (repetível)")
    ap.add_argument("--pronunciation", action="store_true",
                    help="portão da pronúncia tocável (protocolo, seção "
                         "15): registro/palavra de card/frase estruturada "
                         "faltando vira erro; sem a flag é só aviso "
                         "resumido (registro gerado em lotes por nível)")
    ap.add_argument("--pronunciation-registry", default=None,
                    help="caminho do pronunciation.json (padrão: "
                         "content/english/pronunciation.json do repo)")
    args = ap.parse_args()
    course = json.load(open(args.course))
    errors, warnings = validate(
        course, levels=args.levels, pronunciation=args.pronunciation,
        pronunciation_registry=args.pronunciation_registry)
    scope = (f"nível(is) {args.levels}" if args.levels else "curso inteiro")
    if args.pronunciation:
        scope += " + pronúncia tocável"
    for w in warnings:
        print(f"ALERTA {w}")
    for e in errors:
        print(f"ERRO {e}")
    print(f"Validador inglês ({scope}): {len(errors)} erro(s), "
          f"{len(warnings)} alerta(s)")
    return 1 if errors else 0


if __name__ == "__main__":
    sys.exit(main())
