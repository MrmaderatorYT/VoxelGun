#!/bin/bash
set -euo pipefail
cd "$(dirname "$0")/.."
export VOXELSTRIKE_KEYSTORE="/Users/dmytoparkhomenko/Documents/Android Keys/voxelStrike.jks"
export VOXELSTRIKE_KEY_ALIAS="upload"
echo "Signing Voxel Strike release"
read -r -s -p "Keystore password: " VOXELSTRIKE_STORE_PASSWORD
echo
export VOXELSTRIKE_STORE_PASSWORD
read -r -s -p "Key password (Enter = same as keystore): " VOXELSTRIKE_KEY_PASSWORD
echo
export VOXELSTRIKE_KEY_PASSWORD="${VOXELSTRIKE_KEY_PASSWORD:-$VOXELSTRIKE_STORE_PASSWORD}"
trap 'unset VOXELSTRIKE_STORE_PASSWORD VOXELSTRIKE_KEY_PASSWORD' EXIT
./gradlew :app:assembleRelease :app:bundleRelease --offline --no-configuration-cache --no-daemon
echo "Signed release APK and AAB are ready in app/build/outputs."
