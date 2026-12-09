package com.example.viewsinterop

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.FragmentActivity
import com.example.viewsinterop.ui.theme.ViewsInteropTheme

// One Activity for the whole app (single-Activity architecture).
// It is a FragmentActivity (a ComponentActivity that can also host
// Fragments), so the Compose UI can show a classic Fragment inside it.
class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ViewsInteropTheme {
                InteropApp()
            }
        }
    }
}
