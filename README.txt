GATEQUEST — Android APK build

This project is a private, offline-first Android app. It does not request internet access, accounts, analytics, or personal-data permissions.

Important: this ZIP is source code, not an APK yet. The included GitHub Actions workflow builds the APK in the cloud, so you do not need Android Studio or a laptop.

Build using a phone:
1. Sign in to GitHub in your phone browser and create a new PUBLIC repository named gatequest. (The repository contains no personal data; choose private if your GitHub plan supports Actions for private repos.)
2. Upload the contents of this ZIP to the repository, keeping the .github/workflows/build-apk.yml path.
3. Open the repository's Actions tab. If prompted, enable Actions.
4. Select "Build GateQuest APK", tap "Run workflow", then open the completed run.
5. Under Artifacts, download "GateQuest-debug-apk". Extract the downloaded ZIP to get app-debug.apk.
6. Open app-debug.apk on your phone and follow Android's install prompt.

The app only gates its own Home screen. It does not block other apps on the phone.
