package com.example.notesapplication.domain.use_case

import com.example.notesapplication.domain.model.Note
import com.example.notesapplication.domain.repository.NoteRepository

class GetNote(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(id : Int) : Note? {
        return repository.getNotesById(id)
    }
}
