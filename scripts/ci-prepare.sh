#!/usr/bin/env bash
# Prepares a CLEAN checkout for scripts/build.sh (used by the GitHub Actions workflow; also runnable locally).
# Creates, all git-ignored: tools/apktool_3.0.3.jar, tools/platform.{pk8,x509.pem}, APK_ORIGINAL/CanAllInOne.apk, work_apk/.
#
# Required env:
#   PLATFORM_PK8_B64, PLATFORM_X509_B64   base64 of tools/platform.pk8 and tools/platform.x509.pem (signing key/cert)
#   STOCK_APK_URL                         direct URL (https:// or file://) of the STOCK NWD CanAllInOne.apk
# Optional env:
#   STOCK_APK_TOKEN                       sent as "Authorization: Bearer" (for a private GitHub release asset API URL)
#   APKTOOL_URL                           default: official Apktool 3.0.3 release
# The downloaded files are checked against scripts/apktool.sha256 and scripts/stock-apk.sha256 (build aborts on mismatch).
set -euo pipefail
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"; cd "$ROOT"
die() { echo "ci-prepare: $*" >&2; [ -z "${GITHUB_ACTIONS:-}" ] || echo "::error title=ci-prepare::$*" >&2; exit 1; }
for v in PLATFORM_PK8_B64 PLATFORM_X509_B64 STOCK_APK_URL; do
  [ -n "${!v:-}" ] || die "secret/env $v is empty. See README (\"GitHub Actions\") for the one-time setup."
done
mkdir -p tools APK_ORIGINAL
check() { (cd "$(dirname "$2")" && echo "$(cut -d' ' -f1 "$ROOT/$1")  $(basename "$2")" | sha256sum -c - >/dev/null) || die "sha256 mismatch for $2"; }

APKTOOL_URL="${APKTOOL_URL:-https://github.com/iBotPeaches/Apktool/releases/download/v3.0.3/apktool_3.0.3.jar}"
curl -fsSL --retry 3 -o tools/apktool_3.0.3.jar "$APKTOOL_URL" || die "could not download apktool"
check scripts/apktool.sha256 tools/apktool_3.0.3.jar

printf '%s' "$PLATFORM_PK8_B64" | base64 -d > tools/platform.pk8 || die "PLATFORM_PK8_B64 is not valid base64"
printf '%s' "$PLATFORM_X509_B64" | base64 -d > tools/platform.x509.pem || die "PLATFORM_X509_B64 is not valid base64"
chmod 600 tools/platform.pk8
openssl x509 -in tools/platform.x509.pem -noout >/dev/null 2>&1 || die "platform.x509.pem is not a valid certificate"

AUTH=(); [ -z "${STOCK_APK_TOKEN:-}" ] || AUTH=(-H "Authorization: Bearer $STOCK_APK_TOKEN" -H "Accept: application/octet-stream")
curl -fsSL --retry 3 "${AUTH[@]}" -o APK_ORIGINAL/CanAllInOne.apk "$STOCK_APK_URL" || die "could not download the stock APK from STOCK_APK_URL"
check scripts/stock-apk.sha256 APK_ORIGINAL/CanAllInOne.apk

rm -rf work_apk
bash scripts/prepare-workapk.sh
echo "ci-prepare: ready"
