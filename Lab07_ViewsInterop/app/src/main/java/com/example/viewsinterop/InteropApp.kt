package com.example.viewsinterop

import android.widget.CalendarView
import android.widget.TextView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.compose.AndroidFragment
import com.example.viewsinterop.ui.theme.ViewsInteropTheme

private val tabs = listOf("Compose", "View in Compose", "Fragment")

// The three "screens" are just composables. The Activity never changes;
// only the content inside it does.
@Composable
fun InteropApp() {
    var selected by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, label ->
                    NavigationBarItem(
                        selected = selected == index,
                        onClick = { selected = index },
                        icon = { Text("${index + 1}") },
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding).padding(16.dp)
        when (selected) {
            0 -> ComposeOnlyScreen(modifier)
            1 -> ViewInComposeScreen(modifier)
            else -> FragmentScreen(modifier)
        }
    }
}

// 1) Plain Compose, for comparison.
@Composable
fun ComposeOnlyScreen(modifier: Modifier = Modifier) {
    var count by rememberSaveable { mutableIntStateOf(0) }
    Column(modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Pure Compose", style = MaterialTheme.typography.headlineSmall)
        Text("Button tapped $count times")
        Button(onClick = { count++ }) { Text("Tap") }
    }
}

// 2) Old Android Views shown inside Compose with AndroidView.
//    - factory runs once and creates the View
//    - update runs every time the Compose state it reads changes
@Composable
fun ViewInComposeScreen(modifier: Modifier = Modifier) {
    var pickedDate by rememberSaveable { mutableStateOf("No date picked yet") }

    Column(modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Android Views inside Compose", style = MaterialTheme.typography.headlineSmall)

        // View -> Compose: the CalendarView's listener writes Compose state
        AndroidView(
            factory = { context ->
                CalendarView(context).apply {
                    setOnDateChangeListener { _, year, month, day ->
                        pickedDate = "Exam on $day/${month + 1}/$year"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        // Compose -> View: a classic TextView updated from Compose state
        AndroidView(
            factory = { context -> TextView(context).apply { textSize = 18f } },
            update = { textView -> textView.text = pickedDate }
        )
    }
}

// 3) A classic Fragment (XML layout) hosted inside Compose.
@Composable
fun FragmentScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("A Fragment inside Compose", style = MaterialTheme.typography.headlineSmall)
        AndroidFragment<NotesFragment>(modifier = Modifier.fillMaxSize())
    }
}

@Preview(showBackground = true)
@Composable
fun ComposeOnlyScreenPreview() {
    ViewsInteropTheme { ComposeOnlyScreen() }
}
