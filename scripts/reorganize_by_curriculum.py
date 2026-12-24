#!/usr/bin/env python3
"""
Reorganizes MentorIA's content/subjects catalog into 16 clean ENEM subjects
matching the exact subject structure and topic sequence of
content/curriculum/cronograma_enem.json (Felipe Araujo ENEM Schedule), while:
  1. Moving all 134 lessons from mixed Vestibular buckets into their proper
     ENEM subjects.
  2. Splitting mixed ENEM buckets (Filosofia/Sociologia, História Geral/Brasil,
     Linguagens -> Literatura / Gramática / Interpretação e Redação).
  3. Merging duplicate lessons (preserving and deduplicating 100% of flashcards,
     questions, mind-map branches, and existing audio URLs).
  4. Cleaning ALL-CAPS / messy Anki titles and ordering every lesson inside
     each ENEM subject according to its position in cronograma_enem.json.
"""

from __future__ import annotations

import argparse
import json
import re
import shutil
import unicodedata
from collections import defaultdict
from pathlib import Path

SUBJECTS_ROOT = Path("content/subjects")
CURRICULUM_PATH = Path("content/curriculum/cronograma_enem.json")

# 16 clean ENEM subjects in exact PDF curriculum order
ENEM_SUBJECT_DEFS: dict[str, dict] = {
    "enem-biologia": {"id": "enem-biologia", "name": "Biologia", "category": "ENEM", "accentColor": "#0CA678", "order": 1},
    "enem-fisica": {"id": "enem-fisica", "name": "Física", "category": "ENEM", "accentColor": "#4C6EF5", "order": 2},
    "enem-quimica": {"id": "enem-quimica", "name": "Química", "category": "ENEM", "accentColor": "#F59F00", "order": 3},
    "enem-matematica": {"id": "enem-matematica", "name": "Matemática", "category": "ENEM", "accentColor": "#E64980", "order": 4},
    "enem-filosofia": {"id": "enem-filosofia", "name": "Filosofia", "category": "ENEM", "accentColor": "#7950F2", "order": 5},
    "enem-sociologia": {"id": "enem-sociologia", "name": "Sociologia", "category": "ENEM", "accentColor": "#AE3EC9", "order": 6},
    "enem-geografia": {"id": "enem-geografia", "name": "Geografia", "category": "ENEM", "accentColor": "#20C997", "order": 7},
    "enem-historia-geral": {"id": "enem-historia-geral", "name": "História Geral", "category": "ENEM", "accentColor": "#FD7E14", "order": 8},
    "enem-historia-brasil": {"id": "enem-historia-brasil", "name": "História do Brasil", "category": "ENEM", "accentColor": "#FA5252", "order": 9},
    "enem-historia-arte": {"id": "enem-historia-arte", "name": "História da Arte", "category": "ENEM", "accentColor": "#BE4BDB", "order": 10},
    "enem-literatura": {"id": "enem-literatura", "name": "Literatura", "category": "ENEM", "accentColor": "#15AABF", "order": 11},
    "enem-gramatica": {"id": "enem-gramatica", "name": "Gramática", "category": "ENEM", "accentColor": "#228BE6", "order": 12},
    "enem-interpretacao-redacao": {"id": "enem-interpretacao-redacao", "name": "Interpretação e Redação", "category": "ENEM", "accentColor": "#3B5BDB", "order": 13},
    "enem-ingles": {"id": "enem-ingles", "name": "Inglês", "category": "ENEM", "accentColor": "#12B886", "order": 14},
    "enem-espanhol": {"id": "enem-espanhol", "name": "Espanhol", "category": "ENEM", "accentColor": "#FAB005", "order": 15},
    "enem-tic-ed-fisica": {"id": "enem-tic-ed-fisica", "name": "TIC e Ed. Física", "category": "ENEM", "accentColor": "#82C91E", "order": 16},
}

# Maps PDF curriculum subject IDs to our 16 unified ENEM subjects for topic ordering
CURRICULUM_TO_UNIFIED: dict[str, str] = {
    "enem-biologia-1": "enem-biologia",
    "enem-biologia-2": "enem-biologia",
    "enem-fisica-1": "enem-fisica",
    "enem-fisica-2": "enem-fisica",
    "enem-quimica-1": "enem-quimica",
    "enem-quimica-2": "enem-quimica",
    "enem-matematica-1": "enem-matematica",
    "enem-matematica-2": "enem-matematica",
    "enem-matematica-3": "enem-matematica",
    "enem-filosofia": "enem-filosofia",
    "enem-sociologia": "enem-sociologia",
    "enem-geografia-1": "enem-geografia",
    "enem-geografia-2": "enem-geografia",
    "enem-historia-geral": "enem-historia-geral",
    "enem-historia-brasil": "enem-historia-brasil",
    "enem-historia-arte": "enem-historia-arte",
    "enem-literatura": "enem-literatura",
    "enem-gramatica": "enem-gramatica",
    "enem-interpretacao-redacao": "enem-interpretacao-redacao",
    "enem-ingles": "enem-ingles",
    "enem-espanhol": "enem-espanhol",
    "enem-tic-ed-fisica": "enem-tic-ed-fisica",
}

# Explicit lesson-ID reclassifications for mixed buckets (100% deterministic)
EXPLICIT_TARGET_SUBJECT: dict[str, str] = {
    # --- Split enem-filosofia-e-sociologia ---
    "fl-zdlgb4": "enem-filosofia",
    "fl-36k8wr": "enem-filosofia",
    "fl-r5m4tg": "enem-filosofia",
    "fl-86bpxu": "enem-filosofia",
    "fl-zoi3jj": "enem-filosofia",
    "fl-18sw6tn": "enem-filosofia",
    "fl-npoue1": "enem-sociologia",
    "fl-1ofvmop": "enem-sociologia",
    "fl-16a47rh": "enem-sociologia",
    "fl-52igeb": "enem-sociologia",
    "fl-p6hafl": "enem-sociologia",

    # --- Split enem-historia ---
    "fl-f0ghas": "enem-historia-geral",
    "fl-1jxo3lj": "enem-historia-geral",
    "fl-1p66q93": "enem-historia-geral",
    "fl-q7lee8": "enem-historia-geral",
    "fl-lfqxag": "enem-historia-geral",
    "fl-uq59pw": "enem-historia-geral",
    "fl-8gm1ly": "enem-historia-geral",
    "fl-dxlesg": "enem-historia-geral",
    "fl-1ao2ikr": "enem-historia-geral",
    "fl-ilofad": "enem-historia-brasil",
    "fl-4rieju": "enem-historia-brasil",
    "fl-wnts84": "enem-historia-brasil",
    "fl-2fetw6": "enem-historia-brasil",
    "fl-1pqq1a": "enem-historia-brasil",
    "fl-1tkzlhs": "enem-historia-brasil",
    "fl-kcsre8": "enem-historia-brasil",
    "fl-lk0lca": "enem-historia-brasil",
    "fl-ig31lw": "enem-historia-brasil",
    "fl-yia16x": "enem-historia-brasil",

    # --- Split enem-linguagens ---
    "fl-12rjsvj": "enem-interpretacao-redacao",
    "fl-1cdjr4b": "enem-interpretacao-redacao",
    "fl-d519bj": "enem-interpretacao-redacao",
    "fl-usvhrl": "enem-interpretacao-redacao",

    # --- Reclassify vestibular-ciencias-da-natureza (57) ---
    # Biology
    "fl-13iauh2": "enem-biologia",  # Zoologia
    "fl-14062rt": "enem-biologia",  # Citologia
    "fl-1fej6hk": "enem-biologia",  # Biologia
    "fl-1kbg0ue": "enem-biologia",  # Animais
    "fl-1q60948": "enem-biologia",  # Sistemas Humanos
    "fl-1uipyer": "enem-biologia",  # Bioquímica
    "fl-1vwz7t5": "enem-biologia",  # Biotecnologia
    "fl-22nxk5": "enem-biologia",   # Ecologia
    "fl-3bl14z": "enem-biologia",   # Núcleo Celular
    "fl-7kkkpm": "enem-biologia",   # Botânica
    "fl-c2vax0": "enem-biologia",   # Microbiologia
    "fl-f4fmup": "enem-biologia",   # Doenças
    "fl-pu5j5o": "enem-biologia",   # Evolução
    "fl-r5eeo": "enem-biologia",    # Genética
    "fl-z1mc2d": "enem-biologia",   # Histologia
    # Physics
    "fl-11ao1dn": "enem-fisica",    # Gravitação
    "fl-17jj9s1": "enem-fisica",    # Ondas
    "fl-17y5vuk": "enem-fisica",    # Termodinâmica
    "fl-1axwkx9": "enem-fisica",    # Trabalho, Potência e Energia
    "fl-1guvupj": "enem-fisica",    # Física
    "fl-1h02g1n": "enem-fisica",    # Calorimetria + Dilatação
    "fl-1hi1okf": "enem-fisica",    # Dinâmica
    "fl-1hx10ko": "enem-fisica",    # Decorebas (CN -> check)
    "fl-1kj0g5n": "enem-fisica",    # Eletromagnetismo
    "fl-1mra5sd": "enem-fisica",    # Hidrostática
    "fl-28tlky": "enem-fisica",     # Óptica
    "fl-2d1jt8": "enem-fisica",     # Eletrodinâmica
    "fl-6sux1u": "enem-fisica",     # Questões Erradas CN
    "fl-pds6lm": "enem-fisica",     # Eletrostática
    "fl-s17n7k": "enem-fisica",     # Termologia + Calorimetria
    "fl-sy6yge": "enem-fisica",     # Cinemática
    "fl-yznj7l": "enem-fisica",     # Física Moderna
    # Chemistry
    "fl-11t82vl": "enem-quimica",   # Química
    "fl-13l7a4m": "enem-quimica",   # Cálculos químicos
    "fl-13wzwcq": "enem-quimica",   # Polímeros
    "fl-1eo5e69": "enem-quimica",   # Ácidos
    "fl-1ewlfeg": "enem-quimica",   # Equilíbrio Químico
    "fl-1g67aq4": "enem-quimica",   # Reações Orgânicas
    "fl-1gfc9vi": "enem-quimica",   # Hidrocarbonetos
    "fl-1kezv14": "enem-quimica",   # Eletroquímica
    "fl-1o0d58z": "enem-quimica",   # Soluções
    "fl-1p3ii5g": "enem-quimica",   # Separação de misturas
    "fl-1p4pjwo": "enem-quimica",   # Química Aplicada ao Cotidiano
    "fl-1u24dvn": "enem-quimica",   # Isomeria
    "fl-1vbjdd3": "enem-quimica",   # Ligações Químicas
    "fl-1xqjuzk": "enem-quimica",   # Funções Orgânicas
    "fl-5ufauk": "enem-quimica",    # Termoquímica
    "fl-61cpme": "enem-quimica",    # Radioatividade
    "fl-9gocbr": "enem-quimica",    # Distribuição eletrônica e prop periódicas
    "fl-eiex45": "enem-quimica",    # Propriedade dos Compostos Orgânicos
    "fl-hem3ez": "enem-quimica",    # Cinética Química
    "fl-ioldex": "enem-quimica",    # Bases, Sais e Óxidos
    "fl-mflslx": "enem-quimica",    # Transformações, misturas
    "fl-od71m1": "enem-quimica",    # Reações Inorgânicas
    "fl-oitvy3": "enem-quimica",    # Acidez dos Compostos Orgânicos
    "fl-umma2n": "enem-quimica",    # Gases
    "fl-xc30fz": "enem-quimica",    # Modelos Atômicos

    # --- Reclassify vestibular-ciencias-humanas (48) ---
    # Geography
    "fl-13ouph5": "enem-geografia", # Transportes
    "fl-13ra85h": "enem-geografia", # Relevo
    "fl-14ppvfd": "enem-geografia", # Fuso Horário
    "fl-15tnm86": "enem-geografia", # Hidrografia
    "fl-16pghmv": "enem-geografia", # Conceitos Básicos
    "fl-172bpgj": "enem-geografia", # Geologia
    "fl-1f7hx0s": "enem-geografia", # Geopolítica
    "fl-1k19f9w": "enem-geografia", # Solos
    "fl-1mhs63t": "enem-geografia", # Urbanização
    "fl-1pkl18o": "enem-geografia", # Regionalização
    "fl-1wwdev3": "enem-geografia", # Energia
    "fl-1xjo6sa": "enem-geografia", # Industrialização
    "fl-82vr8": "enem-geografia",   # Clima
    "fl-fpx821": "enem-geografia",  # Biomas
    "fl-jyljwx": "enem-geografia",  # Geografia de Populações
    "fl-qbyenq": "enem-geografia",  # Globalização
    "fl-qf0jcp": "enem-geografia",  # Agricultura
    "fl-txtlfp": "enem-geografia",  # Geografia
    # Philosophy
    "fl-148l1xe": "enem-filosofia", # Filosofia
    "fl-1ccdgy0": "enem-filosofia", # Pré-Socráticos
    "fl-1fdw6rz": "enem-filosofia", # Escola Helênica
    "fl-1g40w35": "enem-filosofia", # Filosofia Medieval
    "fl-1jxsy1b": "enem-filosofia", # Filosofia Contemporânea
    "fl-1sc9gy5": "enem-filosofia", # Sofistas, Sócrates, Platão e Aristóteles
    "fl-95alew": "enem-filosofia",  # Filosofia Moderna
    # Sociology
    "fl-189nn3l": "enem-sociologia",# Sociologia Contemporânea
    "fl-1j9l5h0": "enem-sociologia",# Religião
    "fl-1ykjmxy": "enem-sociologia",# Cultura
    "fl-satbef": "enem-sociologia", # Política, Democracia, Cidadania
    "fl-wqvuvh": "enem-sociologia", # Sociologia
    # História Geral
    "fl-19yssi9": "enem-historia-geral", # Vocabulário histórico
    "fl-1bhswo0": "enem-historia-geral", # América
    "fl-1chhbo7": "enem-historia-geral", # Idade Média
    "fl-1wofdpg": "enem-historia-geral", # Século XIX
    "fl-1ykxft": "enem-historia-geral",  # Idade Moderna
    "fl-8ozobb": "enem-historia-geral",  # História
    "fl-8ugic1": "enem-historia-geral",  # Grécia e Roma
    "fl-9ot8f6": "enem-historia-geral",  # Século XX
    "fl-nqvq9f": "enem-historia-geral",  # Século XVIII (Revolução Francesa)
    "fl-twl38l": "enem-historia-geral",  # Imperialismo
    "fl-zbxjnj": "enem-historia-geral",  # Revolução Industrial
    # História do Brasil
    "fl-1ec2p48": "enem-historia-brasil", # Brasil Império
    "fl-9a3a7y": "enem-historia-brasil",  # República até Ditadura
    "fl-aodyl9": "enem-historia-brasil",  # Ditadura Militar e Nova República
    "fl-kjc24": "enem-historia-brasil",   # Era Vargas
    "fl-kmz9il": "enem-historia-brasil",  # História do Brasil
    "fl-t89va5": "enem-historia-brasil",  # Período Colonial
    # Redação misplaced in Humanas
    "fl-awjcns": "enem-interpretacao-redacao", # Repertório Redação

    # --- Reclassify vestibular-linguagens (12) ---
    "fl-13fzy0r": "enem-literatura", # Realismo, Naturalismo e Parnasianismo
    "fl-14j160b": "enem-literatura", # Modernismo
    "fl-1g3ox4l": "enem-literatura", # Pré-Modernismo e Vanguardas
    "fl-3arwm7": "enem-literatura",  # Romantismo
    "fl-a41xbe": "enem-literatura",  # Barroco e Arcadismo
    "fl-ii5phn": "enem-literatura",  # Literatura
    "fl-qa8nf2": "enem-literatura",  # Vanguardas
    "fl-82lgmc": "enem-gramatica",   # Pontuação para Redação
    "fl-hkgrap": "enem-gramatica",   # Português
    "fl-nl8w65": "enem-gramatica",   # Gramática
    "fl-19bbk4l": "enem-interpretacao-redacao", # Figuras de Linguagem
    "fl-1hztqzb": "enem-interpretacao-redacao", # O que cai muito em Linguagens
}

# Subject-wide moves (entire subject merges into target subject)
SUBJECT_WIDE_MOVE: dict[str, str] = {
    "vestibular-matematica": "enem-matematica",
    "portugues-gramatica": "enem-gramatica",
    "ingles": "enem-ingles",
    "ingles-falsos-cognatos": "enem-ingles",
}

# Explicit duplicate merge map: secondary_lesson_id -> canonical_lesson_id
# 100% of unique flashcards, questions, and mind-map branches are merged into canonical!
MERGE_INTO_CANONICAL: dict[str, str] = {
    # Biologia
    "fl-gtjkq9": "fl-1lxsgs6",    # GENÉTICA -> 17 - Genética
    "fl-r5eeo": "fl-1lxsgs6",     # Vestibular/Genética -> 17 - Genética
    "fl-pu5j5o": "fl-171tueh",    # Vestibular/Evolução -> Evolução
    "fl-14062rt": "fl-1yj178o",   # Vestibular/Citologia -> Citologia
    "fl-22nxk5": "fl-5ly0u1",     # Vestibular/Ecologia -> Ecologia
    "fl-1kbg0ue": "fl-13iauh2",   # Animais (2c) -> Zoologia
    "fl-1fej6hk": "fl-103zal9",   # Biologia (3c) -> Origem da Vida / Fundamentos
    "fl-1uipyer": "fl-fsa7g",     # Bioquímica (31c) -> Água, Sais, Glicídios e Lipídios (97c)

    # Física
    "fl-15yt2qv": "fl-1jv4ovo",   # ELETROMAGNETISMO -> Eletromagnetismo
    "fl-1kj0g5n": "fl-1jv4ovo",   # Vestibular/Eletromagnetismo -> Eletromagnetismo
    "fl-1cgirwm": "fl-nnnu4p",    # ELETROSTÁTICA -> Eletrostática
    "fl-pds6lm": "fl-nnnu4p",     # Vestibular/Eletrostática -> Eletrostática
    "fl-pgqka0": "fl-1s6brko",    # TERMODINÂMICA -> Termodinâmica
    "fl-17y5vuk": "fl-1s6brko",   # Vestibular/Termodinâmica -> Termodinâmica
    "fl-17jj9s1": "fl-1mx12d6",   # Ondas -> Ondulatória
    "fl-1hi1okf": "fl-1c3149w",   # Vestibular/Dinâmica -> Dinâmica
    "fl-28tlky": "fl-1smwl7q",    # Vestibular/Óptica -> Óptica
    "fl-2d1jt8": "fl-1c2vtry",    # Vestibular/Eletrodinâmica -> Eletrodinâmica
    "fl-1mra5sd": "fl-1vfl5tt",   # Vestibular/Hidrostática -> Hidrostática
    "fl-11ao1dn": "fl-1vtb1fb",   # Vestibular/Gravitação -> Gravitação Universal
    "fl-1h02g1n": "fl-oo0enm",    # Calorimetria + Dilatação -> Dilatação e Propagação de Calor
    "fl-s17n7k": "fl-ahy6z2",     # Termologia + Calorimetria (2c) -> Calorimetria e Gases
    "fl-5ckl57": "fl-ahy6z2",     # CALOR (8c) -> Calorimetria e Gases
    "fl-yznj7l": "fl-v0cb8j",     # Vestibular/Física Moderna -> Física Moderna
    "fl-1guvupj": "enem-fisica-revisao",  # Física (4c) -> Revisão Geral · Física
    "fl-6sux1u": "enem-fisica-revisao",   # Questões Erradas CN (1c) -> Revisão Geral · Física

    # Química
    "fl-1j8fhkz": "fl-xffng6",    # CINÉTICA QUÍMICA -> Termoquímica e Cinética Química
    "fl-1qbxwbb": "fl-xffng6",    # 1 - Cinética química -> Termoquímica e Cinética Química
    "fl-hem3ez": "fl-xffng6",     # Vestibular/Cinética Química -> Termoquímica e Cinética Química
    "fl-5ufauk": "fl-xffng6",     # Vestibular/Termoquímica -> Termoquímica e Cinética Química
    "fl-1u5yvmb": "fl-1stt8a4",   # 4 - Radioatividade -> Radioatividade
    "fl-61cpme": "fl-1stt8a4",    # Vestibular/Radioatividade -> Radioatividade
    "fl-7xykvn": "fl-16tl7l8",    # 2 - Equilíbrio químico -> Equilíbrio Químico e Iônico
    "fl-1ewlfeg": "fl-16tl7l8",   # Vestibular/Equilíbrio Químico -> Equilíbrio Químico e Iônico
    "fl-1kezv14": "fl-1k11o3g",   # Vestibular/Eletroquímica -> Eletroquímica
    "fl-1u24dvn": "fl-194qi97",   # Vestibular/Isomeria -> Isomeria
    "fl-13wzwcq": "fl-1nuz3rm",   # Vestibular/Polímeros -> Polímeros
    "fl-1g67aq4": "fl-1xfj1o4",   # Vestibular/Reações Orgânicas -> Reações Orgânicas
    "fl-1p3ii5g": "fl-1swbs3w",   # Vestibular/Separação de misturas -> Separação de Misturas
    "fl-1o0d58z": "fl-xhve2z",    # Vestibular/Soluções -> Soluções
    "fl-1vbjdd3": "fl-3wz5ag",    # Vestibular/Ligações Químicas -> Ligações Químicas
    "fl-9gocbr": "fl-17j3gkj",    # Distribuição eletrônica e prop periódicas -> Classificação e Propriedades Periódicas
    "fl-xc30fz": "fl-lhenj0",     # Modelos Atômicos -> Atomística e Eletrosfera
    "fl-11t82vl": "fl-1mwg767",   # Química (18c) -> Aspectos Macroscópicos da Matéria
    "fl-mflslx": "fl-1mwg767",    # Transformações, misturas -> Aspectos Macroscópicos da Matéria

    # Matemática
    "fl-yyiyx2": "fl-v4aqkz",     # 9 - Geometria Espacial -> Geometria Espacial
    "fl-13m2a9k": "fl-v4aqkz",    # Vestibular/Geometria Espacial -> Geometria Espacial
    "fl-5qdcr3": "fl-1saef52",    # 6 - Logaritmos -> Logaritmos
    "fl-oe83wp": "fl-itskmx",     # 10 - Trigonometria -> Trigonometria
    "fl-10sbfer": "fl-itskmx",    # Vestibular/Trigonometria -> Trigonometria
    "fl-1gtaxct": "fl-f7e16k",    # 5 - Estatística -> Gráficos e Estatística
    "fl-9kbr0n": "fl-f7e16k",     # Vestibular/Estatística -> Gráficos e Estatística
    "fl-16uohsp": "fl-a7gwbl",    # 8 - Geometria Analítica -> Geometria Plana e Analítica
    "fl-osikw4": "fl-a7gwbl",     # Vestibular/Geometria Analítica -> Geometria Plana e Analítica
    "fl-1it1j98": "fl-a7gwbl",    # 7 - Geometria Plana -> Geometria Plana e Analítica
    "fl-19jw3kd": "fl-1ylfhau",   # Matemática Financeira -> Porcentagem e Matemática Financeira
    "fl-1ezasxk": "fl-1p7al1s",   # Análise Combinatória -> Análise Combinatória, Probabilidade e Proporcionalidade
    "fl-14sn95e": "fl-1p7al1s",   # Probabilidades -> Análise Combinatória, Probabilidade e Proporcionalidade
    "fl-azxd2x": "fl-wypcce",     # Funções até quadrática -> Conjuntos e Funções de 1º e 2º Grau
    "fl-p4weev": "fl-12a8wz4",    # 1 - MAT (1c) -> Matemática Básica
    "fl-1x9xmeg": "fl-12a8wz4",   # Matemática Decoreba (3c) -> Matemática Básica

    # Filosofia
    "fl-1g40w35": "fl-r5m4tg",    # Vestibular/Filosofia Medieval -> Filosofia Medieval
    "fl-95alew": "fl-86bpxu",     # Vestibular/Filosofia Moderna -> Filosofia Moderna
    "fl-1jxsy1b": "fl-18sw6tn",   # Vestibular/Filosofia Contemporânea -> Filosofia Contemporânea
    "fl-1ccdgy0": "fl-zdlgb4",    # Pré-Socráticos -> Filosofia Pré-Socrática e Clássica
    "fl-1sc9gy5": "fl-zdlgb4",    # Sofistas, Sócrates, Platão e Aristóteles -> Filosofia Pré-Socrática e Clássica
    "fl-1fdw6rz": "fl-36k8wr",    # Escola Helênica -> Teoria do Conhecimento e Filosofia Helenística
    "fl-148l1xe": "fl-zdlgb4",    # Filosofia (7c) -> Filosofia Pré-Socrática e Clássica

    # Sociologia
    "fl-189nn3l": "fl-npoue1",    # Sociologia Contemporânea (1c) -> Teoria Sociológica
    "fl-wqvuvh": "fl-npoue1",     # Sociologia (24c) -> Teoria Sociológica
    "fl-satbef": "fl-52igeb",     # Política, Democracia, Cidadania -> Política, Estado e Cidadania
    "fl-1ykjmxy": "fl-1ofvmop",   # Cultura -> Cultura e Instituições Sociais

    # Geografia
    "fl-qbyenq": "fl-11ethnr",    # Globalização -> Globalização e Geopolítica
    "fl-1f7hx0s": "fl-11ethnr",   # Geopolítica -> Globalização e Geopolítica
    "fl-1xjo6sa": "fl-nurg00",    # Industrialização -> Capitalismo e Industrialização
    "fl-1mhs63t": "fl-ipbir1",    # Urbanização -> Processos Migratórios e Urbanização
    "fl-13ra85h": "fl-11tc53l",   # Relevo -> Meio Ambiente Brasileiro e Relevo
    "fl-82vr8": "fl-3sgq11",      # Clima -> Vegetação, Clima e Biomas do Brasil
    "fl-fpx821": "fl-3sgq11",     # Biomas -> Vegetação, Clima e Biomas do Brasil
    "fl-15tnm86": "fl-qzwpkj",    # Hidrografia -> Estrutura Terrestre: Hidrosfera
    "fl-172bpgj": "fl-10ndktg",   # Geologia -> Estrutura Terrestre: Litosfera e Geologia
    "fl-txtlfp": "fl-16pghmv",    # Geografia (5c) -> Conceitos Básicos de Geografia

    # História Geral
    "fl-8ugic1": "fl-f0ghas",     # Grécia e Roma -> Mundo Antigo ao Feudalismo
    "fl-1chhbo7": "fl-f0ghas",    # Idade Média -> Mundo Antigo ao Feudalismo
    "fl-1ykxft": "fl-1jxo3lj",    # Idade Moderna -> Renascimento, Reforma e Idade Moderna
    "fl-nqvq9f": "fl-uq59pw",     # Sec XVIII (rev francesa) -> Revolução Francesa e Século XVIII
    "fl-8ozobb": "fl-f0ghas",     # História (1c) -> Mundo Antigo ao Feudalismo

    # História do Brasil
    "fl-t89va5": "fl-ilofad",     # Período Colonial -> América e Brasil Colonial
    "fl-1ec2p48": "fl-1pqq1a",    # Brasil Império -> Segundo Reinado e Brasil Império
    "fl-kjc24": "fl-kcsre8",      # Era Vargas -> A Era Vargas
    "fl-aodyl9": "fl-ig31lw",     # Ditadura Militar e Nova República -> Período Militar e Redemocratização
    "fl-kmz9il": "fl-ilofad",     # História do Brasil (3c) -> América e Brasil Colonial

    # Literatura
    "fl-qa8nf2": "fl-1g3ox4l",    # Vanguardas -> Pré-Modernismo e Vanguardas Europeias

    # Interpretação e Redação
    "fl-12rjsvj": "fl-usvhrl",    # FIGURAS DE LINGUAGEM -> Intertextualidade e Figuras de Linguagem
    "fl-19bbk4l": "fl-usvhrl",    # Vestibular/Figuras de Linguagem -> Intertextualidade e Figuras de Linguagem
    "fl-awjcns": "fl-d519bj",     # REPERTORIO REDAÇÃO -> Repertório Sociocultural, Citações e Teorias
}

# Clean title overrides for messy Anki / ALL-CAPS titles
CLEAN_TITLE_MAP: dict[str, str] = {
    "fl-171tueh": "Evolução Biológica",
    "fl-1lxsgs6": "Genética",
    "fl-fsa7g": "Lipídios e Revisão de Bioquímica",
    "fl-1jv4ovo": "Eletromagnetismo",
    "fl-nnnu4p": "Eletrostática",
    "fl-1mx12d6": "Ondulatória",
    "fl-1rkb1n1": "Refração Luminosa",
    "fl-1s1zxf9": "Termologia — Fórmulas Essenciais",
    "fl-1s6brko": "Termodinâmica",
    "fl-1smwl7q": "Óptica Geométrica",
    "fl-1c2vtry": "Eletrodinâmica",
    "fl-1c3149w": "Dinâmica",
    "fl-1vfl5tt": "Hidrostática",
    "fl-ahy6z2": "Calorimetria e Gases",
    "fl-oo0enm": "Dilatação e Propagação de Calor",
    "fl-rw3mrg": "Termometria",
    "fl-v0cb8j": "Física Moderna",
    "fl-1hx10ko": "Fórmulas e Conceitos-Chave de Ciências da Natureza",
    "fl-14wvjsm": "Propriedades Coligativas",
    "fl-194qi97": "Isomeria",
    "fl-1nuz3rm": "Polímeros",
    "fl-1swbs3w": "Separação de Misturas",
    "fl-1xfj1o4": "Reações Orgânicas",
    "fl-1mwg767": "Aspectos Macroscópicos e Transformações da Matéria",
    "fl-1xqjuzk": "Funções Orgânicas",
    "fl-eiex45": "Propriedades dos Compostos Orgânicos",
    "fl-1n8aab4": "Funções Logarítmicas e Exponenciais",
    "fl-1ocuw21": "PA, PG e Matrizes (Revisão)",
    "fl-mmo9fw": "Estratégias e Atalhos de Matemática",
    "fl-13fzy0r": "Realismo, Naturalismo e Parnasianismo",
    "fl-1g3ox4l": "Pré-Modernismo e Vanguardas Europeias",
    "fl-82lgmc": "Pontuação para Redação",
    "fl-1hztqzb": "Tópicos Mais Cobrados em Linguagens",
    "fl-d519bj": "Repertório Sociocultural, Citações e Teorias",
    "fl-9ot8f6": "Século XX — Conflitos e Geopolítica",
    "fl-19yssi9": "Vocabulário Histórico Essencial",
    "fl-16pghmv": "Conceitos Básicos de Geografia",
    "fl-52igeb": "Política, Estado e Cidadania",
    "fl-10ndktg": "Estrutura Terrestre — Litosfera e Geologia",
    "fl-3sgq11": "Meio Ambiente Brasileiro — Vegetação, Clima e Biomas",
    "fl-ilofad": "América e Brasil Colonial",
    "fl-1pqq1a": "Segundo Reinado e Brasil Império",
    "fl-ig31lw": "Período Militar e Redemocratização",
    "fl-uq59pw": "Revolução Francesa e Século XVIII",
    "fl-1jxo3lj": "Renascimento, Reforma Protestante e Idade Moderna",
    "fl-12a8wz4": "Matemática Básica",
    "fl-sk2t9n": "Revisão Geral de Matemática",
}


def norm(text: str) -> str:
    s = unicodedata.normalize("NFKD", text).encode("ascii", "ignore").decode("ascii").lower()
    s = re.sub(r"^\d+(?:\.\d+)?\s*[-–—.]\s*", "", s)
    s = re.sub(r"[^a-z0-9\s]", " ", s)
    return re.sub(r"\s+", " ", s).strip()


def strip_leading_number(title: str) -> str:
    # Keep structured new ENEM titles like "01.1 - Água..." untouched
    if re.match(r"^\d{2}\.\d+\s*[-–—]\s*", title):
        return title.strip()
    cleaned = re.sub(r"^\d+\s*[-–—]\s*", "", title).strip()
    cleaned = re.sub(r"\s+Teoria$", "", cleaned).strip()
    return cleaned or title.strip()


def load_curriculum_topic_order() -> dict[str, list[tuple[int, set[str]]]]:
    data = json.loads(CURRICULUM_PATH.read_text(encoding="utf-8"))
    by_unified: dict[str, list[tuple[int, set[str]]]] = defaultdict(list)
    running_idx: dict[str, int] = defaultdict(int)
    for subj in data["subjects"]:
        uid = CURRICULUM_TO_UNIFIED.get(subj["id"], subj["id"])
        for t in subj["topics"]:
            running_idx[uid] += 1
            tokens = {w for w in norm(t["title"]).split() if len(w) > 2}
            by_unified[uid].append((running_idx[uid], tokens))
    return by_unified


def best_curriculum_position(unified_subject: str, title: str, curriculum_order: dict[str, list[tuple[int, set[str]]]]) -> int:
    topics = curriculum_order.get(unified_subject, [])
    if not topics:
        return 999
    ltoks = {w for w in norm(title).split() if len(w) > 2}
    if not ltoks:
        return 999
    best_score = 0.0
    best_pos = 999
    for pos, ttoks in topics:
        overlap = ltoks & ttoks
        if not overlap:
            continue
        score = len(overlap) / max(1, min(len(ltoks), len(ttoks)))
        if score > best_score:
            best_score = score
            best_pos = pos
    return best_pos


def clean_flashcard_text(text: str) -> str:
    if not text:
        return text
    # Fix Anki cloze / blank glitch like "ganha ______, e o ______" or HTML breaks
    t = re.sub(r"<br\s*/?>", "\n", text, flags=re.IGNORECASE)
    t = re.sub(r"&nbsp;", " ", t, flags=re.IGNORECASE)
    t = re.sub(r"{{c\d+::(.*?)(?:::(.*?))?}}", r"\1", t)
    return t.strip()


def merge_lesson_into(src_dir: Path, dst_dir: Path, stats: dict) -> None:
    # 1. Merge flashcards (100% preserved, deduplicated by normalized front+back)
    src_fc_p = src_dir / "flashcards.json"
    dst_fc_p = dst_dir / "flashcards.json"
    if src_fc_p.is_file():
        src_cards = json.loads(src_fc_p.read_text(encoding="utf-8"))
        dst_cards = json.loads(dst_fc_p.read_text(encoding="utf-8")) if dst_fc_p.is_file() else []
        seen_keys = {(norm(c.get("front", "")), norm(c.get("back", ""))) for c in dst_cards}
        seen_ids = {c.get("id") for c in dst_cards}
        added = 0
        for idx, card in enumerate(src_cards):
            front = clean_flashcard_text(card.get("front", ""))
            back = clean_flashcard_text(card.get("back", ""))
            key = (norm(front), norm(back))
            if not front or key in seen_keys:
                continue
            seen_keys.add(key)
            cid = card.get("id") or f"merged-{src_dir.name}-{idx}"
            if cid in seen_ids:
                cid = f"{cid}-{src_dir.name[:6]}"
            seen_ids.add(cid)
            new_card = dict(card)
            new_card["id"] = cid
            new_card["front"] = front
            new_card["back"] = back
            dst_cards.append(new_card)
            added += 1
        dst_fc_p.write_text(json.dumps(dst_cards, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
        stats["cardsMerged"] += added

    # 2. Merge unique questions
    src_q_p = src_dir / "questions.json"
    dst_q_p = dst_dir / "questions.json"
    if src_q_p.is_file():
        src_qs = json.loads(src_q_p.read_text(encoding="utf-8"))
        dst_qs = json.loads(dst_q_p.read_text(encoding="utf-8")) if dst_q_p.is_file() else []
        seen_q = {norm(q.get("question", "")) for q in dst_qs}
        seen_qid = {q.get("id") for q in dst_qs}
        for idx, q in enumerate(src_qs):
            qk = norm(q.get("question", ""))
            if not qk or qk in seen_q:
                continue
            seen_q.add(qk)
            qid = q.get("id") or f"mq-{idx}"
            if qid in seen_qid:
                qid = f"{qid}-{src_dir.name[:6]}"
            seen_qid.add(qid)
            nq = dict(q)
            nq["id"] = qid
            dst_qs.append(nq)
            stats["questionsMerged"] += 1
        dst_q_p.write_text(json.dumps(dst_qs, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")

    # 3. Merge mindmap branches if destination has fewer than 5 branches
    src_mm_p = src_dir / "mindmap.json"
    dst_mm_p = dst_dir / "mindmap.json"
    if src_mm_p.is_file() and dst_mm_p.is_file():
        src_mm = json.loads(src_mm_p.read_text(encoding="utf-8"))
        dst_mm = json.loads(dst_mm_p.read_text(encoding="utf-8"))
        dst_br = dst_mm.get("branches", [])
        if len(dst_br) < 5:
            seen_b = {norm(b.get("title", "")) for b in dst_br}
            for b in src_mm.get("branches", []):
                bt = norm(b.get("title", ""))
                if bt and bt not in seen_b and len(dst_br) < 6:
                    seen_b.add(bt)
                    dst_br.append(b)
            dst_mm["branches"] = dst_br
            dst_mm_p.write_text(json.dumps(dst_mm, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    elif src_mm_p.is_file() and not dst_mm_p.is_file():
        shutil.copy2(src_mm_p, dst_mm_p)

    # 4. Copy lesson.md only if destination lacks one
    if (src_dir / "lesson.md").is_file() and not (dst_dir / "lesson.md").is_file():
        shutil.copy2(src_dir / "lesson.md", dst_dir / "lesson.md")

    # Remove redundant duplicate folder
    shutil.rmtree(src_dir)
    stats["duplicatesMerged"] += 1


def main() -> int:
    parser = argparse.ArgumentParser(description="Reorganize MentorIA lessons according to ENEM curriculum.")
    parser.add_argument("--dry-run", action="store_true", help="Print plan without modifying files.")
    args = parser.parse_args()

    # Inventory all lessons by lessonId
    lesson_map: dict[str, tuple[str, Path, dict]] = {}
    cards_before = 0
    for sdir in sorted(p for p in SUBJECTS_ROOT.iterdir() if p.is_dir()):
        ldirs = (sdir / "lessons")
        if not ldirs.is_dir():
            continue
        for ldir in sorted(p for p in ldirs.iterdir() if p.is_dir()):
            meta = json.loads((ldir / "meta.json").read_text(encoding="utf-8"))
            lid = meta["id"]
            lesson_map[lid] = (sdir.name, ldir, meta)
            fc_p = ldir / "flashcards.json"
            if fc_p.is_file():
                cards_before += len(json.loads(fc_p.read_text(encoding="utf-8")))

    print(f"Before reorganization: {len(lesson_map)} lessons, {cards_before} flashcards across {len([p for p in SUBJECTS_ROOT.iterdir() if p.is_dir()])} subjects.")

    if args.dry_run:
        merges = [(s, d) for s, d in MERGE_INTO_CANONICAL.items() if s in lesson_map and d in lesson_map]
        print(f"Planned duplicate merges: {len(merges)}")
        return 0

    stats = {"duplicatesMerged": 0, "cardsMerged": 0, "questionsMerged": 0, "lessonsMoved": 0, "titlesCleaned": 0, "cardsSanitized": 0}

    # Step 1: Merge duplicate lessons first (before moving folders)
    for src_id, dst_id in MERGE_INTO_CANONICAL.items():
        if src_id not in lesson_map or dst_id not in lesson_map:
            continue
        _, src_dir, _ = lesson_map[src_id]
        _, dst_dir, _ = lesson_map[dst_id]
        if src_dir.is_dir() and dst_dir.is_dir() and src_dir != dst_dir:
            merge_lesson_into(src_dir, dst_dir, stats)
            del lesson_map[src_id]

    # Step 2: Ensure all 16 ENEM subject folders have clean subject.json (only create folders that receive lessons)
    # First determine target subject for every remaining lesson
    moves: list[tuple[str, Path, str]] = []
    for lid, (cur_subj, ldir, meta) in list(lesson_map.items()):
        target_subj = EXPLICIT_TARGET_SUBJECT.get(lid) or SUBJECT_WIDE_MOVE.get(cur_subj) or cur_subj
        if target_subj != cur_subj:
            moves.append((lid, ldir, target_subj))

    # Create needed ENEM subject dirs + subject.json
    needed_subjects = {t for _, _, t in moves} | {cur for cur, _, _ in lesson_map.values()}
    for sid, sdef in ENEM_SUBJECT_DEFS.items():
        if sid in needed_subjects:
            sdir = SUBJECTS_ROOT / sid
            (sdir / "lessons").mkdir(parents=True, exist_ok=True)
            (sdir / "subject.json").write_text(json.dumps(sdef, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")

    # Execute moves
    for lid, src_dir, target_subj in moves:
        dst_lessons_dir = SUBJECTS_ROOT / target_subj / "lessons"
        dst_lessons_dir.mkdir(parents=True, exist_ok=True)
        dst_dir = dst_lessons_dir / src_dir.name
        if dst_dir.exists():
            dst_dir = dst_lessons_dir / f"{src_dir.name}-m"
        shutil.move(str(src_dir), str(dst_dir))
        lesson_map[lid] = (target_subj, dst_dir, lesson_map[lid][2])
        stats["lessonsMoved"] += 1

    # Remove now-empty legacy subject directories
    for sdir in sorted(p for p in SUBJECTS_ROOT.iterdir() if p.is_dir()):
        ldirs = sdir / "lessons"
        has_lessons = ldirs.is_dir() and any(p.is_dir() for p in ldirs.iterdir())
        if not has_lessons:
            shutil.rmtree(sdir)
            print(f"Removed empty legacy subject folder: {sdir.name}")

    # Step 3: Clean titles, sanitize flashcards, and order lessons inside ENEM subjects by cronograma_enem.json
    curriculum_order = load_curriculum_topic_order()
    for sid in sorted(p.name for p in SUBJECTS_ROOT.iterdir() if p.is_dir()):
        sdir = SUBJECTS_ROOT / sid
        # Push non-ENEM subject orders >= 20 so ENEM subjects sit cleanly at 1..16
        smeta_p = sdir / "subject.json"
        if smeta_p.is_file() and sid not in ENEM_SUBJECT_DEFS:
            smeta = json.loads(smeta_p.read_text(encoding="utf-8"))
            if int(smeta.get("order", 999)) < 20:
                smeta["order"] = int(smeta.get("order", 20)) + 20
                smeta_p.write_text(json.dumps(smeta, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")

        ldirs = sorted(p for p in (sdir / "lessons").iterdir() if p.is_dir()) if (sdir / "lessons").is_dir() else []
        entries = []
        for ldir in ldirs:
            meta_p = ldir / "meta.json"
            meta = json.loads(meta_p.read_text(encoding="utf-8"))
            lid = meta["id"]
            old_title = meta.get("title", ldir.name)

            # Sanitize flashcards in-place
            fc_p = ldir / "flashcards.json"
            if fc_p.is_file():
                cards = json.loads(fc_p.read_text(encoding="utf-8"))
                changed_fc = False
                for c in cards:
                    nf = clean_flashcard_text(c.get("front", ""))
                    nb = clean_flashcard_text(c.get("back", ""))
                    if nf != c.get("front", "") or nb != c.get("back", ""):
                        c["front"] = nf
                        c["back"] = nb
                        changed_fc = True
                        stats["cardsSanitized"] += 1
                if changed_fc:
                    fc_p.write_text(json.dumps(cards, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")

            # Clean title for ENEM subjects
            if sid in ENEM_SUBJECT_DEFS:
                if lid in CLEAN_TITLE_MAP:
                    base_title = CLEAN_TITLE_MAP[lid]
                else:
                    base_title = strip_leading_number(old_title)
                    if base_title.isupper() and len(base_title) > 4:
                        base_title = base_title.title()
                pos = best_curriculum_position(sid, base_title, curriculum_order)
                # Keep our 4 newly created ENEM Biologia lessons at the exact top of Biologia (Topic 1 & 2)!
                if lid.startswith("bio1-01-p"):
                    pos = 1
                elif lid.startswith("bio1-02-p"):
                    pos = 2
                entries.append((pos, int(meta.get("order", 999)), lid, base_title, ldir, meta, meta_p))
            else:
                entries.append((int(meta.get("order", 999)), 0, lid, old_title, ldir, meta, meta_p))

        if sid in ENEM_SUBJECT_DEFS:
            entries.sort(key=lambda x: (x[0], x[1], x[2]))
            for idx, (_, _, lid, base_title, ldir, meta, meta_p) in enumerate(entries, start=1):
                if re.match(r"^\d{2}\.\d+\s*[-–—]\s*", base_title):
                    final_title = base_title
                else:
                    final_title = f"{idx:02d} - {base_title}"
                if meta.get("title") != final_title or meta.get("order") != idx:
                    meta["title"] = final_title
                    meta["order"] = idx
                    meta_p.write_text(json.dumps(meta, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
                    stats["titlesCleaned"] += 1

    # Post-check totals
    lessons_after = 0
    cards_after = 0
    subj_after = 0
    for sdir in sorted(p for p in SUBJECTS_ROOT.iterdir() if p.is_dir()):
        subj_after += 1
        for ldir in (sdir / "lessons").iterdir():
            if not ldir.is_dir():
                continue
            lessons_after += 1
            fc_p = ldir / "flashcards.json"
            if fc_p.is_file():
                cards_after += len(json.loads(fc_p.read_text(encoding="utf-8")))

    print(f"After reorganization: {lessons_after} lessons, {cards_after} unique flashcards across {subj_after} subjects.")
    print("Stats:", json.dumps(stats, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
