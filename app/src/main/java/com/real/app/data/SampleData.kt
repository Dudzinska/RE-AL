package com.real.app.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.WaterDrop

/** Starting content of the app. Later this can be replaced by a local database. */
object SampleData {

    val tasks: List<OfflineTask> = listOf(
        OfflineTask(
            id = 1,
            title = "Posprzątaj swoje biurko",
            description = "Odłóż rzeczy na miejsce i wyczyść blat. Zacznij od małego kroku.",
            category = "Porządek",
            difficulty = "Łatwe",
            durationMinutes = 10,
            rewardMinutes = 15,
            icon = Icons.Filled.CleaningServices,
        ),
        OfflineTask(
            id = 2,
            title = "Umyj naczynia",
            description = "Zmyj naczynia po ostatnim posiłku. Kuchnia od razu będzie przyjemniejsza.",
            category = "Porządek",
            difficulty = "Łatwe",
            durationMinutes = 10,
            rewardMinutes = 15,
            icon = Icons.Filled.WaterDrop,
        ),
        OfflineTask(
            id = 3,
            title = "Spacer 20 minut",
            description = "Wyjdź na zewnątrz i przejdź się bez telefonu. Oddychaj spokojnie.",
            category = "Ruch",
            difficulty = "Średnie",
            durationMinutes = 20,
            rewardMinutes = 30,
            icon = Icons.Filled.DirectionsWalk,
        ),
        OfflineTask(
            id = 4,
            title = "Przeczytaj 10 stron książki",
            description = "Wybierz książkę i przeczytaj 10 stron w spokojnym miejscu.",
            category = "Nauka",
            difficulty = "Średnie",
            durationMinutes = 15,
            rewardMinutes = 20,
            icon = Icons.Filled.Book,
        ),
        OfflineTask(
            id = 5,
            title = "Krótkie rozciąganie",
            description = "Rozciągnij plecy, szyję i nogi. Kilka minut wystarczy, aby poczuć różnicę.",
            category = "Zdrowie",
            difficulty = "Łatwe",
            durationMinutes = 5,
            rewardMinutes = 10,
            icon = Icons.Filled.SelfImprovement,
        ),
        OfflineTask(
            id = 6,
            title = "Zadzwoń do bliskiej osoby",
            description = "Zadzwoń do kogoś, z kim dawno nie rozmawiałaś. Zapytaj, co u niego słychać.",
            category = "Relacje",
            difficulty = "Łatwe",
            durationMinutes = 10,
            rewardMinutes = 15,
            icon = Icons.Filled.Phone,
        ),
    )

    val limitedApps: List<LimitedApp> = listOf(
        LimitedApp(id = 1, name = "Instagram", packageName = "com.instagram.android", limitMinutes = 45),
        LimitedApp(id = 2, name = "TikTok", packageName = "com.zhiliaoapp.musically", limitMinutes = 30),
        LimitedApp(id = 3, name = "YouTube", packageName = "com.google.android.youtube", limitMinutes = 60),
        LimitedApp(id = 4, name = "Facebook", packageName = "com.facebook.katana", limitMinutes = 20),
        LimitedApp(id = 5, name = "X", packageName = "com.twitter.android", limitMinutes = 15),
    )

    val initialState: RealUiState = RealUiState(
        tasks = tasks,
        limitedApps = limitedApps,
    )
}
