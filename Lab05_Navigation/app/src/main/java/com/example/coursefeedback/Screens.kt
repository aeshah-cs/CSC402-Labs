package com.example.coursefeedback

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.coursefeedback.ui.theme.CourseFeedbackTheme

// ---------- Home ----------

@Composable
fun HomeScreen(
    onRateClick: (String) -> Unit,
    onNewsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Course Feedback", style = MaterialTheme.typography.headlineMedium)

        // Navigation inside the app (Navigation Compose)
        Button(onClick = { onRateClick("CSC 402") }, modifier = Modifier.fillMaxWidth()) {
            Text("Rate CSC 402")
        }
        Button(onClick = { onNewsClick() }, modifier = Modifier.fillMaxWidth()) {
            Text("Campus News")
        }

        Text(
            "Leave the app (implicit Intents)",
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(top = 16.dp)
        )

        // Implicit Intent: Android picks the app that can open a web link.
        OutlinedButton(
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.iau.edu.sa"))
                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Open IAU website") }

        // Implicit Intent with the share sheet.
        OutlinedButton(
            onClick = {
                val send = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "I'm giving feedback on CSC 402 in the Course Feedback app")
                }
                context.startActivity(Intent.createChooser(send, "Share with"))
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Share") }
    }
}

// ---------- Rate a course (gets the course code as a nav argument) ----------

data class RatingUiState(
    val code: String = "",
    val stars: Int = 0
)

@Composable
fun CourseRatingRoute(code: String, onBack: () -> Unit) {
    // rememberSaveable keeps the rating when the phone rotates
    var stars by rememberSaveable { mutableIntStateOf(0) }

    CourseRatingScreen(
        uiState = RatingUiState(code = code, stars = stars),
        onStarClick = { stars = it },
        onResetClick = { stars = 0 },
        onBack = onBack
    )
}

@Composable
fun CourseRatingScreen(
    uiState: RatingUiState,
    onStarClick: (Int) -> Unit,
    onResetClick: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("← Back") }
        Text("Rate ${uiState.code}", style = MaterialTheme.typography.headlineSmall)

        StarRating(stars = uiState.stars, onStarClick = onStarClick)

        Text(
            if (uiState.stars == 0) "Tap a star" else "You gave ${uiState.stars} stars"
        )
        OutlinedButton(onClick = onResetClick) { Text("Reset") }
    }
}

@Composable
fun StarRating(stars: Int, onStarClick: (Int) -> Unit, modifier: Modifier = Modifier) {
    Row(modifier) {
        for (i in 1..5) {
            TextButton(onClick = { onStarClick(i) }) {
                Text(if (i <= stars) "★" else "☆", style = MaterialTheme.typography.headlineMedium)
            }
        }
    }
}

// ---------- Campus news ----------

private val news = listOf(
    "Library opens until midnight during finals",
    "Career fair next Tuesday in the main hall",
    "New study rooms in Building 12"
)

@Composable
fun CampusNewsScreen(onBack: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("← Back") }
        Text("Campus News", style = MaterialTheme.typography.headlineSmall)
        news.forEach { item ->
            Card(Modifier.fillMaxWidth()) {
                Text(item, Modifier.padding(16.dp))
            }
        }
    }
}

// ---------- Previews ----------

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    CourseFeedbackTheme { HomeScreen(onRateClick = {}, onNewsClick = {}) }
}

@Preview(showBackground = true)
@Composable
fun CourseRatingScreenPreview() {
    CourseFeedbackTheme {
        CourseRatingScreen(
            uiState = RatingUiState(code = "CSC 402", stars = 4),
            onStarClick = {}, onResetClick = {}, onBack = {}
        )
    }
}
