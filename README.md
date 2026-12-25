<div align="center">

<img src="public/drzemka-icon.svg" width="96" alt="">

# Drzemka

**An Android app for short naps, with calm sounds to fall asleep to and a loud alarm for heavy sleepers.**

🇬🇧 English · [🇵🇱 Polski](README.pl.md)

[![CI](https://github.com/pi0trdotsys/Power-Nap-Studio/actions/workflows/android.yml/badge.svg)](https://github.com/pi0trdotsys/Power-Nap-Studio/actions/workflows/android.yml)
[![Release](https://img.shields.io/github/v/release/pi0trdotsys/Power-Nap-Studio?include_prereleases)](https://github.com/pi0trdotsys/Power-Nap-Studio/releases)
![Android 8+](https://img.shields.io/badge/Android-8%2B-3DDC84?logo=android&logoColor=white)
[![License](https://img.shields.io/github/license/pi0trdotsys/Power-Nap-Studio)](LICENSE)

[**Download**](https://github.com/pi0trdotsys/Power-Nap-Studio/releases) · [Changelog](CHANGELOG.md) · [Privacy](docs/PRIVACY.md) · [Report a problem](https://github.com/pi0trdotsys/Power-Nap-Studio/issues)

</div>

A little rest instead of another long scroll. You choose a sound and a length, close your eyes, and the app wakes you up after 10 to 30 minutes. If you want, it also suggests a break when you have been scrolling for a long time in the apps you select.

"Drzemka" is Polish for "a nap". The whole app is in English and Polish.

## Screenshots

| Before the nap | During the nap | Wake-up |
|---|---|---|
| <img src="docs/screenshots/en/home.png" width="230" alt="Rest screen: a 15-minute nap, buttons for 10, 15, 20 and 30 minutes, the chosen sound and the Start my nap button"> | <img src="docs/screenshots/en/napping.png" width="230" alt="A nap in progress: the time left, the wake-up time and the Pause and End session buttons"> | <img src="docs/screenshots/en/waking.png" width="230" alt="Wake-up screen with the buttons I'm awake and 2 more minutes"> |

| Sounds | Settings |
|---|---|
| <img src="docs/screenshots/en/sounds.png" width="230" alt="Sounds screen: tiles such as Rain, Sea, Forest, Meadow, Airplane and Train, and a volume slider"> | <img src="docs/screenshots/en/settings.png" width="230" alt="Settings screen: the language, the wake-up mode, the wake-up volume and the alarm test"> |

*Real screens of the app on an Android 15 emulator.*

## Features

- **Naps of 10, 15, 20 or 30 minutes:** you can pause, resume or end them in the app and from the notification.
- **12 sounds that work offline:** rain, sea, forest, meadow, airplane, train, thunderstorm, ocean storm, fireplace, wind, white noise and brown noise. The phone generates them itself; they are not recordings.
- **Soft transitions:** the sound fades in, changes smoothly when you pick another one, and gets quieter before the wake-up.
- **Two ways to wake up:** a **Gentle** chime, or **Heavy sleeper** with strong repeating tones and vibration. The wake-up has its own volume and a five-second test.
- **An alarm you have to answer:** it rings until you confirm that you are awake, for up to 10 minutes. You can add two more minutes once.
- **Calls don't cancel the alarm:** a phone call or another player only mutes the sound of the nap. The alarm rings even during a call.
- **Break reminders:** optional, after 10, 20 or 30 minutes of scrolling in the apps you select, with quiet hours at night.
- **English and Polish:** the app follows the language of the phone, or you choose it in Settings.
- **Updates from inside the app:** you see every change first, then the app downloads, checks and installs the new version.
- **No account, ads or analytics:** sounds and settings stay on the phone.

## Getting started

### Install

1. On a phone with Android 8 or newer, open [Releases](https://github.com/pi0trdotsys/Power-Nap-Studio/releases) and download the APK of the newest version. The [changelog](CHANGELOG.md) says what each version contains.
2. Open the file. Android asks whether your browser may install apps; allow it and confirm.
3. In **Settings**, turn on notifications and, if the app asks for it, precise alarms. A nap won't start without them.
4. Choose how you want to wake up, check the phone's alarm volume and press **Test alarm**.

### Update

The app looks for a new version when you open it, at most every 6 hours, but never offers or starts an update during a nap. About once a day it also checks in the background, even if you never open it, and sends one notification per version, with the list of changes and an **Update** button. A switch in the **Updates** section turns the notifications off. Before the update it lists every change since your version, including the versions you skipped. Then it downloads the APK, checks its SHA-256, package name, version and signature, and hands it to Android. The first time, Android asks whether Drzemka may install apps. Your settings stay, and after the update the app shows once what is new.

You can also check yourself in **Settings → Updates**, where the history of changes is kept.

Version 0.1 can't update itself, so install the newer APK by hand once. If Android won't install it over the old version, the two have different signatures. Uninstall the old version first; this deletes its settings.

### Build from source

You need JDK 17 or 21 and the Android SDK (Platform 36, Build Tools 35.0.0). The Gradle Wrapper is included.

```sh
git clone https://github.com/pi0trdotsys/Power-Nap-Studio.git
cd Power-Nap-Studio/android
bash gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows use `.\gradlew.bat` instead of `bash gradlew`. If Gradle can't find the SDK, set `ANDROID_HOME` or create `android/local.properties` with the line `sdk.dir=...`; Git ignores this file.

This is a development version signed with a debug key, which differs from the key of the released app, so uninstall the released app first. This deletes its settings.

## How a nap works

1. On the **Rest** tab choose a sound and a length, then press **Start my nap**. The sound fades in over 8 seconds and keeps playing with the screen off. You can pick another one during the nap.
2. In the last minute the sound gets quieter, down to 30% of its volume.
3. The alarm is set as an Android alarm clock, so it rings even if the system has closed the app in the meantime.
4. **Heavy sleeper**, the mode set at the start, reaches full volume in 2 seconds and also vibrates. **Gentle** grows louder for 10 seconds.
5. **I'm awake**, in the app or in the notification, stops the alarm. Opening the app or the notification doesn't. Without an answer it stops after 10 minutes.
6. **2 more minutes** works once per nap.

The wake-up volume (10 to 100%) is a part of the phone's alarm volume. The app shows that volume but never changes it.

**Test the alarm on your own phone before you rely on it.** Section [Project status](#project-status) says what can silence it.

## Break reminders

Reminders are off until you turn them on:

1. In **Settings → A pause from scrolling** turn on **Suggest a break**, read what the app will receive, and agree.
2. In Android's accessibility settings, which open next, turn on **A pause from scrolling**, the service of this app. Android 13 and newer may block this for apps installed from a file. Then open the page of Drzemka in the phone's settings, tap the three dots and choose **Allow restricted settings**.
3. Back in the app, choose the apps and the time: 10, 20 or 30 minutes.

How it counts:

- A minute counts if you scrolled in a selected app during it. The reminder comes when enough such minutes gather within an hour, at least three of them in the last five minutes.
- More than 5 minutes without scrolling, or opening an app that isn't selected, starts the count again.
- There is at most one reminder an hour. There is none for an hour after a nap, and none from 22:00 to 8:00 while quiet hours are on (the default).
- **Plan a 15-min nap** only opens the app with 15 minutes set; you start the nap yourself. **In an hour** mutes reminders for an hour, **Not today** until midnight.

Some apps don't tell Android about scrolling, so they can't be counted. A reminder is a cue for a break. The app doesn't diagnose tiredness or sleep problems. Naps work without any of this.

## Privacy

- There is no account, no ads and no analytics. Settings are stored on the phone, and the app is excluded from Android's backup and transfer to a new phone. Uninstalling it deletes them.
- The app connects only to GitHub: it asks for the list of this project's releases and downloads an update when you tap the button. It sends nothing about you or your naps; GitHub sees your IP address, like any website.
- For reminders the app receives from Android the kind of event (scrolling, switching apps), the identifier of the app and the time. It ignores apps you didn't select, and the count of minutes is kept only in memory. It doesn't read the text on the screen, what you type or screenshots.

The full description is in [docs/PRIVACY.md](docs/PRIVACY.md).

## Tech stack

- **Android app:** Kotlin, Jetpack Compose (Material 3); the sound is calculated in code and played with `AudioTrack`
- **Android versions:** from 8.0 (`minSdk 26`), built for Android 16 (`targetSdk 36`)
- **Web mockup:** TypeScript, React, TanStack Start and Router, Tailwind CSS, Vite, made in [Lovable](https://lovable.dev)
- **GitHub Actions:** tests, builds, security checks and releases

## Development

| Path | What is inside |
|---|---|
| `android/` | the app, its tests and the Gradle Wrapper |
| `src/` | the first web mockup: screens to click through, without a timer and sound |
| `public/drzemka-icon.svg` | the icon as a vector drawing |
| `docs/screenshots/` | screenshots in English and Polish |
| [Architecture](docs/ANDROID-ARCHITECTURE.md) | how the Android app is built and why |
| [Verification report](docs/VERIFICATION.md) | what was tested on an emulator in version 0.1, what wasn't, and how to repeat the tests and screenshots |
| [Description of the mockup](docs/CODEX.md), [original plan](docs/PLAN-ROZWOJU.md) | older documents, in Polish |
| [`CHANGELOG.md`](CHANGELOG.md) | changes in every version; the app shows the same text before and after an update |

The first command checks that both languages have the same texts, the last one runs the tests and Android Lint:

```sh
python3 tools/check-locales.py
cd android
bash gradlew :app:testDebugUnitTest :app:lintDebug
```

GitHub Actions does the same for every change in the app and keeps the debug APK with the run.

To release a version, raise `versionName` and `versionCode` in `android/app/build.gradle.kts`, describe the changes in `CHANGELOG.md` (in Polish, then in English under `### English`), merge, and run the **Release** workflow in GitHub Actions.

The mockup came first and is not a part of the app. It needs [Bun](https://bun.sh) and opens at `http://localhost:8080`:

```sh
bun install
bun run dev
```

It can also be edited in [Lovable](https://lovable.dev/projects/365b5513-dcf0-4fd0-ad70-15320c7f7b3d). Changes made there are committed to this repository, and every push to `main` goes back to Lovable, so don't rewrite the history of that branch and don't edit database migrations managed by Lovable by hand.

## Project status

Active. Known limitations:

- The alarm doesn't ring if the phone is off, has been restarted during the nap, or the app has been force-stopped. After a restart the app tells you that the nap was interrupted.
- If the phone can't play the sound, the nap ends together with its alarm and the app shows an error.
- The phone's alarm volume, Do Not Disturb, headphones, Bluetooth and battery limits set by the phone maker can make the alarm quieter or silent.
- Naps were tested on an Android 15 emulator, and the behavior during calls only in automated tests. The real loudness, vibration, headphones and Bluetooth on a phone were not checked.
- In version 0.1 a phone call or another player cancels the alarm. Newer versions don't have this problem.
- The app is not in Google Play. That would need a signed release, declarations about accessibility and background work, contact details in the privacy policy and a review by the store.

## License

MIT, see [LICENSE](LICENSE).
