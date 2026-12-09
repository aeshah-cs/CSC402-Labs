# Lab 1 – Environment Setup and First App

Week 1: Mobile Application Trends, Android OS Overview & Environment Setup.

Goal of the lab: install Android Studio, create a project from the **Empty Activity** template, and run it on an emulator to check the whole toolchain works.

## What's in the project

- Project name: `HelloAndroid`, package `com.example.helloandroid`
- Kotlin + Jetpack Compose, build files in Kotlin DSL
- `MainActivity.kt` calls `setContent { }` and shows the `Greeting` composable
- `GreetingPreview` renders the same composable in the Preview pane without an emulator

## Run it

1. Open the `Lab01_HelloAndroid` folder in Android Studio and wait for Gradle sync.
2. Pick an emulator and press **Run**.
3. The screen shows **Hello Android!**
