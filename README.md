# Queezer

An Android music quiz: listen to a 30-second preview, then guess the title, the artist, or both.

Built in Kotlin with Jetpack Compose as a university project (Université de Pau, January 2025). The interface is in French. This project is archived and no longer maintained.

<p align="center">
  <img src="docs/home.png" alt="Home screen" width="200">
  <img src="docs/game.png" alt="Game in progress, with a blurred album cover" width="200">
  <img src="docs/settings.png" alt="Settings: playlist, number of tracks and game mode" width="200">
  <img src="docs/scores.png" alt="Score history" width="200">
</p>

## Features

- **Blind test** on any public Deezer playlist, with a 30-second countdown for each track
- **Three game modes**: titles, artists, or both
- **Quick game** with your saved settings, or a **custom game** with its own playlist and number of tracks
- **Score history** stored on the device, with your success rate, filters and sorting

The album cover stays blurred until you find the answer.

## Install

Download [`queezer.apk`](https://github.com/LucasVbr/Queezer/releases/latest/download/queezer.apk) and open it on a device running Android 10 or later. An internet connection is required.

To use your own playlist, enter its API address: `https://api.deezer.com/playlist/<playlist id>`.

## Build

You need JDK 17 or later and the Android SDK (API 34).

```bash
./gradlew assembleDebug
```

The APK is generated in `app/build/outputs/apk/debug/`. You can also open the project in Android Studio.

## Tech stack

| Purpose | Library |
|---|---|
| Interface | Jetpack Compose, Material 3 |
| Navigation | Navigation Compose |
| Deezer API | Retrofit, Gson |
| Score history | Room |
| Album covers | Coil |

## Authors

- **Lucàs Vabre** ([@LucasVbr](https://github.com/LucasVbr))
- **Kevin Mitressé** ([@kmitresse](https://github.com/kmitresse))

## License

[MIT](LICENSE). Music previews, titles and covers come from the [Deezer API](https://developers.deezer.com/) and belong to their respective owners. This project is not affiliated with Deezer.
