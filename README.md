# Bharat Downloader

An Android Studio starter project for an online media-library app.

## Included
- Dark-themed home screen
- Search and category filters (Videos, Songs, Movies)
- Demo media catalogue
- Open/play media links using an installed Android media handler
- DownloadManager downloads into the device Downloads folder

## Important
The catalogue currently contains **demo sample media only**. Before publishing, replace the sample entries in `MainActivity.kt` with a catalogue/API containing media that you own or are licensed to distribute. Do not add unauthorized movie, music, or video sources.

## Build APK with GitHub Actions
The `Android Build Debug APK` workflow runs on pushes to `main` or `master`, and can also be started manually from the repository's **Actions** tab with **Run workflow**. After a successful run, download the `BharatDownloader-debug-apk` artifact from that run to get the debug APK.

## Build APK locally
1. Open this project in Android Studio.
2. Allow Gradle sync to finish.
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. Android Studio will show the generated APK location.

This is source code, not a prebuilt APK. A hosted online catalogue requires a server/API and authorized media URLs.
