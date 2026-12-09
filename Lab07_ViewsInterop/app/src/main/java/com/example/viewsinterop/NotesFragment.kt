package com.example.viewsinterop

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

// The "old" way: a Fragment with an XML layout and findViewById.
// The layout is inflated for us because it is passed to the constructor.
class NotesFragment : Fragment(R.layout.fragment_notes) {

    private val notes = mutableListOf<String>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val input = view.findViewById<EditText>(R.id.noteInput)
        val addButton = view.findViewById<Button>(R.id.addNoteButton)
        val list = view.findViewById<TextView>(R.id.notesText)

        addButton.setOnClickListener {
            val text = input.text.toString().trim()
            if (text.isNotEmpty()) {
                notes.add(text)
                input.text.clear()
                // In the View system we change the view ourselves
                list.text = notes.joinToString("\n") { "• $it" }
            }
        }
    }
}
