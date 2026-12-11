package com.example.smartnotes.data.model

import com.example.smartnotes.core.data.model.NoteCategory

data class Note(
    val id: Int,
    val category: NoteCategory,
    val title: String,
    val body: String,
    val date: String,
    val createdDate: String = "Dec 1",
    val colorIndex: Int = 0,
    val isFavorite: Boolean = false,
    val isPinned: Boolean = false,
    val isArchived: Boolean = false
)
