package com.example.notesapplication.presentation.notes

import com.example.notesapplication.domain.model.Note
import com.example.notesapplication.domain.utils.NoteOrder
import com.example.notesapplication.domain.utils.OrderType

data class NotesState(
    val notes : List<Note> = emptyList(),
    val noteOrder: NoteOrder = NoteOrder.Date(OrderType.Descending),
    val isOrderSectionVisible : Boolean = false
    )
