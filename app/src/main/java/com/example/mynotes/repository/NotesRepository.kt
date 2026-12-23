package com.example.mynotes.repository

import com.example.mynotes.roomdatabase.Note
import com.example.mynotes.roomdatabase.NoteDao
import kotlinx.coroutines.flow.Flow

class NotesRepository(private val dao: NoteDao) {
// this repository collects data from everywhere and pass it to viewmodel
    // like from database and api and then pass it to viewmodel

    // Flow is a stream of data that can be collected asynchronously,
    // and it emits new data every time changes happens in database or api
    // suspend function used because dao operations are in suspend function
    // and suspend function only take suspend function
    val notes : Flow<List<Note>> = dao.getAllNotes()

    // suspend function used because dao operations are in suspend function
    // and suspend function only take suspend function
    suspend fun getNoteById(id: Int) = dao.getNoteById(id)

    // you can write like this
    suspend fun save(note: Note)  {
        dao.insertNote(note)
        // if we would get data from api and want to save in database we would write like this

//        val notes = api.getNotes()
//        dao.insertNote(notes)
    }
    // or you can write like this
    suspend fun delete(note: Note) = dao.deleteNote(note)

    suspend fun update(note: Note) = dao.updateNote(note)


}

