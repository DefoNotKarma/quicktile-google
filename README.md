# Google Quick Tile

A tiny Android Quick Settings tile that opens https://www.google.com in the device's default browser.

## Build without Android Studio (using GitHub Actions)

This project includes `.github/workflows/build.yml`, which builds the APK on GitHub's cloud runner.

1. On your phone, sign in to GitHub in a browser and create a **public** repository named `GoogleQuickTile` (a private repository also works if your account allows Actions).
2. Unzip this project on your phone.
3. Open the new repository on GitHub, choose **Add file → Upload files**, and upload the *contents* of the `GoogleQuickTile` folder, keeping the `.github/workflows/build.yml` path intact. Make sure hidden files are shown by your file picker; if it hides `.github`, create the workflow file using GitHub's **Add file → Create new file** and name it `.github/workflows/build.yml`.
4. Commit the upload to the `main` branch. GitHub Actions should start automatically.
5. Open the repository's **Actions** tab, select **Build Google Quick Tile APK**, open the latest successful run, and download the `GoogleQuickTile-debug-apk` artifact.
6. Extract the downloaded artifact ZIP and tap `app-debug.apk` to install it. Android may ask you to allow installs from your browser or file manager.

No Android Studio is needed. GitHub account and internet access are required for this cloud build.

## Add the tile on Xiaomi / HyperOS

1. Install the APK.
2. Swipe down to open Control Center / Quick Settings.
3. Tap **Edit** (usually the pencil icon).
4. Find **Google** under available tiles and drag it into the active area.
5. Tap the tile to open Google in your default browser.

The project has no launcher Activity, so it should not add an app-drawer icon. It requests no runtime permissions.
