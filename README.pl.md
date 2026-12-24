<p align="center"><img src="public/drzemka-icon.svg" width="96" alt="Drzemka: słońce nad horyzontem" /></p>

# Drzemka (Power-Nap-Studio)

**Android power-nap app (PL/EN): 12 offline sounds, loud alarm, breaks · Aplikacja do drzemek na Androida (PL/EN): 12 dźwięków offline, mocny alarm, przerwy**

[🇬🇧 English](README.md) · 🇵🇱 Polski

[![License](https://img.shields.io/github/license/pi0trdotsys/Power-Nap-Studio)](LICENSE) [![Android CI](https://github.com/pi0trdotsys/Power-Nap-Studio/actions/workflows/android.yml/badge.svg)](https://github.com/pi0trdotsys/Power-Nap-Studio/actions/workflows/android.yml)

Krótki odpoczynek zamiast kolejnych minut scrollowania. Drzemka łączy spokojne pejzaże dźwiękowe, minutnik i zdecydowaną pobudkę dla śpiochów. Opcjonalnie proponuje przerwę po długim przewijaniu w wybranych aplikacjach telefonu.

**Status:** działająca wersja rozwojowa Androida w `android/`. Projekt React/TanStack w `src/` pozostaje pierwotną makietą Lovable. Nie jest mobilną warstwą wykonawczą i nie obserwuje innych aplikacji.

Dokumentacja: [Architektura](docs/ANDROID-ARCHITECTURE.md) · [Prywatność](docs/PRIVACY.md) · [Weryfikacja](docs/VERIFICATION.md)

## Zrzuty ekranu

Rzeczywista aplikacja na emulatorze Pixel 6 z Androidem 15, uchwycona podczas testów interfejsu (wersja polska).

| Odpoczynek | Dźwięki | Ustawienia |
| --- | --- | --- |
| <img src="docs/screenshots/pl/home.png" width="230" alt="Polski ekran startowy z wyborem długości drzemki" /> | <img src="docs/screenshots/pl/sounds.png" width="230" alt="Polska biblioteka syntetycznych dźwięków" /> | <img src="docs/screenshots/pl/settings.png" width="230" alt="Ustawienia języka i trybu dla śpiochów" /> |

| Trwająca drzemka | Pobudka | Propozycja przerwy |
| --- | --- | --- |
| <img src="docs/screenshots/pl/napping.png" width="230" alt="Aktywna drzemka z odliczaniem" /> | <img src="docs/screenshots/pl/waking.png" width="230" alt="Ekran potwierdzenia pobudki" /> | <img src="docs/screenshots/pl/notification.png" width="230" alt="Polskie powiadomienie proponujące drzemkę" /> |

## Funkcje

- Drzemki 10, 15, 20 i 30 minut, pauza, wznowienie i zakończenie.
- 12 autorskich, syntetycznych scen offline: samolot, pociąg, łąka, las, deszcz, burza, morze, sztorm, kominek, wiatr, szum biały i brązowy. To dźwięki proceduralne, nie nagrania terenowe.
- Łagodne narastanie tła, płynna zmiana sceny i wyciszenie przed pobudką.
- Profile **Łagodny** i **Dla śpiochów**: mocny powtarzany alarm z wibracją, osobna głośność pobudki i test trwający 5 sekund.
- Alarm do potwierdzenia lub przez maksymalnie 10 minut. Jedna dodatkowa drzemka na 2 minuty. Otwarcie powiadomienia nie zatrzymuje alarmu.
- Połączenie albo inny odtwarzacz tylko wycisza dźwięk tła. Budzik zostaje ustawiony i dzwoni także w trakcie rozmowy.
- Natywne audio w tle, dokładny alarm i sterowanie z powiadomienia.
- Opcjonalne sugestie odpoczynku po 10/20/30 aktywnych minutach przewijania w wybranych aplikacjach. Godzinny limit, odroczenie i opcjonalne godziny ciszy 22:00–08:00.
- Pełne PL/EN: interfejs, opisy dźwięków, zgody, komunikaty i powiadomienia. Język systemowy lub wybór ręczny.
- Aktualizacje w aplikacji: wypisuje wszystkie zmiany od zainstalowanej wersji, potem pobiera nową, sprawdza ją i instaluje. Nigdy nie przerywa drzemki. Wszystkie zmiany są w [`CHANGELOG.md`](CHANGELOG.md).
- Lokalny zapis ustawień. Bez konta, reklam i analityki. Dostęp do internetu służy tylko do aktualizacji z wydań tego repozytorium.

## Stos technologiczny

- Natywna aplikacja Android w Kotlinie z Jetpack Compose (`android/`), dołączony Gradle Wrapper
- Android 8.0+, JDK 17 lub 21, Android SDK Platform 36, Build Tools 35.0.0
- Pierwotna makieta: React, TanStack Start / Router, Tailwind CSS, Vite, TypeScript (`src/`)
- CI: workflow GitHub Actions `android.yml`

## Uruchomienie

Wymagania: Android 8.0+, JDK 17 lub 21, Android SDK Platform 36 i Build Tools 35.0.0. Lokalna weryfikacja używa JDK 21. Gradle Wrapper jest dołączony.

```powershell
cd android
.\gradlew.bat :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Na macOS/Linux użyj `bash gradlew :app:assembleDebug`. Ustaw `ANDROID_HOME` na katalog SDK albo dodaj lokalny `android/local.properties` z `sdk.dir=...`. Ten plik jest wyłączony z Git.

APK: `android/app/build/outputs/apk/debug/app-debug.apk`. To pakiet deweloperski podpisany kluczem debug, nie wydanie sklepowe. Gotowy plik APK jest w [Releases](https://github.com/pi0trdotsys/Power-Nap-Studio/releases/latest).

1. W ustawieniach aplikacji zezwól na powiadomienia i dokładne alarmy.
2. Wybierz profil pobudki, sprawdź systemową głośność alarmów i uruchom test.
3. Wybierz tło, czas i rozpocznij drzemkę.
4. Opcjonalnie wybierz obserwowane aplikacje, włącz sugestie odpoczynku, przeczytaj objaśnienie i włącz usługę Drzemka w ustawieniach dostępności Androida.

## Status projektu

Aktywny

## Licencja

MIT - zob. [LICENSE](LICENSE)

---

## Obserwacja i ograniczenia

Accessibility wykorzystuje typ zdarzenia, identyfikator aplikacji i czas. Nie czyta tekstu ekranu, wpisywanych treści ani zrzutów. Nie wszystkie aplikacje udostępniają zdarzenia przewijania. Bez tej zgody nadal działają drzemki, ale nie działa obserwacja. Aplikacja nie diagnozuje zmęczenia.

„Za godzinę” wycisza sugestie przez godzinę, a „Nie dzisiaj” do północy. Kliknięcie propozycji przygotowuje 15-minutową drzemkę, bez automatycznego rozpoczęcia.

Głośność systemowa, Nie przeszkadzać, słuchawki, Bluetooth i ograniczenia baterii producenta wpływają na alarm. Wyłączenie telefonu, restart lub wymuszone zatrzymanie aplikacji uniemożliwiają niezawodną pobudkę. Sprawdź działanie na swoim telefonie. Testy emulatora nie zastępują odsłuchu i weryfikacji fizycznego urządzenia.

Publikacja w Google Play nie została wykonana. Wymaga podpisania wydania, deklaracji Accessibility i foreground service, danych kontaktowych w polityce prywatności oraz oceny sklepu.

## Weryfikacja

```powershell
python tools/check-locales.py
cd android
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

Testy urządzenia i odtworzenie zrzutów opisuje [raport weryfikacji](docs/VERIFICATION.md). Workflow GitHub Actions buduje debug APK, uruchamia testy i Lint oraz udostępnia APK jako artefakt po uruchomieniu workflow.

## Struktura repozytorium

```text
android/                 Natywna aplikacja Android, testy i Gradle Wrapper
src/                     Pierwotna makieta React/TanStack z Lovable
public/drzemka-icon.svg   Oryginalna wektorowa ikona marki
docs/screenshots/pl/     Rzeczywiste polskie zrzuty ekranu aplikacji
docs/screenshots/en/     Rzeczywiste angielskie zrzuty ekranu aplikacji
docs/                    Architektura, prywatność i weryfikacja
tools/check-locales.py   Kontrola zgodności zasobów PL/EN
```

Makieta web pozostaje połączona z [Lovable](https://lovable.dev/projects/365b5513-dcf0-4fd0-ad70-15320c7f7b3d). Jej pierwotne przekazanie opisuje [docs/CODEX.md](docs/CODEX.md). Decyzje natywne są w [docs/ANDROID-ARCHITECTURE.md](docs/ANDROID-ARCHITECTURE.md). Nie przepisuj opublikowanej historii Git ani ręcznie nie edytuj migracji bazy zarządzanych przez Lovable.
