package com.example.mynotes.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mynotes.repository.NotesRepository
import com.example.mynotes.roomdatabase.Note
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotesViewModel(private val repository: NotesRepository): ViewModel() {
    //here we convert Flow data into state flow
    //StateFlow holds the current state and data and emits when that state changes.
    // Compose collects it, and when the collected state changes, Compose recomposes the affected UI.

    // compose observe this using collectAsState() and recompose
    // compose always need state change to recompose otherwise it will not update the ui
    val notes : StateFlow<List<Note>> = repository.notes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addNote(title: String, content: String) = viewModelScope.launch {
        repository.save(Note(title = title, content = content))
    }

    fun deleteNote(note: Note) = viewModelScope.launch {
        repository.delete(note)
    }

     suspend fun getNoteById(id: Int) = repository.getNoteById(id)

    fun updateNote(note: Note) = viewModelScope.launch {
        repository.update(note)
    }

}