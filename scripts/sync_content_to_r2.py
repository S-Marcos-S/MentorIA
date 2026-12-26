#!/usr/bin/env python3
"""Sync MentorIA content and lesson audio to the public Cloudflare R2 bucket.

Run after pushing content changes to GitHub:

    python3 scripts/sync_content_to_r2.py

The GitHub repository remains the source of truth and the in-app fallback.
This script uploads every file under content/ under the same key, plus each
manifest audio as audio/<file>.mp3. Local audio files are read from
~/Downloads/audioAulas when present; missing files are downloaded from the
audioUrl recorded in the manifest (the GitHub media release).

The manifest uploads last, only when every other upload succeeded, so it
never points at missing objects. On Cloudflare HTTP 429 rate limits the
script waits with growing pauses (and a rerun resumes where it stopped,
skipping objects already current); lowering --concurrency also helps.

Authentication never reads a raw secret from this repository. In the Muse
environment it uses the registered custom.cloudflare credential through the
dynamic credential surrogate. Outside that environment, set
CLOUDFLARE_API_TOKEN in the shell before running.
"""

from __future__ import annotations

import argparse
import concurrent.futures
import hashlib
import json
import mimetypes
import os
import sys
import tempfile
import time
import urllib.error
import urllib.parse
import urllib.request
from pathlib import Path

ACCOUNT_ID = "5151b9ec3dabad6165578f87be53b769"
BUCKET = "mentoria-content"
API_HOST = "api.cloudflare.com"
API_BASE = f"https://{API_HOST}/client/v4/accounts/{ACCOUNT_ID}/r2/buckets/{BUCKET}"
REPO_ROOT = Path(__file__).resolve().parent.parent
DEFAULT_AUDIO_DIR = Path.home() / "Downloads" / "audioAulas"


class NoRedirect(urllib.request.HTTPRedirectHandler):
    def redirect_request(self, *args):  # noqa: ANN002 - urllib signature
        raise RuntimeError("redirect refused, verify the endpoint")


OPENER = urllib.request.build_opener(NoRedirect())


def add_auth(request: urllib.request.Request) -> None:
    token = os.environ.get("CLOUDFLARE_API_TOKEN")
    if token:
        request.add_header("Authorization", f"Bearer {token}")
        return
    sys.path.insert(0, "/opt/muse/skills/custom-connector-setup/bin")
    from dynamic_credentials import add_surrogate_to_request

    add_surrogate_to_request(request, "custom.cloudflare", allowed_hosts=[API_HOST])


def api_request(method: str, path: str, data: bytes | None = None,
                content_type: str = "application/json") -> tuple[int, dict]:
    request = urllib.request.Request(
        API_BASE + path,
        data=data,
        method=method,
        headers={"Accept": "application/json", "Content-Type": content_type},
    )
    add_auth(request)
    try:
        with OPENER.open(request, timeout=120) as response:
            return response.status, json.loads(response.read().decode("utf-8", "replace"))
    except urllib.error.HTTPError as error:
        raw = error.read().decode("utf-8", "replace")
        try:
            return error.code, json.loads(raw)
        except json.JSONDecodeError:
            return error.code, {"success": False, "errors": [{"message": raw[:300]}]}


def list_existing() -> dict[str, dict]:
    """Return current bucket objects keyed by object key (size and etag)."""
    existing: dict[str, dict] = {}
    cursor = None
    while True:
        query = {"per_page": "1000"}
        if cursor:
            query["cursor"] = cursor
        # Cloudflare rate-limits (HTTP 429, code 971) after bulk uploads;
        # wait it out with growing pauses instead of failing the whole sync.
        for attempt in range(10):
            status, body = api_request("GET", "/objects?" + urllib.parse.urlencode(query))
            if status != 429 and status < 500:
                break
            wait = min(30 * (attempt + 1), 180)
            print(f"listing rate-limited (HTTP {status}), waiting {wait}s", flush=True)
            time.sleep(wait)
        if status >= 400 or not body.get("success", False):
            raise RuntimeError(f"listing bucket failed: HTTP {status} {body.get('errors')}")
        result = body.get("result") or []
        if isinstance(result, dict):
            objects = result.get("objects") or []
            cursor = result.get("cursor")
        else:
            objects = result
            cursor = (body.get("result_info") or {}).get("cursor")
        for obj in objects:
            key = obj.get("key")
            if key:
                existing[key] = obj
        if not cursor or not objects:
            return existing


def md5_of(path: Path) -> str:
    digest = hashlib.md5()
    with path.open("rb") as handle:
        for chunk in iter(lambda: handle.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def is_current(existing: dict[str, dict], key: str, path: Path) -> bool:
    obj = existing.get(key)
    if not obj:
        return False
    size = obj.get("size")
    if size is not None and int(size) != path.stat().st_size:
        return False
    etag = str(obj.get("etag") or "").strip('"')
    if len(etag) == 32 and all(c in "0123456789abcdef" for c in etag.lower()):
        return etag.lower() == md5_of(path)
    return size is not None


def upload_one(job: tuple[str, Path]) -> tuple[str, int, str]:
    key, path = job
    quoted_key = urllib.parse.quote(key, safe="/")
    content_type = mimetypes.guess_type(path.name)[0] or "application/octet-stream"
    if path.suffix == ".md":
        content_type = "text/markdown; charset=utf-8"
    elif path.suffix == ".json":
        content_type = "application/json; charset=utf-8"
    elif path.suffix == ".mp3":
        content_type = "audio/mpeg"
    data = path.read_bytes()
    last_error = ""
    for attempt in range(8):
        try:
            status, body = api_request(
                "PUT", f"/objects/{quoted_key}", data=data, content_type=content_type
            )
        except OSError as error:  # timeouts and connection resets are retryable
            last_error = str(error)
            time.sleep(2 ** attempt * 2)
            continue
        if status < 400 and body.get("success", True):
            return key, path.stat().st_size, "uploaded"
        last_error = f"HTTP {status} {body.get('errors')}"
        if status == 429:
            # Rate limit window is minutes long; short retries just extend it.
            time.sleep(min(30 * (attempt + 1), 180))
            continue
        if status >= 500:
            time.sleep(2 ** attempt * 2)
            continue
        break
    raise RuntimeError(f"upload failed for {key}: {last_error}")


def content_jobs() -> list[tuple[str, Path]]:
    jobs = []
    for path in sorted((REPO_ROOT / "content").rglob("*")):
        if path.is_file():
            jobs.append((path.relative_to(REPO_ROOT).as_posix(), path))
    # The manifest goes last so it never points at objects not uploaded yet.
    jobs.sort(key=lambda job: job[0] == "content/manifest.json")
    return jobs


def audio_jobs(audio_dir: Path, temp_dir: Path) -> list[tuple[str, Path]]:
    manifest = json.loads((REPO_ROOT / "content" / "manifest.json").read_text(encoding="utf-8"))
    jobs: list[tuple[str, Path]] = []
    seen: set[str] = set()
    for subject in manifest.get("subjects", []):
        for lesson in subject.get("lessons", []):
            url = lesson.get("audioUrl")
            if not url:
                continue
            name = url.rsplit("/", 1)[-1]
            if name in seen:
                continue
            seen.add(name)
            local = audio_dir / name
            if not local.is_file():
                local = temp_dir / name
                print(f"downloading missing audio from manifest URL: {name}", flush=True)
                request = urllib.request.Request(url, headers={"User-Agent": "MentorIA-R2-Sync"})
                with urllib.request.urlopen(request, timeout=180) as response, local.open("wb") as out:
                    while True:
                        chunk = response.read(1024 * 1024)
                        if not chunk:
                            break
                        out.write(chunk)
            jobs.append((f"audio/{name}", local))
    return jobs


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--only", choices=("all", "content", "audio"), default="all")
    parser.add_argument("--audio-dir", type=Path, default=DEFAULT_AUDIO_DIR)
    parser.add_argument("--concurrency", type=int, default=8)
    parser.add_argument("--force", action="store_true", help="upload even if size/etag match")
    parser.add_argument("--dry-run", action="store_true")
    args = parser.parse_args()

    with tempfile.TemporaryDirectory(prefix="mentoria-r2-") as tmp:
        jobs: list[tuple[str, Path]] = []
        if args.only in ("all", "audio"):
            jobs.extend(audio_jobs(args.audio_dir, Path(tmp)))
        if args.only in ("all", "content"):
            jobs.extend(content_jobs())

        existing = {} if args.force else list_existing()
        pending = [job for job in jobs if args.force or not is_current(existing, job[0], job[1])]
        skipped = len(jobs) - len(pending)
        total_bytes = sum(path.stat().st_size for _, path in pending)
        print(
            f"objects={len(jobs)} pending={len(pending)} skipped={skipped} "
            f"pending_bytes={total_bytes}",
            flush=True,
        )
        if args.dry_run:
            return 0

        # Keep content/manifest.json as the very last upload.
        manifest_jobs = [job for job in pending if job[0] == "content/manifest.json"]
        regular_jobs = [job for job in pending if job[0] != "content/manifest.json"]
        uploaded = 0
        uploaded_bytes = 0
        failures: list[str] = []
        with concurrent.futures.ThreadPoolExecutor(max_workers=max(1, args.concurrency)) as pool:
            futures = {pool.submit(upload_one, job): job[0] for job in regular_jobs}
            for future in concurrent.futures.as_completed(futures):
                try:
                    _, size, _ = future.result()
                    uploaded += 1
                    uploaded_bytes += size
                    if uploaded % 100 == 0:
                        print(f"uploaded={uploaded}/{len(pending)} bytes={uploaded_bytes}", flush=True)
                except Exception as error:  # report every failure, keep going
                    failures.append(str(error))
                    print(f"ERROR {error}", flush=True)
        for job in manifest_jobs:
            if failures:
                print("manifest not uploaded because earlier uploads failed", flush=True)
                break
            _, size, _ = upload_one(job)
            uploaded += 1
            uploaded_bytes += size
        print(
            f"done uploaded={uploaded} skipped={skipped} bytes={uploaded_bytes} "
            f"failures={len(failures)}",
            flush=True,
        )
        return 1 if failures else 0


if __name__ == "__main__":
    raise SystemExit(main())
