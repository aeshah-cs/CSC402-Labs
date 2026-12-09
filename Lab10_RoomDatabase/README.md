# Lab 10 – Saving Tasks with Room

Week 10: Saving Data with Room.

Built from `CSC402_Lecture10_Build_Guide.pdf`. This lab starts from a copy of the Lab 8 project and replaces `FakeTaskRepository` with a real Room database, so tasks are still there after the app is closed or the phone restarts.

## What changed from Lab 8

| Step | File | Change |
|---|---|---|
| 1 | `build.gradle.kts` (Project) | KSP plugin `2.3.7` with `apply false` |
| 2 | `app/build.gradle.kts` | KSP plugin, Room `2.8.5` (`room-runtime` + `ksp(room-compiler)`) |
| 3 | `StudyTask.kt` | `@Entity`, `@PrimaryKey(autoGenerate = true)`, `@ColumnInfo(name = "is_done")` |
| 4 | `StudyTaskDao.kt` | New: `getAllTasks()` as a `Flow`, plus `insert`/`update`/`delete` as `suspend` |
| 5 | `StudyDatabase.kt` | New: the `@Database` with one shared instance |
| 6 | `TaskRepository.kt` | New: the only class that talks to the DAO |
| 7 | `FakeTaskRepository.kt` | Deleted |
| 8 | `TodayViewModel.kt` | `AndroidViewModel`, collects the Flow, new `onAddTask` |
| 9 | `TodayScreen.kt` | `AddTaskRow`, `onAddTask`, empty-list message |
| Challenge | DAO → repository → ViewModel → Screen | **Clear done** button: `DELETE FROM study_tasks WHERE is_done = 1` |

`MainActivity.kt` and `TodayUiState.kt` did not change.

## Tests to run (Step 10)

| Do this | You should see |
|---|---|
| First start | "No tasks yet. Add your first one above." |
| Type "Lab 8 report", tap Add | Task appears, "Task added" |
| Add two more | Three tasks in the order added (`ORDER BY id`) |
| Tap Add with an empty field | Nothing happens (`isBlank()`) |
| Tick a task | Box ticked, "Marked as done" |
| Rotate | Nothing changes (same ViewModel) |
| Swipe the app away, open again | Tasks and ticks are still there (saved in Room) |
| Tick two, tap Clear done | Both disappear, "Done tasks cleared" |

## Who writes the SQL?

- `@Query` (choosing *which* rows, or deleting many): I write it.
- `@Insert`, `@Update`, `@Delete` (one object): Room writes it from the `@Entity`.

Writes are `suspend` because they happen once. The read is a `Flow` because it keeps watching the table and sends a new list every time it changes. That's why the ViewModel doesn't update the list by hand after a tick anymore.
