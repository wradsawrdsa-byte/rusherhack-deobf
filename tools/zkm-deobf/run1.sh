#!/usr/bin/env bash
# deobf-tools pipeline step 1+2: ZKM rewrite (strings/indy/flattening) then lambda restore.
set -u
ROOT=/c/Users/Saturn/Downloads/rusherdeobf
TOOLS=/c/Users/Saturn/Downloads/_deobftools/deobf-tools-main
JAVA="/c/Program Files/Eclipse Adoptium/jdk-21.0.13.10002-hotspot/bin/java"
IN=/c/Users/Saturn/Downloads/rusherhack-crackedbysub5larp.jar
OUT=$ROOT/zkm-out
LIBS=$ROOT/libs/client-intermediary.jar
mkdir -p "$OUT/logs"

echo "== zkm rewrite =="
cd "$ROOT" || exit 1
"$JAVA" -Xmx8g -jar "$TOOLS/bin/zkm-deobf.jar" rewrite \
    "$IN" "$OUT/step1.jar" "$OUT/strings.txt" "$OUT/report.txt" \
    - - "$LIBS" - > "$OUT/logs/rewrite.log" 2>&1
echo "rewrite exit=$?"
tail -40 "$OUT/logs/rewrite.log"
ls -la "$OUT/step1.jar" 2>/dev/null

echo "== zkm lambdas =="
"$JAVA" -Xmx8g -jar "$TOOLS/bin/zkm-deobf.jar" lambdas \
    "$OUT/step1.jar" "$OUT/step2.jar" > "$OUT/logs/lambdas.log" 2>&1
echo "lambdas exit=$?"
tail -20 "$OUT/logs/lambdas.log"
ls -la "$OUT"
echo "DONE-PIPELINE1"
