package com.real.app.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.real.app.data.SampleData

/** Holds the app state and handles all user actions. */
class RealViewModel : ViewModel() {

    var uiState by mutableStateOf(SampleData.initialState)
        private set

    /** Marks a task as done and gives the user extra time. Returns false if it was already done. */
    fun completeTask(taskId: Int): Boolean {
        val task = uiState.tasks.firstOrNull { it.id == taskId } ?: return false
        if (task.completed) return false

        uiState = uiState.copy(
            bonusMinutes = uiState.bonusMinutes + task.rewardMinutes,
            tasks = uiState.tasks.map {
                if (it.id == taskId) it.copy(completed = true) else it
            },
        )
        return true
    }

    fun addPhoto(taskId: Int) {
        uiState = uiState.copy(
            tasks = uiState.tasks.map {
                if (it.id == taskId) it.copy(hasPhoto = true) else it
            },
        )
    }

    fun toggleFavorite(taskId: Int) {
        uiState = uiState.copy(
            tasks = uiState.tasks.map {
                if (it.id == taskId) it.copy(favorite = !it.favorite) else it
            },
        )
    }

    /** Skips the task for now: it goes to the end of the list. */
    fun skipTask(taskId: Int) {
        val task = uiState.tasks.firstOrNull { it.id == taskId } ?: return
        uiState = uiState.copy(tasks = uiState.tasks.filter { it.id != taskId } + task)
    }

    fun setDailyLimit(minutes: Int) {
        uiState = uiState.copy(dailyLimitMinutes = minutes.coerceIn(MIN_LIMIT, MAX_LIMIT))
    }

    fun setAppEnabled(appId: Int, enabled: Boolean) {
        uiState = uiState.copy(
            limitedApps = uiState.limitedApps.map {
                if (it.id == appId) it.copy(enabled = enabled) else it
            },
        )
    }

    fun setUserName(name: String) {
        val clean = name.trim()
        if (clean.isNotEmpty()) uiState = uiState.copy(userName = clean)
    }

    companion object {
        const val MIN_LIMIT = 30
        const val MAX_LIMIT = 240
        const val LIMIT_STEP = 15
    }
}
