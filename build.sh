#!/bin/bash
set -e
grep -q uses-sdk AndroidManifest.xml || { echo "ERROR: uses-sdk missing in manifest"; exit 1; }
cd ~/app
BT=~/sdk/bt/android-14
AJ=~/sdk/plat/android-35/android.jar
JAVAC=~/jdk/bin/javac
rm -rf build && mkdir -p build/gen build/classes build/dex
echo "[1/6] aapt2 compile"
$BT/aapt2 compile --dir res -o build/res.zip
echo "[2/6] aapt2 link"
$BT/aapt2 link -o build/base.apk -I "$AJ" --manifest AndroidManifest.xml -R build/res.zip -A assets --java build/gen
echo "[3/6] javac"
find src build/gen -name '*.java' > build/sources.txt
$JAVAC -nowarn -source 8 -target 8 -encoding UTF-8 -bootclasspath "$AJ" -d build/classes @build/sources.txt 2>&1 | grep -v 'bootstrap class path' || true
echo "[4/6] d8"
find build/classes -name '*.class' > build/classlist.txt
$BT/d8 --lib "$AJ" --min-api 21 --output build/dex @build/classlist.txt
echo "[5/6] package"
cd build && cp base.apk work.apk && zip -q -j work.apk dex/classes.dex && cd ..
echo "[6/6] align + sign"
$BT/zipalign -f 4 build/work.apk build/aligned.apk
$BT/apksigner sign --ks ~/keystore.jks --ks-pass pass:android --key-pass pass:android --ks-key-alias debugkey --out ~/app/AccessibleAzanTime-v0.0.apk build/aligned.apk
echo "SIGNED OK"
ls -la ~/app/AccessibleAzanTime-v0.0.apk
