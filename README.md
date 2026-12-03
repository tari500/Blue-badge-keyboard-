# Blue Badge Keyboard

An Android Input Method Editor (IME) starter app with a blue verification-style badge key.

## Build
Open this repository in Android Studio and build the `:app` module. It uses Android Gradle Plugin 8.7.3 and Kotlin 2.0.21.

## Enable
1. Install the generated APK.
2. Open **Blue Badge Keyboard**.
3. Tap **Enable keyboard** and enable it in Android Settings.
4. Tap **Select keyboard** and choose Blue Badge Keyboard.
5. Tap the blue badge key to insert U+E000.

## Compatibility note
The keyboard currently inserts U+E000, a Private Use Area character. The badge artwork is drawn inside this keyboard, but other apps and devices will not automatically render U+E000 as the badge. They need a matching font or image/sticker implementation. This starter does not install a system-wide font or create a universally portable emoji.

This is an initial compact keyboard with badge, space, backspace and newline keys.

GitHub Actions builds a debug APK on pushes to `main` and stores it as a workflow artifact.
