<div align="center">

<img src="public/drzemka-icon.svg" width="96" alt="">

# Drzemka

**Aplikacja na Androida do krótkich drzemek, ze spokojnymi dźwiękami do zasypiania i mocnym alarmem dla śpiochów.**

[🇬🇧 English](README.md) · 🇵🇱 Polski

[![CI](https://github.com/pi0trdotsys/Power-Nap-Studio/actions/workflows/android.yml/badge.svg)](https://github.com/pi0trdotsys/Power-Nap-Studio/actions/workflows/android.yml)
[![Wydanie](https://img.shields.io/github/v/release/pi0trdotsys/Power-Nap-Studio?include_prereleases)](https://github.com/pi0trdotsys/Power-Nap-Studio/releases)
![Android 8+](https://img.shields.io/badge/Android-8%2B-3DDC84?logo=android&logoColor=white)
[![Licencja](https://img.shields.io/github/license/pi0trdotsys/Power-Nap-Studio)](LICENSE)

[**Pobierz**](https://github.com/pi0trdotsys/Power-Nap-Studio/releases) · [Lista zmian](CHANGELOG.md) · [Prywatność](docs/PRIVACY.md) · [Zgłoś problem](https://github.com/pi0trdotsys/Power-Nap-Studio/issues)

</div>

Krótki odpoczynek zamiast kolejnych minut scrollowania. Wybierasz dźwięk i długość, zamykasz oczy, a aplikacja budzi Cię po 10 do 30 minutach. Jeśli chcesz, zaproponuje też przerwę, gdy długo przewijasz w wybranych aplikacjach.

Cała aplikacja jest po polsku i po angielsku.

## Zrzuty ekranu

| Przed drzemką | W trakcie drzemki | Pobudka |
|---|---|---|
| <img src="docs/screenshots/pl/home.png" width="230" alt="Ekran Odpoczynek: drzemka 15 minut, przyciski 10, 15, 20 i 30 minut, wybrany dźwięk i przycisk Zaczynam drzemkę"> | <img src="docs/screenshots/pl/napping.png" width="230" alt="Trwająca drzemka: pozostały czas, godzina pobudki oraz przyciski Pauza i Zakończ sesję"> | <img src="docs/screenshots/pl/waking.png" width="230" alt="Ekran pobudki z przyciskami Już nie śpię i Jeszcze 2 minuty"> |

| Dźwięki | Ustawienia |
|---|---|
| <img src="docs/screenshots/pl/sounds.png" width="230" alt="Ekran Dźwięki: kafelki takie jak Deszcz, Morze, Las, Łąka, Samolot i Pociąg oraz suwak głośności"> | <img src="docs/screenshots/pl/settings.png" width="230" alt="Ekran Ustawienia: język, tryb pobudki, głośność pobudki i test alarmu"> |

*Prawdziwe ekrany aplikacji na emulatorze z Androidem 15.*

## Funkcje

- **Drzemki na 10, 15, 20 lub 30 minut:** możesz je wstrzymać, wznowić lub zakończyć w aplikacji i z powiadomienia.
- **12 dźwięków działających bez internetu:** deszcz, morze, las, łąka, samolot, pociąg, burza, sztorm, kominek, wiatr, szum biały i szum brązowy. Telefon sam je wytwarza, to nie są nagrania.
- **Łagodne przejścia:** dźwięk powoli narasta, płynnie zmienia się po wybraniu innego i cichnie przed pobudką.
- **Dwa sposoby pobudki:** delikatny dzwonek w trybie **Łagodny** albo mocne, powtarzane tony z wibracją w trybie **Dla śpiochów**. Pobudka ma własną głośność i pięciosekundowy test.
- **Alarm, na który trzeba odpowiedzieć:** dzwoni, aż potwierdzisz, że już nie śpisz, najdłużej 10 minut. Raz możesz dodać dwie minuty.
- **Rozmowa nie kasuje alarmu:** połączenie albo inny odtwarzacz tylko wycisza dźwięk drzemki. Alarm dzwoni także w trakcie rozmowy.
- **Propozycje przerwy:** opcjonalne, po 10, 20 lub 30 minutach przewijania w wybranych aplikacjach, z godzinami ciszy w nocy.
- **Polski i angielski:** aplikacja używa języka telefonu albo tego, który wybierzesz w Ustawieniach.
- **Aktualizacje z wnętrza aplikacji:** najpierw widzisz wszystkie zmiany, potem aplikacja pobiera, sprawdza i instaluje nową wersję.
- **Bez konta, reklam i analityki:** dźwięki i ustawienia zostają w telefonie.

## Jak zacząć

### Instalacja

1. Na telefonie z Androidem 8 lub nowszym otwórz [Releases](https://github.com/pi0trdotsys/Power-Nap-Studio/releases) i pobierz plik APK najnowszej wersji. [Lista zmian](CHANGELOG.md) mówi, co jest w każdej z nich.
2. Otwórz plik. Android zapyta, czy przeglądarka może instalować aplikacje; zezwól i potwierdź.
3. W **Ustawieniach** włącz powiadomienia i, jeśli aplikacja o to prosi, dokładne alarmy. Bez nich drzemka się nie zacznie.
4. Wybierz sposób pobudki, sprawdź głośność alarmów w telefonie i naciśnij **Test alarmu**.

### Aktualizacja

Aplikacja szuka nowej wersji po otwarciu, najwyżej co 6 godzin, ale w trakcie drzemki nie proponuje ani nie zaczyna aktualizacji. Raz na dobę sprawdza też w tle, także gdy nikt jej nie otwiera, i wysyła jedno powiadomienie na wersję: z listą zmian i przyciskiem **Zaktualizuj**. Powiadomienia wyłączysz przełącznikiem w sekcji **Aktualizacje**. Przed aktualizacją wypisuje wszystkie zmiany od Twojej wersji, także z pominiętych wydań. Potem pobiera plik APK, sprawdza jego sumę SHA-256, nazwę pakietu, wersję i podpis i oddaje go Androidowi. Za pierwszym razem Android zapyta, czy Drzemka może instalować aplikacje. Ustawienia zostają, a po aktualizacji aplikacja raz pokazuje, co nowego.

Możesz też sprawdzić to samodzielnie w **Ustawienia → Aktualizacje**, gdzie zostaje historia zmian.

Wersja 0.1 nie umie się aktualizować, więc nowszy plik APK trzeba raz zainstalować ręcznie. Jeśli Android nie chce go zainstalować na starą wersję, obie mają różne podpisy. Najpierw odinstaluj starą; to usuwa jej ustawienia.

### Budowanie ze źródeł

Potrzebujesz JDK 17 lub 21 i Android SDK (Platform 36, Build Tools 35.0.0). Gradle Wrapper jest w repozytorium.

```sh
git clone https://github.com/pi0trdotsys/Power-Nap-Studio.git
cd Power-Nap-Studio/android
bash gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

W Windows użyj `.\gradlew.bat` zamiast `bash gradlew`. Jeśli Gradle nie znajduje SDK, ustaw `ANDROID_HOME` albo utwórz plik `android/local.properties` z wierszem `sdk.dir=...`; Git go pomija.

To wersja deweloperska podpisana kluczem debug, innym niż klucz wydanej aplikacji, więc najpierw odinstaluj wydaną aplikację. To usuwa jej ustawienia.

## Jak działa drzemka

1. Na karcie **Odpoczynek** wybierz dźwięk i długość, potem naciśnij **Zaczynam drzemkę**. Dźwięk narasta przez 8 sekund i gra także przy wyłączonym ekranie. W trakcie drzemki możesz wybrać inny.
2. W ostatniej minucie dźwięk cichnie, do 30% swojej głośności.
3. Alarm jest ustawiony jak budzik Androida, więc zadzwoni nawet wtedy, gdy system zamknie w tym czasie aplikację.
4. Tryb **Dla śpiochów**, ustawiony na początku, osiąga pełną głośność w 2 sekundy i dodatkowo wibruje. **Łagodny** narasta przez 10 sekund.
5. Alarm zatrzymuje przycisk **Już nie śpię**, w aplikacji albo w powiadomieniu. Samo otwarcie aplikacji lub powiadomienia go nie wyłącza. Bez odpowiedzi kończy się po 10 minutach.
6. **Jeszcze 2 minuty** działa raz na drzemkę.

Głośność pobudki (od 10 do 100%) to część głośności alarmów w telefonie. Aplikacja pokazuje tę głośność, ale nigdy jej nie zmienia.

**Sprawdź alarm na swoim telefonie, zanim zaczniesz na nim polegać.** W sekcji [Status projektu](#status-projektu) jest lista tego, co może go wyciszyć.

## Propozycje przerwy

Propozycje są wyłączone, dopóki ich nie włączysz:

1. W **Ustawienia → Przerwa od scrollowania** włącz **Proponuj odpoczynek**, przeczytaj, co aplikacja będzie odbierać, i wyraź zgodę.
2. W ustawieniach ułatwień dostępu Androida, które otworzą się jako następne, włącz **Przerwa od scrollowania**, czyli usługę tej aplikacji. Android 13 i nowszy może to zablokować aplikacjom instalowanym z pliku. Otwórz wtedy stronę Drzemki w ustawieniach telefonu, dotknij trzech kropek i wybierz **Zezwól na ustawienia z ograniczonym dostępem**.
3. Wróć do Drzemki i wybierz aplikacje oraz czas: 10, 20 lub 30 minut.

Jak to liczy:

- Minuta się liczy, jeśli było w niej przewijanie w wybranej aplikacji. Propozycja pojawia się, gdy w ciągu godziny zbierze się dość takich minut, w tym co najmniej trzy w ostatnich pięciu minutach.
- Ponad 5 minut bez przewijania albo otwarcie aplikacji spoza listy zaczyna liczenie od nowa.
- Propozycja pojawia się najwyżej raz na godzinę. Nie ma jej przez godzinę po drzemce ani od 22:00 do 8:00, gdy godziny ciszy są włączone (tak jest na początku).
- **Zaplanuj 15 min drzemki** tylko otwiera aplikację z ustawionymi 15 minutami; drzemkę zaczynasz samodzielnie. **Za godzinę** wycisza propozycje na godzinę, a **Nie dzisiaj** do północy.

Niektóre aplikacje nie zgłaszają Androidowi przewijania, więc nie da się go policzyć. Propozycja to tylko sygnał do przerwy. Aplikacja nie rozpoznaje zmęczenia ani zaburzeń snu. Drzemki działają bez tego wszystkiego.

## Prywatność

- Nie ma konta, reklam ani analityki. Ustawienia są zapisane w telefonie, a aplikacja jest wyłączona z kopii zapasowej Androida i z przenoszenia danych na nowy telefon. Odinstalowanie je usuwa.
- Aplikacja łączy się tylko z GitHubem: pyta o listę wydań tego projektu i pobiera aktualizację, gdy dotkniesz przycisku. Nie wysyła niczego o Tobie ani o drzemkach; GitHub widzi adres IP, jak każda strona.
- Do propozycji przerwy aplikacja dostaje od Androida rodzaj zdarzenia (przewijanie, zmiana aplikacji), identyfikator aplikacji i czas. Aplikacje spoza listy pomija, a licznik minut trzyma tylko w pamięci. Nie czyta tekstu na ekranie, wpisywanych treści ani zrzutów ekranu.

Pełny opis jest w [docs/PRIVACY.md](docs/PRIVACY.md).

## Technologie

- **Aplikacja na Androida:** Kotlin, Jetpack Compose (Material 3); dźwięk jest obliczany w kodzie i odtwarzany przez `AudioTrack`
- **Wersje Androida:** od 8.0 (`minSdk 26`), budowana dla Androida 16 (`targetSdk 36`)
- **Makieta webowa:** TypeScript, React, TanStack Start i Router, Tailwind CSS, Vite, zrobiona w [Lovable](https://lovable.dev)
- **GitHub Actions:** testy, budowanie, kontrole bezpieczeństwa i wydania

## Dla deweloperów

| Ścieżka | Co jest w środku |
|---|---|
| `android/` | aplikacja, jej testy i Gradle Wrapper |
| `src/` | pierwsza makieta webowa: ekrany do klikania, bez odliczania i dźwięku |
| `public/drzemka-icon.svg` | ikona jako rysunek wektorowy |
| `docs/screenshots/` | zrzuty ekranu po polsku i po angielsku |
| [Architektura](docs/ANDROID-ARCHITECTURE.md) | jak zbudowana jest aplikacja na Androida i dlaczego |
| [Raport z testów](docs/VERIFICATION.md) | co sprawdzono na emulatorze w wersji 0.1, czego nie i jak powtórzyć testy i zrzuty |
| [Opis makiety](docs/CODEX.md), [pierwotny plan](docs/PLAN-ROZWOJU.md) | starsze dokumenty |
| [`CHANGELOG.md`](CHANGELOG.md) | zmiany w każdej wersji, nowe po polsku i po angielsku; ten sam tekst aplikacja pokazuje przed aktualizacją i po niej |

Pierwsze polecenie sprawdza, czy oba języki mają te same teksty, a ostatnie uruchamia testy i Android Lint:

```sh
python3 tools/check-locales.py
cd android
bash gradlew :app:testDebugUnitTest :app:lintDebug
```

GitHub Actions robi to samo przy każdej zmianie w aplikacji i przechowuje przy przebiegu plik APK w wersji debug.

Żeby wydać wersję, podnieś `versionName` i `versionCode` w `android/app/build.gradle.kts`, opisz zmiany w `CHANGELOG.md` (po polsku, a pod `### English` po angielsku), scal i uruchom workflow **Release** w GitHub Actions.

Makieta powstała pierwsza i nie jest częścią aplikacji. Potrzebuje [Bun](https://bun.sh) i otwiera się pod adresem `http://localhost:8080`:

```sh
bun install
bun run dev
```

Można ją też edytować w [Lovable](https://lovable.dev/projects/365b5513-dcf0-4fd0-ad70-15320c7f7b3d). Zmiany zrobione tam trafiają do tego repozytorium, a każdy push na `main` wraca do Lovable, więc nie przepisuj historii tej gałęzi i nie edytuj ręcznie migracji bazy, którymi zarządza Lovable.

## Status projektu

Aktywny. Znane ograniczenia:

- Alarm nie zadzwoni, jeśli telefon jest wyłączony, został uruchomiony ponownie w trakcie drzemki albo aplikację zatrzymano siłowo. Po ponownym uruchomieniu aplikacja informuje, że drzemka została przerwana.
- Jeśli telefon nie może odtworzyć dźwięku, drzemka kończy się razem z alarmem, a aplikacja pokazuje błąd.
- Głośność alarmów w telefonie, tryb Nie przeszkadzać, słuchawki, Bluetooth i ograniczenia baterii ustawione przez producenta mogą przyciszyć albo wyciszyć alarm.
- Drzemki sprawdzono na emulatorze z Androidem 15, a zachowanie w trakcie rozmowy tylko w testach automatycznych. Prawdziwej głośności, wibracji, słuchawek i Bluetootha na telefonie nie sprawdzano.
- W wersji 0.1 połączenie albo inny odtwarzacz kasuje alarm. Nowsze wersje nie mają tego problemu.
- Aplikacji nie ma w Google Play. Publikacja wymagałaby podpisanego wydania, deklaracji o ułatwieniach dostępu i pracy w tle, danych kontaktowych w polityce prywatności i oceny sklepu.

## Licencja

MIT, zobacz [LICENSE](LICENSE).
