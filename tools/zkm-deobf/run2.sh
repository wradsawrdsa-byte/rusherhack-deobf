#!/usr/bin/env bash
# deobf-tools pipeline step 3: decompile the cleaned jar with the -dbf=1 Vineflower fork.
set -u
ROOT=/c/Users/Saturn/Downloads/rusherdeobf
TOOLS=/c/Users/Saturn/Downloads/_deobftools/deobf-tools-main
JAVA="/c/Program Files/Eclipse Adoptium/jdk-21.0.13.10002-hotspot/bin/java"
OUT=$ROOT/zkm-out
mkdir -p "$OUT/src"

echo "== vineflower =="
cd "$ROOT" || exit 1
"$JAVA" -Xmx8g -jar "$TOOLS/bin/deobf-vineflower.jar" \
    -e="$ROOT/libs/client-intermediary.jar" \
    -e="$ROOT/libs/rusher-aliases.jar" \
    -log=WARN \
    "$OUT/step2.jar" "$OUT/src" > "$OUT/logs/vineflower.log" 2>&1
echo "vineflower exit=$?"
tail -25 "$OUT/logs/vineflower.log"
echo "files: $(find "$OUT/src" -name '*.java' | wc -l)"
echo "DONE-VINEFLOWER"
