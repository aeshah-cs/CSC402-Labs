# Lab 12 – Focus Banner and Daily Reminder

Week 12: Broadcast Receivers & WorkManager.

Built from `CSC402_Lecture12_Build_Guide.pdf`. This lab starts from a copy of the Lab 10 Study Planner (tasks saved in Room) and adds a broadcast receiver, a notification and WorkManager.

## What changed from Lab 10

| Step | File | Change |
|---|---|---|
| 1 | `app/build.gradle.kts` | WorkManager `2.12.0` (`work-runtime-ktx`) |
| 2 | `AndroidManifest.xml` | `POST_NOTIFICATIONS` permission |
| 3 | `res/drawable/ic_notification.xml` | New: the bell icon for the notification |
| 4 | `AirplaneMode.kt` | New: `AirplaneModeReceiver`, `isAirplaneModeOn`, `rememberAirplaneModeOn` (registered in `DisposableEffect`) |
| 5 | `NotificationHelper.kt` | New: the `study_reminders` channel and `showReminder` |
| 6 | `NotificationPermission.kt` | New: asks for the notification permission (Android 13+) |
| 7 | `StudyTaskDao.kt` | `countUnfinished()` as a `suspend` query |
| 8 | `ReminderWorker.kt` | New: `ReminderWorker` and `scheduleDailyReminder` (unique work, `KEEP`) |
| 9 | `TodayViewModel.kt` | `onRemindMe()`: a one-time request with a 10-second delay |
| 10 | `TodayScreen.kt` | Focus card, **Remind me** button, `isFocusMode` and `onRemindMe` |
| 11 | `MainActivity.kt` | `createReminderChannel` and `scheduleDailyReminder` at start |

The **Clear done** button from the Lab 10 challenge is kept.

## Tests to run (Step 12)

| Do this | You should see |
|---|---|
| Open the app the first time | The notification permission dialog |
| Turn airplane mode on | The focus card appears |
| Turn airplane mode off | The card disappears |
| Leave one task unticked, tap Remind me | "Reminder in 10 seconds. Close the app!" |
| Swipe the app away, wait 10 seconds | "Study Planner – You have … unfinished tasks." |
| Tick every task, Remind me, close | No notification |

To test the reminder, swipe the app away. Don't press Stop in Android Studio or Force stop, because that cancels the background work.
