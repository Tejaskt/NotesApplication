package com.example.notesapplication.domain.utils

sealed class OrderType {
    object Ascending : OrderType()
    object Descending : OrderType()
}