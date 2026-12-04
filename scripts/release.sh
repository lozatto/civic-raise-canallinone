#!/usr/bin/env bash
# Builds the APK from the committed sources and publishes it as a GitHub Release.
# STANDARD: run this after every change that goes into the APK (commit first, then release).
#
# Usage: scripts/release.sh ["short note"] [--stable]
#   tag   = v<YYYY.MM.DD>-<short sha>   (a second release on the same commit is refused)
#   Releases are marked PRE-RELEASE unless --stable is given (nothing here is validated in the car by default).
# Needs: gh auth login (once), a clean working tree, and the build prerequisites of scripts/build.sh.
set -euo pipefail
# In GitHub Actions, show WHICH command failed as an error annotation (the log lines alone end as "exit code 1").
if [ -n "${GITHUB_ACTIONS:-}" ]; then trap 'echo "::error title=$(basename "$0") failed::line $LINENO: $BASH_COMMAND" >&2' ERR; fi
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"; cd "$ROOT"
NOTE=""; PRE="--prerelease"
for a in "$@"; do case "$a" in --stable) PRE="" ;; *) NOTE="$a" ;; esac; done

gh auth status >/dev/null 2>&1 || { echo "gh is not logged in: run 'gh auth login'" >&2; exit 1; }
[ -z "$(git status --porcelain)" ] || { echo "working tree not clean: commit first (the APK must match a commit)" >&2; git status --short >&2; exit 1; }
if [ -n "${GITHUB_ACTIONS:-}" ]; then
  # In Actions the checkout IS the pushed commit; a newer push may already have moved origin/main (queued runs).
  [ "$(git rev-parse HEAD)" = "${GITHUB_SHA:-$(git rev-parse HEAD)}" ] || { echo "HEAD differs from GITHUB_SHA" >&2; exit 1; }
else
  git fetch -q origin
  [ "$(git rev-parse HEAD)" = "$(git rev-parse origin/main)" ] || { echo "HEAD is not pushed: run 'git push' first" >&2; exit 1; }
fi

SHA="$(git rev-parse --short HEAD)"; TAG="v$(date +%Y.%m.%d)-$SHA"
gh release view "$TAG" >/dev/null 2>&1 && { echo "release $TAG already exists" >&2; exit 1; }
APK="dist/CanAllInOne-$TAG.apk"
scripts/build.sh "$APK"
HASH="$(sha256sum "$APK" | cut -d' ' -f1)"; echo "$HASH  $(basename "$APK")" > "$APK.sha256"

# Previous published release (drafts excluded: the private draft 'stock-apk' only stores the stock APK).
PREV="$(gh release list --exclude-drafts --limit 1 --json tagName --jq '.[0].tagName' 2>/dev/null || true)"
git fetch -q --tags origin 2>/dev/null || true
if [ -n "$PREV" ] && git rev-parse -q --verify "$PREV^{commit}" >/dev/null 2>&1; then RANGE="$PREV..HEAD"
elif git rev-parse -q --verify "HEAD~10" >/dev/null 2>&1; then RANGE="HEAD~10..HEAD"
else RANGE="HEAD"; fi
NOTES="$(mktemp)"; {
  [ -n "$NOTE" ] && printf '%s\n\n' "$NOTE"
  echo "## Changes"; git log --no-merges --format='- %s (%h)' $RANGE
  cat <<TXT

## Install / test
- Signed with the platform key; meant for NWD head units (tested target: K4811 + RZ-HD06). **Back up the APK currently installed first.**
- Experimental features are OFF by default (flags are empty files in \`Download/\`, see README): \`can_btname.on\`, \`can_media_nohijack.on\`, \`can_mediafix.off\`.
- Field log: \`Download/can_monitor.log\`.
- Offline tests do not replace testing in the car. Status of each change is in the README.

SHA-256: \`$HASH\`
TXT
} > "$NOTES"
gh release create "$TAG" "$APK" "$APK.sha256" --target "$(git rev-parse HEAD)" --title "$TAG" --notes-file "$NOTES" $PRE
rm -f "$NOTES"
echo "released $TAG"
