# Lab 4 – Activities, Composable Screens and State (Attendance)

Week 4: Creating Apps – Activities, Composable Screens & State.

The attendance example from Lecture 4 (`Attendance_Example` + `CSC402_Attendance_Example_Annotated.pdf`), typed into a new project and run.

## How the file is organised

`MainActivity.kt` goes in the same order as the lecture:

1. **State** – `AttendanceUiState`: every field is a `val` with a default, so the object is replaced, never edited.
2. **Screen** – `AttendanceScreen` is stateless: data comes in as `uiState`, the tap goes out as `onCheckIn`.
3. **Previews** – two previews (not checked in / checked in) that work because the screen only takes parameters.
4. **Route** – `AttendanceRoute` owns the state. `uiState = uiState` is state flowing down, `onCheckIn = { ... }` is the event flowing up.
5. **Activity** – `MainActivity` calls `setContent` once and shows the route.

## What to try

Tap **Check in**: the count goes from 12 to 13 and the button becomes disabled.

Experiment from slide 37: replace the `onCheckIn` body with `uiState.checkedInCount + 1` (no assignment). Nothing changes on screen, because no new state object was assigned, so Compose has no reason to redraw. Put the `copy()` version back afterwards.
