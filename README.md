# CSC 402 – Mobile Application Programming Labs

Aeshah Almaghrabi · Computer Science · Imam Abdulrahman Bin Faisal University · 1st term 2026–2027

All my lab work for CSC 402 in one repository. Each lab is a separate Android Studio project in its own folder, so any lab can be opened and run on its own. Every lab was added on its own branch and merged into `main` with a pull request.

| Lab | Week topic | Folder | App |
|---|---|---|---|
| 1 | Android overview & environment setup | [`Lab01_HelloAndroid`](Lab01_HelloAndroid) | First app: Hello Android |
| 2 | Kotlin fundamentals | [`Lab02_TraceTheCode`](Lab02_TraceTheCode) | Trace the Code snippets + answers |
| 3 | Compose UI fundamentals | [`Lab03_ComposeUI`](Lab03_ComposeUI) | Profile screen with layouts and modifiers |
| 4 | Activities, composable screens & state | [`Lab04_Attendance`](Lab04_Attendance) | Attendance check-in (state down, events up) |
| 5 | Intents & Navigation Compose | [`Lab05_Navigation`](Lab05_Navigation) | Course Feedback with 3 destinations + implicit Intents |
| 6 | Lifecycle & state hoisting | [`Lab06_StudyPlanner`](Lab06_StudyPlanner) | Study Planner: Route, Screen and ViewModel |
| 7 | Views/Fragments & single-Activity apps | [`Lab07_ViewsInterop`](Lab07_ViewsInterop) | `AndroidView` and a Fragment inside Compose |
| 8 | State management & side effects | [`Lab08_TodayScreen`](Lab08_TodayScreen) | Today screen with StateFlow and LaunchedEffect |
| 10 | Saving data with Room | [`Lab10_RoomDatabase`](Lab10_RoomDatabase) | Today screen saved in a Room database |
| 12 | Broadcast receivers & WorkManager | [`Lab12_Notifications`](Lab12_Notifications) | Focus banner and daily reminder notification |

## How to open a lab

1. Clone the repo.
2. In Android Studio: **File → Open** and pick the lab folder (for example `Lab06_StudyPlanner`), not the repo root.
3. Wait for Gradle sync, then **Run**.

Built with Android Studio, Kotlin, Jetpack Compose and Material 3 (minSdk 24).

See [`AI_USE_LOG.md`](AI_USE_LOG.md) for how AI tools were used.
