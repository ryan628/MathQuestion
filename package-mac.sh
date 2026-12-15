#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

APP_NAME="MathQuestion"
APP_DISPLAY_NAME="口算题出题系统"
APP_VERSION="1.0.0"
JAR_NAME="math-question-${APP_VERSION}.jar"
MAIN_CLASS="com.mathquestion.Launcher"

if [ ! -f "target/${JAR_NAME}" ]; then
  echo "[1/3] Building fat JAR with Maven..."
  mvn clean package -DskipTests
fi

if [ ! -f "app.icns" ]; then
  echo "[2/3] Generating app.icns from src/main/resources/icons/app.png..."
  ICONSET="/tmp/${APP_NAME}.iconset"
  rm -rf "${ICONSET}"
  mkdir -p "${ICONSET}"
  for size in 16 32 128 256 512; do
    sips -z "${size}" "${size}" src/main/resources/icons/app.png --out "${ICONSET}/icon_${size}x${size}.png" >/dev/null
    double=$((size * 2))
    sips -z "${double}" "${double}" src/main/resources/icons/app.png --out "${ICONSET}/icon_${size}x${size}@2x.png" >/dev/null
  done
  iconutil -c icns "${ICONSET}" -o app.icns
  rm -rf "${ICONSET}"
fi

STAGE_DIR="target/jpackage-input"
rm -rf "${STAGE_DIR}" dist
mkdir -p "${STAGE_DIR}" dist
cp "target/${JAR_NAME}" "${STAGE_DIR}/"

echo "[3/3] Packaging macOS .app and .dmg with jpackage..."
jpackage \
  --type app-image \
  --input "${STAGE_DIR}" \
  --dest dist \
  --name "${APP_NAME}" \
  --app-version "${APP_VERSION}" \
  --vendor "MathQuestion" \
  --main-jar "${JAR_NAME}" \
  --main-class "${MAIN_CLASS}" \
  --icon app.icns \
  --mac-package-name "${APP_DISPLAY_NAME}" \
  --mac-package-identifier "com.mathquestion.app" \
  --java-options "-Dfile.encoding=UTF-8"

jpackage \
  --type dmg \
  --app-image "dist/${APP_NAME}.app" \
  --dest dist \
  --name "${APP_NAME}" \
  --app-version "${APP_VERSION}" \
  --vendor "MathQuestion" \
  --icon app.icns

echo "Done! Outputs:"
ls -lh dist/
