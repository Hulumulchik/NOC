# NOC — Nothing Oversized Clock

Early Android preview app for an iOS 26-inspired oversized lock-screen clock.

## Current scope
- Live clock preview
- Digit stretch, clock scale and glass-opacity controls
- Offline rendering; no permissions or background service
- GitHub Actions workflow to build a debug APK

## Important limitation
This app is currently a standalone preview, not a native Android/Nothing lock-screen clock provider. Android's SystemUI clock plugin interface is not a public third-party SDK on production devices. Native lock-screen integration requires OEM support/signing or an official API from Nothing.

## Build
Run the **Build NOC APK** workflow from the Actions tab. The debug APK is published as the `NOC-debug-apk` artifact.
