# NOC — Nothing Oversized Clock

Android visual prototype for the NOC oversized lock-screen clock concept.

## Build

The GitHub Actions workflow builds a debug APK on pushes to `main` or when manually started from the Actions tab.

APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## Important limitation

This is a standalone visual preview app. It does **not** register as a selectable native Nothing OS lock-screen clock. A third-party native clock provider requires OEM/SystemUI privileges that ordinary sideloaded apps do not have.
