# Lab 6 – Study Planner: Lifecycle and State Hoisting

Week 6: Lifecycle of an Activity & State Hoisting in Compose.

Built from `CSC402_L6_StudyPlanner_Guide.pdf`: the "Add a task" screen with a Route, a stateless Screen and a ViewModel.

## Files

| File | What it holds | TODOs |
|---|---|---|
| `MainActivity.kt` | The only Activity. Shows `StudyPlannerRoute()` | – |
| `StudyPlannerViewModel.kt` | `StudyPlannerUiState` and the ViewModel that owns the task list | 1 |
| `StudyPlannerScreen.kt` | `StudyPlannerRoute` (owns the draft) and `StudyPlannerScreen` (stateless) + preview | 2–6 |
| `StudyPlannerComponents.kt` | `TaskCount` and `AddTaskRow` + preview | 7 |

## One tap, step by step

1. You type → `AddTaskRow` calls `onTextChange` → the Route sets `draft` (event **up**).
2. Compose redraws → the new `draft` reaches the text field (state **down**).
3. You tap Add → `onAddTask` → `viewModel.addTask(draft)` → a new `uiState` made with `copy()`.
4. Compose sees the new `uiState` → the count and the list redraw.

## Part C tests (expected results)

| # | Do this | Result |
|---|---|---|
| 1 | Type "Read Ch. 2" | Text appears in the field |
| 2 | Tap Add | Count becomes 1, task in the list, field empties |
| 3 | Tap Add with an empty field or only spaces | Nothing changes (`isNotBlank()`) |
| 4 | Type half a task, rotate | Half-typed text is still there (`rememberSaveable`) |
| 5 | Add two tasks, rotate | Both still there, count is 2 (same ViewModel) |
| 6 | Swipe the app away in Recents, reopen | List is empty – expected, no storage yet |

## Library added (Step A2)

`libs.versions.toml`:
```toml
androidx-lifecycle-viewmodel-compose = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-compose", version.ref = "lifecycleRuntimeKtx" }
```
`app/build.gradle.kts`:
```kotlin
implementation(libs.androidx.lifecycle.viewmodel.compose)
```
