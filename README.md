# Moneytor

Personal-use Android finance tracker (`id.vano.moneytor`), distributed as a sideloaded APK.

## Prerequisites
- JDK 17+ (project compiles to JVM 17 bytecode)
- Android SDK with `ANDROID_HOME` set (or `sdk.dir` configured in `local.properties`)
- `adb` (Android SDK Platform-Tools) for installing on a physical device

## Build & Test

```bash
# Build debug APK
./gradlew assembleDebug

# Run unit tests
./gradlew test
```

## Install & Launch on Device

```bash
# Install (or update) debug APK on a connected device
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Launch MainActivity
adb shell am start -n id.vano.moneytor/.ui.MainActivity
```
