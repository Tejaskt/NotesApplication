package com.example.notesapplication.data.repository

import com.example.notesapplication.data.data_source.NoteDao
import com.example.notesapplication.domain.model.Note
import com.example.notesapplication.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow


/*
* Here is the Implementation of the domain Layer Repository.
*   1) First Implement the Interface
*   2) provide the Dao object in Constructor.
*   3) define the body of the abstract methods of interface.
* */

class NoteRepositoryImpl (
    private val dao: NoteDao
): NoteRepository {

    override fun getNotes(): Flow<List<Note>> {
        return dao.getNotes()
    }

    override suspend fun getNotesById(id: Int): Note? {
        return dao.getNotesById(id)
    }

    override suspend fun insertNote(note: Note) {
        dao.insertNote(note)
    }

    override suspend fun deleteNote(note: Note) {
        dao.deleteNote(note)
    }
}