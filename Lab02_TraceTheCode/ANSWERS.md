# Lab 2 – Trace the Code (answers)

Class starter from Week 2 (Kotlin Fundamentals). The snippets are in `app/src/main/java/com/example/tracethecode/Snippets.kt`, the app shows each one with its real output, and `SnippetsTest.kt` checks the outputs below.

## Snippet A – Will this even compile?

**A1.** No. `course` is declared with `val`, so `course = "CSC 403"` fails with *Val cannot be reassigned*. `week += 1` is fine because `week` is a `var`.

**A2.** `val` is read-only after it's set once. `var` can be changed later.

**A3.** Change the variable: `var course = "CSC 402"`. The line that reassigns it stays the same. Output after the fix:

```
CSC 403, week 4
```

**A4.** Type inference. `3` is an `Int` literal, so the compiler gives `week` the type `Int`.

## Snippet B – Predict the exact output

```
95 -> A
83 -> B
70 -> C
42 -> F
```

`when` with no subject checks the branches top to bottom and stops at the first true one. That's why 95 gets A and not B.

## Snippet C – Including any crash

```
2
null
-1
50
```

The fifth line throws a `NullPointerException`, so the program stops after four lines.

**C1.** `String?` means the value can be a String **or null**. A plain `String` can never be null.

**C2.** `?.` calls the method only if the value isn't null, and gives null otherwise. `?:` (Elvis) gives a fallback value when the left side is null.

**C3.** `!!` tells the compiler "trust me, this isn't null." If it is null, the line with `!!` throws at runtime, so that line pays the price.

**C4.** Line 4 uses `input!!`, and `input` is `"42"`, so it works (42 + 8 = 50). Line 5 uses `missing!!`, and `missing` is null, so it crashes.

## Snippet D – Connect it to a real app

```
'12' -> 12.0
'3.5' -> 3.5
'abc' -> not a number
'' -> not a number
```

**D1.** `raw.toDouble()` throws a `NumberFormatException` on `"abc"`, and the app crashes.

**D2.** `toDoubleOrNull()`. On a real phone users type anything, so the app should show a message instead of crashing.

**D3.** Data from a network/API response (missing fields), or an Intent extra that wasn't sent.

## Differences I noticed (Kotlin vs Java)

| # | What Kotlin did | How I would have written it before | Why it matters |
|---|---|---|---|
| 1 | `val` / `var` with no type written | `final int week = 3;` | Less code, and the compiler still knows the type |
| 2 | `String?` and `?.` / `?:` | `if (x != null) ...` checks everywhere | Null mistakes are caught at compile time |
| 3 | `when` as an expression | `switch` with `break` | Returns a value directly, no fall-through bugs |
| 4 | String templates `"$s -> ${grade(s)}"` | `s + " -> " + grade(s)` | Easier to read |
