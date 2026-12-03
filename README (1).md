# Blue Badge Keyboard (Android starter project)

This is an Android Studio project for a custom keyboard that displays a Facebook-style blue scalloped verification badge with a white tick.

## What it does
- The app shows a preview of the custom badge.
- It provides buttons to enable and select the keyboard.
- The keyboard displays the badge graphic and inserts the private-use character `U+E000` when tapped.

## Important limitation
`U+E000` is a Unicode Private Use Area code point, not a standard emoji. It is only meaningful when a matching font or application knows how to draw it. This starter project draws the badge inside its own keyboard, but it does not install a system-wide font or make the character render identically in WhatsApp, Facebook, Instagram, or on other people's devices. Android generally does not let an ordinary app replace system fonts without special privileges.

For reliable sharing across apps, use an image/sticker or a platform-supported image insertion workflow. This project is a starting point for the custom keyboard experience.

## Build
1. Open this folder in Android Studio.
2. Let Gradle sync.
3. Build > Build APK(s).
4. Install the APK on your Android phone.
5. Open the app, tap **Enable Blue Badge Keyboard**, enable it in Android settings.
6. Return to the app and tap **Select Blue Badge Keyboard**.
7. In a text field, switch to **Blue Badge Keyboard** and tap **Insert blue badge**.

## Package details
- Application ID: `com.example.bluebadge`
- Minimum Android: 6.0 (API 23)
- Compile SDK: 35
