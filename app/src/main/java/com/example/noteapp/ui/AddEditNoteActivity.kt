package com.example.noteapp.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.noteapp.data.Note
import com.example.noteapp.data.NoteDatabase
import com.example.noteapp.databinding.ActivityAddEditNoteBinding
import kotlinx.coroutines.launch

class AddEditNoteActivity : ComponentActivity() {
    private lateinit var binding: ActivityAddEditNoteBinding
    private lateinit var viewModel: NotesViewModel
    private var noteId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val dao = NoteDatabase.getDatabase(this).noteDao()
        viewModel = ViewModelProvider(this, NotesViewModelFactory(dao))[NotesViewModel::class.java]

        noteId = intent.getIntExtra("noteId", -1).takeIf { it != -1 }
        val noteTitle = intent.getStringExtra("noteTitle")
        val noteContent = intent.getStringExtra("noteContent")

        binding.titleInput.setText(noteTitle)
        binding.contentInput.setText(noteContent)

        binding.saveButton.setOnClickListener {
            val title = binding.titleInput.text.toString()
            val content = binding.contentInput.text.toString()

            lifecycleScope.launch {
                if (noteId != null) {
                    viewModel.update(Note(noteId!!, title, content))
                } else {
                    viewModel.insert(Note(title = title, content = content))
                }
                finish()
            }
        }
    }
}
