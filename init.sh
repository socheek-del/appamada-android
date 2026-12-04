#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
pwd
./gradlew --no-daemon lintDebug testDebugUnitTest assembleDebug
printf "%s\n" "Start with ./gradlew installDebug"
if [[ "${RUN_START_COMMAND:-0}" == 1 ]]; then
  ./gradlew installDebug
fi
