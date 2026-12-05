# GestureBot Android project

A starter native Android app in Kotlin with an AccessibilityService that performs a sample swipe, launches YouTube, waits 10 seconds, then returns to Home.

## Build
1. Open this folder in Android Studio.
2. Allow Gradle sync and install the Android SDK platform/build tools requested by Android Studio.
3. Select **Build > Build APK(s)** (or run the `assembleDebug` Gradle task).
4. Install the debug APK on your Android device.

## First run
1. Open GestureBot.
2. Tap **Open Accessibility Settings**.
3. Find GestureBot and enable its Accessibility Service.
4. Return to GestureBot and tap **Start Gesture Automation**.

## Notes
- Accessibility permission is powerful. Enable it only for an app you trust.
- The swipe coordinates (500,1500 to 500,400) are example values; adjust for your screen resolution.
- YouTube must be installed. If it is not, the app skips launching it.
- This is a starter project, not a prebuilt or tested APK. Android Studio/Gradle must build it.
- No Python runtime is included: native Android gesture control is implemented in Kotlin because Acode's Python sandbox cannot access Android's system gesture APIs.
