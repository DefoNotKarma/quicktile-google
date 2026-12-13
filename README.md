# Google Quick Tile

A lightweight Android Quick Settings tile that provides quick access to Google Search directly from the notification shade.

## Features

- **Quick access:** Open Google Search with a single tap from Quick Settings.
- **Minimal design:** Uses a simple monochrome Google-inspired icon.
- **Lightweight:** Designed to do one thing without unnecessary functionality.
- **No app drawer clutter:** Does not require a conventional launcher icon.
- **Minimal permissions:** Requests only the permissions needed for its functionality.

## How It Works

The project uses Android's `TileService` API to add a custom tile to the Quick Settings panel.

When tapped, the tile launches the Google app's search interface, allowing you to start a search without manually opening the app.

## Installation

1. Download the latest APK from the repository's **Releases** or build artifacts.
2. Install the APK.
3. Open the Quick Settings panel.
4. Enter edit mode and locate **Google Quick Tile**.
5. Add the tile to your active Quick Settings.

## Building

The project uses Gradle and can be built through GitHub Actions.

To build locally:

```bash
gradle assembleDebug
```

The generated APK will be available under:

```text
app/build/outputs/apk/debug/
```

## Permissions

The application is designed to keep permissions to a minimum. It does not require access to contacts, location, storage, or other personal data.

## License

See the repository's license file for usage and redistribution terms.
