#!/usr/bin/env bash
# Decodes APK_ORIGINAL/CanAllInOne.apk into work_apk/ (needed once, before scripts/build.sh).
# Refuses to overwrite an existing work_apk/. Usage: scripts/prepare-workapk.sh
set -euo pipefail
# In GitHub Actions, show WHICH command failed as an error annotation (the log lines alone end as "exit code 1").
if [ -n "${GITHUB_ACTIONS:-}" ]; then trap 'echo "::error title=$(basename "$0") failed::line $LINENO: $BASH_COMMAND" >&2' ERR; fi
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"; cd "$ROOT"
[ -f APK_ORIGINAL/CanAllInOne.apk ] || { echo "missing APK_ORIGINAL/CanAllInOne.apk (put the stock APK there)" >&2; exit 1; }
[ ! -e work_apk ] || { echo "work_apk/ already exists; remove it yourself if you want a fresh decode" >&2; exit 1; }
APKTOOL="$(ls tools/apktool*.jar | head -1)"
java -jar "$APKTOOL" d -f APK_ORIGINAL/CanAllInOne.apk -o work_apk
echo "work_apk/ ready"
