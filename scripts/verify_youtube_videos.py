#!/usr/bin/env python3
"""
Verifies candidate YouTube video URLs or IDs via YouTube's official public
oEmbed endpoint so MentorIA lessons only include real, active, embeddable
videos with accurate titles and channel names.
"""

from __future__ import annotations

import argparse
import json
import re
import sys
import urllib.error
import urllib.parse
import urllib.request
from typing import Any

YT_ID_PATTERNS = (
    re.compile(r"(?:youtube\.com/watch\?.*?v=|youtu\.be/|youtube\.com/embed/|youtube\.com/shorts/)([A-Za-z0-9_-]{11})"),
    re.compile(r"^([A-Za-z0-9_-]{11})$"),
)


def extract_video_id(raw: str) -> str | None:
    s = raw.strip()
    for pat in YT_ID_PATTERNS:
        m = pat.search(s)
        if m:
            return m.group(1)
    return None


def verify_oembed(video_id: str) -> tuple[str, dict[str, Any] | None]:
    watch_url = f"https://www.youtube.com/watch?v={video_id}"
    oembed_url = f"https://www.youtube.com/oembed?url={urllib.parse.quote(watch_url, safe='')}&format=json"
    req = urllib.request.Request(
        oembed_url,
        headers={"User-Agent": "MentorIA-Content-Verifier/1.0"},
    )
    try:
        with urllib.request.urlopen(req, timeout=12) as resp:
            if resp.status != 200:
                return ("invalid", None)
            data = json.loads(resp.read().decode("utf-8"))
            title = (data.get("title") or "").strip()
            channel = (data.get("author_name") or "").strip()
            if not title:
                return ("invalid", None)
            return (
                "ok",
                {
                    "videoId": video_id,
                    "title": title,
                    "channel": channel,
                    "thumbnailUrl": f"https://img.youtube.com/vi/{video_id}/hqdefault.jpg",
                },
            )
    except urllib.error.HTTPError:
        return ("invalid", None)
    except (urllib.error.URLError, TimeoutError, OSError, ValueError):
        return ("network_blocked", None)


def main() -> int:
    parser = argparse.ArgumentParser(description="Verify YouTube videos via official oEmbed.")
    parser.add_argument("videos", nargs="+", help="YouTube URLs or 11-char video IDs.")
    parser.add_argument("--out", default=None, help="Optional output JSON file path.")
    args = parser.parse_args()

    verified: list[dict[str, Any]] = []
    seen: set[str] = set()
    network_blocked = False
    for raw in args.videos:
        vid = extract_video_id(raw)
        if not vid or vid in seen:
            continue
        seen.add(vid)
        status, info = verify_oembed(vid)
        if status == "ok" and info:
            verified.append(info)
        elif status == "network_blocked":
            network_blocked = True
            print(f"[NETWORK_BLOCKED] Could not reach youtube.com oEmbed for: {raw}", file=sys.stderr)
        else:
            print(f"[SKIP] Unavailable or non-embeddable video: {raw}", file=sys.stderr)

    output = json.dumps(verified, ensure_ascii=False, indent=2) + "\n"
    if args.out:
        with open(args.out, "w", encoding="utf-8") as f:
            f.write(output)
        print(f"Saved {len(verified)} verified video(s) to {args.out}")
    else:
        print(output)
    if verified:
        return 0
    return 2 if network_blocked else 1


if __name__ == "__main__":
    raise SystemExit(main())
