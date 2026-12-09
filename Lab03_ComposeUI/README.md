# Lab 3 – Compose UI Fundamentals: Layouts and Modifiers

Week 3: Android Architecture Stack and Compose UI Fundamentals.

A student profile screen that uses the building blocks from Lecture 3 and the modifier reference sheets.

## What it practises

| Idea from the lecture | Where |
|---|---|
| `@Composable` functions that return nothing and just describe UI | every function in `ProfileScreen.kt` |
| `Column`, `Row`, `Box` with arrangement and alignment | `ProfileScreen`, `ProfileHeader`, `StatBox` |
| Modifier chains (`size`, `clip`, `background`, `padding`) | avatar in `ProfileHeader` |
| Modifier **order** changes the result | `ModifierOrderDemo` – same modifiers, two orders |
| `Modifier.weight()` splitting space | `StatsRow` (1:1:1) and `WeightDemo` (1:2) |
| Material 3 components | `Card`, `AssistChip`, `Button`, `OutlinedButton` |
| `modifier: Modifier = Modifier` as a parameter | every reusable composable |
| `@Preview` | `ProfileScreenPreview` |

## Run it

Open `Lab03_ComposeUI` in Android Studio and press **Run**, or open `ProfileScreen.kt` in Split view to see the preview.
