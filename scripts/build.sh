#!/usr/bin/env bash
# Builds the patched CanAllInOne APK on Linux/macOS from the 5 Java sources in this repo.
# Same pipeline as AGENTS.md (javac -> d8 -> apktool smali -> inject -> apktool b -> zipalign -> apksigner),
# but it works on a TEMP COPY of work_apk/ and writes only to dist/. It never touches work_apk/, APK_PATCHED/
# or APK_ORIGINAL/.
#
# Usage: scripts/build.sh [output-name.apk]        (default: dist/CanAllInOne-patched.apk)
# Env:   ANDROID_SDK (default ~/Android/Sdk), BUILD_TOOLS (default 36.0.0), PLATFORM (default android-37.0)
set -euo pipefail
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"; cd "$ROOT"
SDK="${ANDROID_SDK:-$HOME/Android/Sdk}"; BT="$SDK/build-tools/${BUILD_TOOLS:-36.0.0}"
ANDROID_JAR="$SDK/platforms/${PLATFORM:-android-37.0}/android.jar"
APKTOOL="$(ls tools/apktool*.jar | head -1)"
OUT="${1:-dist/CanAllInOne-patched.apk}"
for f in "$ANDROID_JAR" "$BT/d8" "$BT/zipalign" "$BT/apksigner" "$APKTOOL" tools/platform.pk8 tools/platform.x509.pem work_apk; do
  [ -e "$f" ] || { echo "missing: $f" >&2; exit 1; }
done
T="$(mktemp -d)"; trap 'rm -rf "$T"' EXIT
S=rea_source/sources/com/nwd/can/service/impl
mkdir -p "$T/classes" "$T/dex" dist "$(dirname "$OUT")"

javac -J-Xss8m -Xlint:-options -source 1.8 -target 1.8 -encoding UTF-8 -bootclasspath "$ANDROID_JAR" \
  -classpath "stubs:rea_source/sources" -sourcepath "stubs:rea_source/sources" -d "$T/classes" \
  $S/manager/nwd/CanMonitorLogger.java $S/manager/nwd/CanSourceManager.java $S/manager/nwd/MediaSessionWatcher.java \
  $S/carcase/honda/raise/CanProtocalUtil.java $S/carcase/honda/raise/CanManager.java

# keep ONLY the 5 target classes (and their $ inner classes)
: > "$T/kept.txt"
while IFS= read -r f; do
  b="$(basename "$f" .class)"
  for k in CanMonitorLogger CanProtocalUtil CanManager CanSourceManager MediaSessionWatcher; do
    if [ "$b" = "$k" ] || [[ "$b" == "$k\$"* ]]; then echo "$f" >> "$T/kept.txt"; fi
  done
done < <(find "$T/classes" -name '*.class')
"$BT/d8" --min-api 21 --output "$T/dex" $(cat "$T/kept.txt")
python3 -c "import zipfile,sys;z=zipfile.ZipFile(sys.argv[1],'w',zipfile.ZIP_DEFLATED);z.write(sys.argv[2],'classes.dex');z.close()" "$T/dex_only.zip" "$T/dex/classes.dex"
java -jar "$APKTOOL" d -f -r "$T/dex_only.zip" -o "$T/smali" >/dev/null 2>&1

cp -r work_apk "$T/work"
RD="$T/work/smali/com/nwd/can/service/impl/carcase/honda/raise"; ND="$T/work/smali_classes2/com/nwd/can/service/impl/manager/nwd"
for n in CanManager CanProtocalUtil; do rm -f "$RD/$n.smali" "$RD/$n"\$*.smali; done
for n in CanMonitorLogger CanSourceManager MediaSessionWatcher; do rm -f "$ND/$n.smali" "$ND/$n"\$*.smali; done
cp -f "$T"/smali/smali/com/nwd/can/service/impl/carcase/honda/raise/* "$RD/"
cp -f "$T"/smali/smali/com/nwd/can/service/impl/manager/nwd/* "$ND/"

java -jar "$APKTOOL" b "$T/work" -o "$T/unsigned.apk" >/dev/null
"$BT/zipalign" -f -p 4 "$T/unsigned.apk" "$T/aligned.apk"
"$BT/apksigner" sign --key tools/platform.pk8 --cert tools/platform.x509.pem --out "$OUT" "$T/aligned.apk"
"$BT/apksigner" verify -v "$OUT" | head -3
rm -f "$OUT.idsig"
echo "built: $OUT ($(du -h "$OUT" | cut -f1))  sha256=$(sha256sum "$OUT" | cut -d' ' -f1)"
