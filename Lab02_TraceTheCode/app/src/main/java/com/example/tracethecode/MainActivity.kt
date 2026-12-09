package com.example.tracethecode

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tracethecode.ui.theme.TraceTheCodeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TraceTheCodeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SnippetList(
                        snippets = allSnippets,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SnippetList(snippets: List<Snippet>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Trace the Code", style = MaterialTheme.typography.headlineMedium)
        }
        items(snippets) { snippet ->
            SnippetCard(snippet)
        }
    }
}

@Composable
fun SnippetCard(snippet: Snippet) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            Text(snippet.title, style = MaterialTheme.typography.titleMedium)
            Text(
                snippet.code,
                fontFamily = FontFamily.Monospace,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            HorizontalDivider()
            Text("Output:", style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(top = 8.dp))
            snippet.run().forEach { line ->
                Text(line, fontFamily = FontFamily.Monospace)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SnippetListPreview() {
    TraceTheCodeTheme {
        SnippetList(allSnippets)
    }
}
