package com.example.studyplanner

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

// Everything the screen needs to draw. Replaced with copy(), never edited.
data class StudyPlannerUiState(
    val tasks: List<String> = emptyList()
)

// The ViewModel owns the task list, so it survives rotation.
class StudyPlannerViewModel : ViewModel() {

    var uiState by mutableStateOf(StudyPlannerUiState())
        private set

    // TODO 1 – add a task. Blank titles are ignored.
    fun addTask(title: String) {
        if (title.isNotBlank()) {
            uiState = uiState.copy(tasks = uiState.tasks + title.trim())
        }
    }
}
