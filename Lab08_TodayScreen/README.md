# Lab 8 – State Management and Side Effects: the Today Screen

Week 8: State Management & Side Effects in Compose.

Built from `CSC402_Lecture08_Build_Guide.pdf` (slides 39–49): the Study Planner **Today** screen. It loads tasks, lets you tick them, and shows messages.

## The six files (in the order they were written)

| # | File | What it holds |
|---|---|---|
| 1 | `StudyTask.kt` | One task: id, title, course, done or not |
| 2 | `TodayUiState.kt` | Everything the screen needs to draw |
| 3 | `FakeTaskRepository.kt` | Pretends to load (1.5 s) and save (0.3 s) slowly |
| 4 | `TodayViewModel.kt` | Holds the state in a `MutableStateFlow` and changes it |
| 5 | `TodayScreen.kt` | `TodayRoute`, `TaskRow` and `TodayScreen` |
| 6 | `MainActivity.kt` | The single Activity that shows `TodayRoute` |

Libraries added in `app/build.gradle.kts` (slide 25):

```kotlin
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.11.0")
```

## What should happen when it runs

| Do this | You should see | Why |
|---|---|---|
| Open the app | Spinner for about 1.5 s | `isLoading = true` until `init` finishes |
| Wait | The three tasks appear by themselves | `update` → `StateFlow` → recomposition |
| Tick a task | Box ticked, "Marked as done" at the bottom | event up → `launch` → `message` → `LaunchedEffect` |
| Tap Help | "Tick a task when you finish it" | `rememberCoroutineScope` in a click |
| Rotate | Ticks stay, no spinner again | The ViewModel survives, so `init` doesn't run again |

## Where things are

- The loading starts in `init { viewModelScope.launch { ... } }` in `TodayViewModel`.
- The message is shown in `LaunchedEffect(uiState.message)` in `TodayScreen`.
- The state is held by `TodayViewModel`, read by `TodayRoute` (`collectAsStateWithLifecycle`), and drawn by `TodayScreen`.
