# BBB

An Android demo app for browsing, playing and downloading authorized video, music and movie files.

## Included
- Dark-themed media library
- Search and category filters (Videos, Songs, Movies)
- Demo media catalogue
- Open/play media links using an installed Android media handler
- DownloadManager downloads into the device Downloads folder

## Important
The catalogue contains demo sample media only. Replace the sample entries in `MainActivity.kt` with direct media URLs that you own or are licensed to distribute. This app is not intended to bypass streaming-service protections or download unauthorized content.

## Build APK with GitHub Actions
The `Android Build Debug APK` workflow runs on pushes to `main` or `master`, and can also be started manually from the repository's **Actions** tab with **Run workflow**. After a successful run, download the `BharatDownloader-debug-apk` artifact from that run to get the debug APK.

## Build APK locally
1. Open this project in Android Studio.
2. Allow Gradle sync to finish.
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. Android Studio will show the generated APK location.

This is source code, not a prebuilt APK. A hosted online catalogue requires a server/API and authorized media URLs.
