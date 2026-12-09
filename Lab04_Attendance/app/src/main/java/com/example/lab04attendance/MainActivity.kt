package com.example.lab04attendance

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// =====================================================================
//  CSC 402 - Lecture 4 - the attendance example, complete and runnable
//
//  Read the file top to bottom. It is in the same order as the lecture:
//    1. the state        2. the screen       3. the previews
//    4. the Route        5. the Activity
//
//  To run it: create a new project (Empty Activity, Kotlin, Compose,
//  minimum SDK 26), open MainActivity.kt, keep its first `package` line,
//  and replace everything below that line with everything below the
//  `package` line here.
// =====================================================================


// ---------------------------------------------------------------------
//  1. THE STATE                                        Lecture slide 18
// ---------------------------------------------------------------------
//  Everything this screen shows, in one object.
//  Every field is a `val`  -> the object is never edited, only replaced.
//  Every field has a default -> AttendanceUiState() is a valid state,
//                               which is what makes the previews work.

data class AttendanceUiState(
    val sessionTitle: String = "",
    val checkedInCount: Int = 0,
    val isCheckedIn: Boolean = false
)


// ---------------------------------------------------------------------
//  2. THE SCREEN                               Lecture slides 17 and 19
// ---------------------------------------------------------------------
//  Stateless: it holds nothing of its own.            Lecture slide 21
//    - data comes IN  as `uiState`
//    - the user action goes OUT as `onCheckIn`
//    - `modifier` is last, with a default
//
//  Notice what is NOT in this function: no `remember`, no database,
//  and no decision about what checking in means.

@Composable
fun AttendanceScreen(
    uiState: AttendanceUiState,
    onCheckIn: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = uiState.sessionTitle,
            style = MaterialTheme.typography.headlineSmall
        )

        Text(text = "Checked in: ${uiState.checkedInCount}")

        Button(
            onClick = onCheckIn,                 // just forwards the lambda
            enabled = !uiState.isCheckedIn       // read straight from the state
        ) {
            Text(if (uiState.isCheckedIn) "Checked in" else "Check in")
        }
    }
}


// ---------------------------------------------------------------------
//  3. THE PREVIEWS                                     Lecture slide 20
// ---------------------------------------------------------------------
//  These work because the screen takes its data as parameters, so we can
//  hand it made-up data. `onCheckIn = {}` means "do nothing" - a preview
//  never taps anything.
//
//  Open the Split or Design view to see them. No emulator needed.

@Preview(showBackground = true, name = "Not checked in yet")
@Composable
private fun AttendanceScreenPreview() {
    MaterialTheme {
        Surface {
            AttendanceScreen(
                uiState = AttendanceUiState(
                    sessionTitle = "CSC 402 - Week 4",
                    checkedInCount = 12,
                    isCheckedIn = false
                ),
                onCheckIn = {}
            )
        }
    }
}

@Preview(showBackground = true, name = "Already checked in")
@Composable
private fun AttendanceScreenCheckedInPreview() {
    MaterialTheme {
        Surface {
            AttendanceScreen(
                uiState = AttendanceUiState(
                    sessionTitle = "CSC 402 - Week 4",
                    checkedInCount = 13,
                    isCheckedIn = true
                ),
                onCheckIn = {}
            )
        }
    }
}


// ---------------------------------------------------------------------
//  4. THE ROUTE - the owner                    Lecture slides 22 and 35
// ---------------------------------------------------------------------
//  This is where the state lives and where the decision is made.
//  Two lines carry the whole lecture:
//
//      uiState = uiState     <- STATE FLOWS DOWN
//      onCheckIn = { ... }   <- EVENTS FLOW UP        Lecture slide 25
//
//  `remember` and `mutableStateOf` are a Week 6 topic. For now: they let
//  this function hold a value that Compose watches.

@Composable
fun AttendanceRoute() {
    var uiState by remember {
        mutableStateOf(
            AttendanceUiState(
                sessionTitle = "CSC 402 - Week 4",
                checkedInCount = 12
            )
        )
    }

    AttendanceScreen(
        uiState = uiState,
        onCheckIn = {
            uiState = uiState.copy(                          // a NEW object
                checkedInCount = uiState.checkedInCount + 1,
                isCheckedIn = true
            )
        }
    )
}


// ---------------------------------------------------------------------
//  5. THE ACTIVITY                              Lecture slides 9 and 10
// ---------------------------------------------------------------------
//  Android opens this. `onCreate` runs once; `setContent` hands the
//  window to Compose and is called exactly once.
//
//  In the manifest this class has the MAIN action and the LAUNCHER
//  category - that is what makes the app icon appear. Lecture slides 11-12

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    AttendanceRoute()
                }
            }
        }
    }
}


// =====================================================================
//  EXPERIMENT - break it on purpose                    Lecture slide 37
// =====================================================================
//  In AttendanceRoute, replace the whole onCheckIn block with the one
//  below, run the app, and tap the button.
//
//  What you will see: nothing. The count stays at 12 and the button
//  stays enabled - even though the tap definitely arrived and the
//  expression was definitely evaluated.
//
//  Why: nothing was assigned, so Compose never saw a new value and had
//  no reason to run the screen again. The result was thrown away.
//
//      onCheckIn = {
//          uiState.checkedInCount + 1    // calculated, then discarded
//      }
//
//  Put the copy() version back afterwards.
// =====================================================================
