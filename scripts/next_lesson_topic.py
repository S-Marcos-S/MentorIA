#!/usr/bin/env python3
"""
Reads content/curriculum/progress.json and prints the next N pending lesson
parts in strict PDF curriculum order so scheduled background runs can batch
multiple topics in parallel without collisions.
"""

from __future__ import annotations

import argparse
import json
import sys
from pathlib import Path

PART_LABELS = {
    1: ("Básico", "Fundamentos e Conceitos Essenciais"),
    2: ("Intermediário", "Aprofundamento e Aplicações"),
    3: ("Avançado", "Nível Avançado, Conexões e Pegadinhas ENEM"),
}


def main() -> int:
    parser = argparse.ArgumentParser(description="Fetch next pending lesson part(s) from curriculum queue.")
    parser.add_argument("--count", type=int, default=1, help="Number of upcoming lesson parts to return.")
    args = parser.parse_args()

    progress_path = Path("content/curriculum/progress.json")
    if not progress_path.is_file():
        print("ERROR: content/curriculum/progress.json not found.", file=sys.stderr)
        return 1

    data = json.loads(progress_path.read_text(encoding="utf-8"))
    upcoming = []

    for item in data.get("queue", []):
        if len(upcoming) >= args.count:
            break
        completed = int(item.get("completedParts", 0))
        planned = int(item.get("plannedParts", 3))
        if item.get("status") == "completed" or completed >= planned:
            continue

        for next_part in range(completed + 1, planned + 1):
            if len(upcoming) >= args.count:
                break
            level, focus = PART_LABELS.get(next_part, ("Avançado", f"Parte {next_part}"))
            upcoming.append({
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
            })

    if not upcoming:
        print(json.dumps({"done": True, "items": [], "message": "All curriculum topics completed!"}, ensure_ascii=False))
        return 0

    if args.count == 1:
        result = {
            "done": False,
            **upcoming[0],
            "totalTopics": data.get("totalTopics", 0),
            "completedTopics": data.get("completedTopics", 0),
            "totalGeneratedLessons": data.get("totalGeneratedLessons", 0),
        }
    else:
        result = {
            "done": False,
            "count": len(upcoming),
            "totalTopics": data.get("totalTopics", 0),
            "completedTopics": data.get("completedTopics", 0),
            "totalGeneratedLessons": data.get("totalGeneratedLessons", 0),
            "items": upcoming,
        }

    print(json.dumps(result, ensure_ascii=False, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
