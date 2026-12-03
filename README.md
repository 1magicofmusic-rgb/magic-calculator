# Magic Calculator for Android

A calculator app that looks like the Pixel calculator and has the birthday trick built in. It runs fully offline. The app is named "Calculator" on the home screen.

Requires Android 10 or newer.

## Get the APK, option 1: Android Studio (on your computer)

1. Install Android Studio from developer.android.com/studio (free, Windows / Mac / Linux).
2. Unzip this folder, then in Android Studio choose **File > Open** and pick the `MagicCalculator` folder.
3. Wait for "Gradle sync" to finish. The first time, it downloads the build tools, which takes a few minutes.
4. Choose **Build > Build App Bundle(s) / APK(s) > Build APK(s)**.
   When it finishes, click **locate** in the pop-up. The file is `app/build/outputs/apk/debug/app-debug.apk`.

To put the app straight on your phone instead: turn on **Developer options > USB debugging** on the phone, plug it in, and press the green **Run** button in Android Studio.

## Get the APK, option 2: GitHub builds it for you (no Android Studio)

1. Create a new repository on github.com and upload everything in this folder, including the hidden `.github` folder.
   (If you use the GitHub website, drag the folder contents in. Make sure `.github/workflows/build-apk.yml` is there.)
2. Open the repository's **Actions** tab. The "Build APK" job starts on its own; if it doesn't, choose it and click **Run workflow**.
3. When it shows a green tick (about 3-5 minutes), open the run and download **MagicCalculator-apk** at the bottom. It's a zip with the APK inside.

## Install the APK on the phone

1. Copy the `.apk` file to the phone (Google Drive, email to yourself, or USB).
2. Tap it in the Files app. When Android asks, allow your Files app (or browser) to **install unknown apps**.
3. Tap **Install**. If Play Protect warns that the app is unrecognised, choose **Install anyway**. This happens with any app that isn't from the Play Store.

## Using the trick

- Trick settings: tap **⋮ > Debug**, or press and hold the display.
- Multiply the month, day and 4-digit year in any order, press **−** or **+**, let people tap random keys until the faint dots are gone, then press **=**.
- The phone vibrates briefly after the last needed tap (turn this off under Debug > Buzz when done).
- The screen is locked to portrait, so it won't spin around when you flip the phone.
- The Back button closes menus and sheets first, then exits.

## Changing the app

The whole calculator is one file: `app/src/main/assets/index.html`. Edit it and rebuild.
The Android side is `app/src/main/java/app/magiccalc/MainActivity.java`.
