# Lab 5 – Intents and Navigation (Navigation Compose)

Week 5: Intents & Navigation.

A small "Course Feedback" app with three screens inside one Activity, plus two implicit Intents that open other apps.

## Screens

| Route | Screen | What it shows |
|---|---|---|
| `home` | `HomeScreen` | Buttons to the other screens and to the Intents |
| `rate/{code}` | `CourseRatingRoute` → `CourseRatingScreen` | Star rating for the course passed as an argument |
| `news` | `CampusNewsScreen` | A short list of news cards |

## What it practises

- **Navigation Compose**: `rememberNavController()`, `NavHost`, `composable()` destinations, `navigate()` and `popBackStack()` (`CourseApp.kt`).
- **Passing an argument** in the route: `rate/{code}` with `navArgument("code")`.
- **Screens don't know about the NavController.** They only get lambdas like `onNewsClick`, so they can still be previewed.
- **Implicit Intents**: `ACTION_VIEW` opens the IAU website in the browser, and `ACTION_SEND` + `createChooser` opens the share sheet.
- `rememberSaveable` keeps the star rating when the phone rotates.

## Dependency added

```kotlin
implementation(libs.androidx.navigation.compose)
```
(version in `gradle/libs.versions.toml`)
