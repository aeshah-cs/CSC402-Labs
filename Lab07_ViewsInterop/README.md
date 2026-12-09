# Lab 7 – Views, Fragments and Single-Activity Apps

Week 7: Views/Fragments Interoperability & Single-Activity Architecture.

One Activity with a bottom bar and three tabs that compare the old View system with Compose and show how they work together.

| Tab | Composable | What it shows |
|---|---|---|
| 1. Compose | `ComposeOnlyScreen` | A normal Compose counter, for comparison |
| 2. View in Compose | `ViewInComposeScreen` | `AndroidView` hosting a `CalendarView` and a `TextView` |
| 3. Fragment | `FragmentScreen` | `AndroidFragment<NotesFragment>()` hosting a Fragment with an XML layout |

## What it practises

- **Single-Activity architecture:** `MainActivity` is the only Activity. The tabs change the composable inside it, not the Activity.
- **`AndroidView`:** `factory` creates the View once, and `update` runs again whenever the Compose state it reads changes.
- **Data both ways:** the CalendarView's listener writes Compose state (View → Compose), and the TextView is updated from that state (Compose → View).
- **Fragments inside Compose:** `MainActivity` extends `FragmentActivity` so it has a FragmentManager. `NotesFragment` uses `Fragment(R.layout.fragment_notes)` and `findViewById`, the "imperative" style where the code changes the views itself.

## Dependency added

```kotlin
implementation(libs.androidx.fragment.compose)
```
