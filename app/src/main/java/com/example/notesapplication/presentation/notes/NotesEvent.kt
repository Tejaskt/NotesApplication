package com.example.notesapplication.presentation.notes

import com.example.notesapplication.domain.model.Note
import com.example.notesapplication.domain.utils.NoteOrder

sealed class NotesEvent {

    data class Order(val noteOrder: NoteOrder) : NotesEvent()
    data class DeleteNote(val note: Note) : NotesEvent()
    object RestoreNote : NotesEvent()
    object ToggleOrderSection : NotesEvent()
}