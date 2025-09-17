package com.example.noteapp.ui

import androidx.lifecycle.*
import com.example.noteapp.data.Note
import com.example.noteapp.data.NoteDao
import kotlinx.coroutines.launch

class NotesViewModel(private val dao: NoteDao) : ViewModel() {
    val notes: LiveData<List<Note>> = dao.getAllNotes()

    fun insert(note: Note) = viewModelScope.launch { dao.insert(note) }
    fun update(note: Note) = viewModelScope.launch { dao.update(note) }
    fun delete(note: Note) = viewModelScope.launch { dao.delete(note) }
}

class NotesViewModelFactory(private val dao: NoteDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return NotesViewModel(dao) as T
    }
}
