#!/usr/bin/env python3
"""
Reads content/curriculum/progress.json and prints the next pending lesson part
in strict PDF curriculum order so scheduled background runs stay deterministic.
"""

from __future__ import annotations

import json
import sys
from pathlib import Path

PART_LABELS = {
    1: ("Básico", "Fundamentos e Conceitos Essenciais"),
    2: ("Intermediário", "Aprofundamento e Aplicações"),
    3: ("Avançado", "Nível Avançado, Conexões e Pegadinhas ENEM"),
}


def main() -> int:
    progress_path = Path("content/curriculum/progress.json")
    if not progress_path.is_file():
        print("ERROR: content/curriculum/progress.json not found.", file=sys.stderr)
        return 1

    data = json.loads(progress_path.read_text(encoding="utf-8"))
    for item in data.get("queue", []):
        completed = int(item.get("completedParts", 0))
        planned = int(item.get("plannedParts", 3))
        if item.get("status") != "completed" and completed < planned:
            next_part = completed + 1
            level, focus = PART_LABELS.get(next_part, ("Avançado", f"Parte {next_part}"))
            result = {
                "done": False,
                "queueOrder": item["queueOrder"],
                "subjectId": item["subjectId"],
                "subjectName": item["subjectName"],
                "category": item["category"],
                "accentColor": item["accentColor"],
                "topicId": item["topicId"],
                "topicOrder": item["topicOrder"],
                "topicTitle": item["topicTitle"],
                "partNumber": next_part,
                "plannedParts": planned,
                "level": level,
                "partFocus": focus,
                "needsVisualDiagrams": item.get("needsVisualDiagrams", False),
                "alreadyGeneratedIds": item.get("generatedLessonIds", []),
                "totalTopics": data.get("totalTopics", 0),
                "completedTopics": data.get("completedTopics", 0),
                "totalGeneratedLessons": data.get("totalGeneratedLessons", 0),
            }
            print(json.dumps(result, ensure_ascii=False, indent=2))
            return 0

    print(json.dumps({"done": True, "message": "All curriculum topics completed!"}, ensure_ascii=False))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
