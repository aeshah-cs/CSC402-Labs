package com.example.composeuibasics

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composeuibasics.ui.theme.ComposeUIBasicsTheme

// The whole screen: a Column that stacks the sections from top to bottom.
@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ProfileHeader(name = "Aeshah Almaghrabi", major = "Computer Science · IAU")
        StatsRow()
        CoursesCard(courses = listOf("CSC 402", "CIS 307", "MATH 211"))
        ModifierOrderDemo()
        WeightDemo()
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { }) { Text("Edit profile") }
            OutlinedButton(onClick = { }) { Text("Share") }
        }
    }
}

// Row + Box: the avatar is a Box with a circle clip, the text sits next to it.
@Composable
fun ProfileHeader(name: String, major: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = name.first().toString(),
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.headlineMedium
            )
        }
        Spacer(Modifier.size(12.dp))
        Column {
            Text(name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(major, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

// Three equal boxes using weight(1f) so they share the width.
@Composable
fun StatsRow(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        StatBox("Courses", "6", Modifier.weight(1f))
        StatBox("Labs", "9", Modifier.weight(1f))
        StatBox("Projects", "2", Modifier.weight(1f))
    }
}

@Composable
fun StatBox(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, style = MaterialTheme.typography.titleLarge)
        Text(label, style = MaterialTheme.typography.labelMedium)
    }
}

// Material 3 Card with chips inside.
@Composable
fun CoursesCard(courses: List<String>, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text("This term", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                courses.forEach { course ->
                    AssistChip(onClick = { }, label = { Text(course) })
                }
            }
        }
    }
}

// Same three modifiers in a different order give a different result:
// padding before background = space OUTSIDE the color,
// padding after background = space INSIDE the color.
@Composable
fun ModifierOrderDemo(modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Modifier order", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                "padding → background",
                modifier = Modifier
                    .border(1.dp, Color.Gray)
                    .padding(12.dp)
                    .background(Color(0xFFFFE082))
            )
            Text(
                "background → padding",
                modifier = Modifier
                    .border(1.dp, Color.Gray)
                    .background(Color(0xFFFFE082))
                    .padding(12.dp)
            )
        }
    }
}

// weight splits the leftover space by ratio: 1 : 2.
@Composable
fun WeightDemo(modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("weight(1f) vs weight(2f)", style = MaterialTheme.typography.titleMedium)
        Row(Modifier.fillMaxWidth().height(40.dp)) {
            Box(
                Modifier.weight(1f).fillMaxSize().background(Color(0xFF90CAF9)),
                contentAlignment = Alignment.Center
            ) { Text("1") }
            Box(
                Modifier.weight(2f).fillMaxSize().background(Color(0xFFA5D6A7)),
                contentAlignment = Alignment.Center
            ) { Text("2") }
        }
    }
}

@Preview(showBackground = true, heightDp = 900)
@Composable
fun ProfileScreenPreview() {
    ComposeUIBasicsTheme {
        ProfileScreen()
    }
}
