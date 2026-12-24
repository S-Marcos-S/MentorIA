#!/usr/bin/env python3
"""
Updates content/curriculum/progress.json after a scheduled run publishes a new
lesson part for a curriculum topic.
"""

from __future__ import annotations

import argparse
import json
import sys
from datetime import datetime, timezone
from pathlib import Path


def main() -> int:
    parser = argparse.ArgumentParser(description="Mark a curriculum lesson part as completed.")
    parser.add_argument("--topic-id", required=True)
    parser.add_argument("--lesson-id", required=True)
    parser.add_argument("--part-number", type=int, required=True)
    args = parser.parse_args()

    progress_path = Path("content/curriculum/progress.json")
    data = json.loads(progress_path.read_text(encoding="utf-8"))

    found = False
    for item in data.get("queue", []):
        if item["topicId"] == args.topic_id:
            found = True
            ids = item.setdefault("generatedLessonIds", [])
            if args.lesson_id not in ids:
                ids.append(args.lesson_id)
            item["completedParts"] = max(int(item.get("completedParts", 0)), args.part_number, len(ids))
            planned = int(item.get("plannedParts", 3))
            item["status"] = "completed" if item["completedParts"] >= planned else "in_progress"
            break

    if not found:
        print(f"ERROR: Topic {args.topic_id} not found in progress.json", file=sys.stderr)
        return 1

    data["totalGeneratedLessons"] = sum(len(x.get("generatedLessonIds", [])) for x in data["queue"])
    data["completedTopics"] = sum(1 for x in data["queue"] if x.get("status") == "completed")
    data["updatedAt"] = datetime.now(timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ")

    progress_path.write_text(json.dumps(data, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print(f"Updated progress.json: topic={args.topic_id}, part={args.part_number}, totalGeneratedLessons={data['totalGeneratedLessons']}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
