package com.real.app.data

import androidx.compose.ui.graphics.vector.ImageVector

/** An offline activity that the user can do to earn extra screen time. */
data class OfflineTask(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val difficulty: String,
    val durationMinutes: Int,
    val rewardMinutes: Int,
    val icon: ImageVector,
    val completed: Boolean = false,
    val hasPhoto: Boolean = false,
    val favorite: Boolean = false,
)

/** A social app covered by the daily limit. */
data class LimitedApp(
    val id: Int,
    val name: String,
    val packageName: String,
    val limitMinutes: Int,
    val enabled: Boolean = true,
)

/** Full state of the RE:AL app. Kept in one immutable object for simple Compose updates. */
data class RealUiState(
    val userName: String = "Klaudia",
    val dailyLimitMinutes: Int = 120,
    val usedMinutes: Int = 72,
    val bonusMinutes: Int = 45,
    val streakDays: Int = 2,
    val tasks: List<OfflineTask> = emptyList(),
    val limitedApps: List<LimitedApp> = emptyList(),
    val weeklyUsage: List<Int> = listOf(95, 110, 80, 118, 90, 60, 72),
) {
    /** Total time available today: base limit plus time earned from tasks. */
    val totalAvailableMinutes: Int get() = dailyLimitMinutes + bonusMinutes

    val remainingMinutes: Int get() = (totalAvailableMinutes - usedMinutes).coerceAtLeast(0)

    val limitExhausted: Boolean get() = remainingMinutes == 0

    val currentTask: OfflineTask? get() = tasks.firstOrNull { !it.completed }

    val completedCount: Int get() = tasks.count { it.completed }

    val totalEarnedMinutes: Int get() = tasks.filter { it.completed }.sumOf { it.rewardMinutes }
}
