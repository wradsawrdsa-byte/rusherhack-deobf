#!/usr/bin/env bash
# Verification of the deobf-tools output tree.
set -u
ROOT=/c/Users/Saturn/Downloads/rusherdeobf
NEW=$ROOT/zkm-out/src
OLD=$ROOT/src/main/java
JAVAC="/c/Program Files/Eclipse Adoptium/jdk-21.0.13.10002-hotspot/bin/javac"
CP="$ROOT/libs/client-intermediary.jar;$ROOT/libs/rusher-aliases.jar"

echo "=== FILES ==="
echo "new: $(find "$NEW" -name '*.java' | wc -l)   old: $(find "$OLD" -name '*.java' | wc -l)"

echo
echo "=== MARKERS (<enc:) ==="
echo "new: $(grep -ro '<enc:[0-9a-fA-F]*>' "$NEW" 2>/dev/null | wc -l) in $(grep -rl '<enc:' "$NEW" 2>/dev/null | wc -l) files"
echo "old: $(grep -ro '<enc:[0-9a-fA-F]*>' "$OLD" 2>/dev/null | wc -l) in $(grep -rl '<enc:' "$OLD" 2>/dev/null | wc -l) files"

echo
echo "=== PREVIOUSLY VERIFIED PLAINTEXTS (from tmp/live_verified.tsv) ==="
while IFS=$'\t' read -r a b rest; do :; done < /dev/null
for s in "feature.module." "feature.hud_element." "feature.window." "rusherhack_render3d_" \
         "enchantment.level." "feature_module_toggle_" "help for a list of commands" \
         "Highlights blocks that are being broken" "Jumps when on the edge of blocks" \
         "Draws a circle at your feet indicating your hit range" "BreakESP" "Parkour" "RangeCircle" \
         "rusherhack/shaders"; do
  n=$(grep -rF -- "$s" "$NEW" 2>/dev/null | wc -l)
  printf "%-52s %s\n" "$s" "$n"
done

echo
echo "=== ZKM DECRYPTOR RESIDUE ==="
echo "cfr_ldc_N / zkmHandleN : $(grep -rE 'cfr_ldc_[0-9]+|zkmHandle[0-9]+' "$NEW" 2>/dev/null | wc -l)"
echo "x(String,Object,long,long) calls: $(grep -rE '\b[a-z]\(String, ?Object' "$NEW" 2>/dev/null | wc -l)"
echo "[decompilation] stubs        : $(grep -rF '[decompilation]' "$NEW" 2>/dev/null | wc -l)"

echo
echo "=== PARSE STAGE (javac) ==="
find "$NEW" -name '*.java' > "$ROOT/zkm-out/newsrc.txt"
"$JAVAC" -proc:none -nowarn -Xmaxerrs 40 \
   -XDshould-stop.ifError=PARSE -XDshould-stop.ifNoError=PARSE \
   -d "$ROOT/zkm-out/_parseout" -cp "$CP" @"$ROOT/zkm-out/newsrc.txt" \
   > "$ROOT/zkm-out/logs/parse.log" 2>&1
echo "javac parse exit=$?"
echo "syntax errors: $(grep -cE 'error:|Fehler:' "$ROOT/zkm-out/logs/parse.log" 2>/dev/null)"
head -30 "$ROOT/zkm-out/logs/parse.log"

echo
echo "=== FULL TYPECHECK (capped) ==="
"$JAVAC" -proc:none -nowarn -Xmaxerrs 200000 \
   -d "$ROOT/zkm-out/_classes" -cp "$CP" @"$ROOT/zkm-out/newsrc.txt" \
   > "$ROOT/zkm-out/logs/typecheck.log" 2>&1
echo "javac full exit=$?"
echo "total errors: $(grep -cE '(error:|Fehler:)' "$ROOT/zkm-out/logs/typecheck.log" 2>/dev/null)"
echo "DONE-VERIFY"
