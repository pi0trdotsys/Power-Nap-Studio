<p align="center"><img src="public/drzemka-icon.svg" width="96" alt="Drzemka: sun on the horizon" /></p>

# Drzemka (Power-Nap-Studio)

**Android power-nap app (PL/EN): 12 offline sounds, loud alarm, breaks · Aplikacja do drzemek na Androida (PL/EN): 12 dźwięków offline, mocny alarm, przerwy**

🇬🇧 English · [🇵🇱 Polski](README.pl.md)

[![License](https://img.shields.io/github/license/pi0trdotsys/Power-Nap-Studio)](LICENSE) [![Android CI](https://github.com/pi0trdotsys/Power-Nap-Studio/actions/workflows/android.yml/badge.svg)](https://github.com/pi0trdotsys/Power-Nap-Studio/actions/workflows/android.yml)

A little rest instead of another long scroll. Drzemka combines calming soundscapes, a nap timer and a strong wake-up option for heavy sleepers. Optional reminders suggest a break after sustained scrolling in selected Android apps.

**Status:** functional Android development build in `android/`. The React/TanStack project in `src/` remains the original Lovable mockup, not the mobile runtime. It does not monitor other apps.

Docs: [Architecture](docs/ANDROID-ARCHITECTURE.md) · [Privacy](docs/PRIVACY.md) · [Verification](docs/VERIFICATION.md)

## Screenshots

Actual app on a Pixel 6 Android 15 emulator, captured by UI tests (English version).

| Rest | Sound library | Settings |
| --- | --- | --- |
| <img src="docs/screenshots/en/home.png" width="230" alt="English home screen with nap duration selection" /> | <img src="docs/screenshots/en/sounds.png" width="230" alt="English synthesized soundscape library" /> | <img src="docs/screenshots/en/settings.png" width="230" alt="Language and heavy sleeper settings" /> |

| Active nap | Wake-up | Break suggestion |
| --- | --- | --- |
| <img src="docs/screenshots/en/napping.png" width="230" alt="Active nap countdown" /> | <img src="docs/screenshots/en/waking.png" width="230" alt="Wake-up confirmation screen" /> | <img src="docs/screenshots/en/notification.png" width="230" alt="English notification suggesting a power nap" /> |

## Features

- 10, 15, 20 and 30-minute naps, pause, resume and stop.
- 12 original offline synthesized soundscapes: airplane, train, meadow, forest, rain, thunderstorm, sea, ocean storm, fireplace, wind, white noise and brown noise. These are procedural sounds, not field recordings.
- Ambient fade-in, scene crossfades and reduced background volume before waking.
- **Gentle** chime or **Heavy sleeper** mode with strong repeating tones and vibration. Independent wake-up volume and a five-second preview.
- Explicit dismissal, a ten-minute alarm limit and one two-minute snooze. Opening the notification does not dismiss the alarm.
- A phone call or another player only mutes the soundscape. The alarm stays set and rings even during a call.
- Native background audio, precise alarm scheduling and notification controls.
- Opt-in scrolling reminders for selected apps: 10/20/30 active-minute thresholds, hourly cooldown, deferral and optional 22:00–08:00 quiet hours.
- Complete Polish and English interface, sound descriptions, disclosures and notifications. System language or manual selection.
- In-app updates: the app lists every change since the installed version, then downloads, verifies and installs the new one. It never interrupts a nap. All changes are in [`CHANGELOG.md`](CHANGELOG.md).
- Local preferences. No account, ads or analytics. The internet permission is used only for updates from this repository's releases.

## Tech stack

- Native Android app in Kotlin with Jetpack Compose (`android/`), Gradle Wrapper included
- Android 8.0+, JDK 17 or 21, Android SDK Platform 36, Build Tools 35.0.0
- Original mockup: React, TanStack Start / Router, Tailwind CSS, Vite, TypeScript (`src/`)
- CI: GitHub Actions workflow `android.yml`

## Getting started

Requires Android 8.0+, JDK 17 or 21, Android SDK Platform 36 and Build Tools 35.0.0. Local verification uses JDK 21. The Gradle Wrapper is included.

```sh
cd android
bash gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows use `.\gradlew.bat`. Set `ANDROID_HOME` or create an untracked `android/local.properties` containing `sdk.dir=...`.

Output: `android/app/build/outputs/apk/debug/app-debug.apk`. This is a development APK signed with a debug key, not a store release. A prebuilt APK is available from [Releases](https://github.com/pi0trdotsys/Power-Nap-Studio/releases/latest).

Allow notifications and precise alarms in settings, select a wake-up profile and test your phone's alarm volume. Choose a soundscape and duration, then start. For scrolling suggestions, select apps, opt in after reading the disclosure and enable Drzemka in Android Accessibility settings.

## Project status

Active

## License

MIT - see [LICENSE](LICENSE)

---

## Observation and limitations

The Accessibility service uses event types, app identifiers and timestamps only. It does not read screen text, typed input or screenshots. Some apps do not emit scrolling events. Without this permission, naps still work but scrolling observation does not. The app does not diagnose fatigue.

"In an hour" mutes suggestions for an hour; "Not today" mutes them until midnight. Opening a suggestion prepares a 15-minute nap without automatically starting it.

System alarm volume, Do Not Disturb, headphones, Bluetooth and manufacturer battery restrictions can affect playback. Powering off, rebooting or force-stopping prevents reliable wake-up. Test on your own phone before relying on it. Emulator checks do not replace listening and physical-device verification.

Google Play publication has not been performed. It requires release signing, Accessibility and foreground-service declarations, publisher contact details in the privacy policy and store review.

## Verification

```sh
python3 tools/check-locales.py
cd android
bash gradlew :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

See the [verification report](docs/VERIFICATION.md) for device tests and screenshot reproduction. GitHub Actions builds a debug APK, runs unit tests and Lint, and uploads the APK as a workflow artifact when the workflow runs.

## Repository layout

```text
android/                 Native Android app, tests and Gradle Wrapper
src/                     Original React/TanStack Lovable mockup
public/drzemka-icon.svg   Original vector brand icon
docs/screenshots/pl/     Actual Polish app screenshots
docs/screenshots/en/     Actual English app screenshots
docs/                    Architecture, privacy and verification
tools/check-locales.py   PL/EN resource parity check
```

The web mockup remains connected to [Lovable](https://lovable.dev/projects/365b5513-dcf0-4fd0-ad70-15320c7f7b3d). Its original handoff is in [docs/CODEX.md](docs/CODEX.md). Native decisions are in [docs/ANDROID-ARCHITECTURE.md](docs/ANDROID-ARCHITECTURE.md). Do not rewrite published Git history or manually edit Lovable-managed database migrations.
