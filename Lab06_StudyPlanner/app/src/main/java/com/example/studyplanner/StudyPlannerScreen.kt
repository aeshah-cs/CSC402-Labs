package com.example.studyplanner

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studyplanner.ui.theme.StudyPlannerTheme

// The Route: owns the draft text and connects the ViewModel to the Screen.
@Composable
fun StudyPlannerRoute(
    modifier: Modifier = Modifier,
    viewModel: StudyPlannerViewModel = viewModel()
) {
    // TODO 2 – the draft survives rotation
    var draft by rememberSaveable { mutableStateOf("") }

    StudyPlannerScreen(
        uiState = viewModel.uiState,
        draft = draft,
        // TODO 3 – store what the user types
        onDraftChange = { draft = it },
        // TODO 4 – add the task, then clear the field
        onAddTask = {
            viewModel.addTask(draft)
            draft = ""
        },
        modifier = modifier
    )
}

// The Screen: stateless. State comes in, events go out.
@Composable
fun StudyPlannerScreen(
    uiState: StudyPlannerUiState,
    draft: String,
    onDraftChange: (String) -> Unit,
    onAddTask: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TaskCount(count = uiState.tasks.size)

        // TODO 5 – the input row
        AddTaskRow(text = draft, onTextChange = onDraftChange, onAdd = onAddTask)

        // TODO 6 – the list of tasks
        uiState.tasks.forEach { task -> Text("• $task") }
    }
}

@Preview(showBackground = true)
@Composable
fun StudyPlannerScreenPreview() {
    StudyPlannerTheme {
        StudyPlannerScreen(
            uiState = StudyPlannerUiState(tasks = listOf("Read Ch. 2", "Finish Lab 6")),
            draft = "",
            onDraftChange = {},
            onAddTask = {}
        )
    }
}
