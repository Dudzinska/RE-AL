# RE:AL — Reconnect with real life

Aplikacja mobilna na Androida w Kotlinie (Jetpack Compose).

RE:AL pomaga świadomie korzystać z telefonu. Zamiast samego blokowania aplikacji,
proponuje zadania offline. Za wykonane zadanie użytkownik dostaje dodatkowy czas
na wybrane aplikacje.

Projekt studencki: Klaudia Dudzińska, nr 135052.

## Ekrany

| Ekran | Co pokazuje |
| --- | --- |
| Home | Powitanie, limit czasu (koło postępu), seria dni, zdobyty czas, aktualne zadanie, skróty do statystyk i zarządzania aplikacjami |
| Task | Lista zadań offline z filtrem po kategorii |
| Task detail | Szczegóły zadania: obraz, kategoria, poziom trudności, czas, nagroda, przycisk „Dodaj zdjęcie”, przycisk „Zadanie wykonane”, komunikat na dole i dialog „Czas na przerwę!” |
| Statistic | Ukończone zadania, zdobyty czas, seria dni, wykres tygodnia, postęp zadań |
| Profile | Imię użytkownika, suwak dziennego limitu, lista aplikacji z limitem (przełączniki), informacje o aplikacji |

## Uruchomienie

Wymagania: Android Studio (Ladybug lub nowsze), JDK 17, Android SDK 34.

1. Otwórz folder projektu w Android Studio.
2. Poczekaj na synchronizację Gradle. Android Studio samo pobierze Gradle.
3. Wybierz emulator lub telefon i kliknij **Run**.

Z linii poleceń (opcjonalnie): zainstaluj Gradle 8.7 i uruchom `gradle wrapper`, a potem `./gradlew assembleDebug`.
Plik APK pojawi się w `app/build/outputs/apk/debug/app-debug.apk`.

## Struktura projektu

```
app/src/main/java/com/real/app/
├── MainActivity.kt          # punkt wejścia aplikacji
├── data/
│   ├── Models.kt            # modele danych: zadanie, aplikacja, stan aplikacji
│   └── SampleData.kt        # przykładowe zadania i aplikacje
└── ui/
    ├── RealApp.kt           # nawigacja i dolny pasek (HOME, TASK, STATISTIC, PROFILE)
    ├── RealViewModel.kt     # stan aplikacji i logika (ukończenie zadania, limity)
    ├── HomeScreen.kt
    ├── TasksScreen.kt
    ├── TaskDetailScreen.kt
    ├── StatsScreen.kt
    ├── ProfileScreen.kt
    ├── Format.kt            # formatowanie minut (np. 1h 12min)
    └── theme/Theme.kt       # kolory i motyw Material 3
```

## Zakres wersji 1.0

- Stan aplikacji jest w pamięci (ViewModel). Po restarcie aplikacji dane wracają do wartości początkowych.
- Blokowanie prawdziwych aplikacji systemowych nie jest jeszcze podłączone.
- Przycisk „Dodaj zdjęcie” oznacza zadanie jako mające zdjęcie (bez wybierania pliku z galerii).
- Dialog „Czas na przerwę!” pojawia się, gdy dzienny limit jest wyczerpany.

## Plan rozwoju

- Zapis ustawień i postępów lokalnie (DataStore / Room).
- Wybór zdjęcia z galerii lub aparatu.
- Prawdziwe limity aplikacji przez UsageStatsManager i AccessibilityService.
- Przypomnienia o zadaniach.
