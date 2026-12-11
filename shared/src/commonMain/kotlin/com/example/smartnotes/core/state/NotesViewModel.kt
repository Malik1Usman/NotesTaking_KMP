package com.example.smartnotes.core.state

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.smartnotes.core.data.local.NoteData
import com.example.smartnotes.core.data.model.AppSettings
import com.example.smartnotes.core.data.model.NoteCategory
import com.example.smartnotes.core.data.model.SortOrder
import com.example.smartnotes.core.data.model.ThemeMode
import com.example.smartnotes.data.model.Note

class NotesViewModel : ViewModel() {
    private val notes = mutableStateListOf<Note>().apply {
        addAll(NoteData.seed)
    }

    var settings by mutableStateOf(AppSettings())
        private set

    var selectedNoteId by mutableStateOf<Int?>(null)
        private set

    var editingNoteId by mutableStateOf<Int?>(null)
        private set

    private val _recentSearches = mutableStateListOf("Design Sprint", "Kyoto", "Widgets")
    val recentSearches: List<String> get() = _recentSearches

    val pinnedNotes: List<Note>
        get() = sort(notes.filter { it.isPinned && !it.isArchived })

    val otherNotes: List<Note>
        get() = sort(notes.filter { !it.isPinned && !it.isArchived })

    val favoriteNotes: List<Note>
        get() = sort(notes.filter { it.isFavorite && !it.isArchived })

    val archivedNotes: List<Note>
        get() = sort(notes.filter { it.isArchived })

    val selectedNote: Note?
        get() = notes.find { it.id == selectedNoteId }

    val editingNote: Note?
        get() = notes.find { it.id == editingNoteId }

    fun selectNote(id: Int) {
        selectedNoteId = id
    }

    fun startNewNote() {
        editingNoteId = null
    }

    fun startEditing(id: Int) {
        editingNoteId = id
    }

    fun toggleFavorite(id: Int) {
        val index = notes.indexOfFirst { it.id == id }
        if (index != -1) {
            val note = notes[index]
            notes[index] = note.copy(isFavorite = !note.isFavorite)
        }
    }

    fun togglePin(id: Int) {
        val index = notes.indexOfFirst { it.id == id }
        if (index != -1) {
            val note = notes[index]
            notes[index] = note.copy(isPinned = !note.isPinned)
        }
    }

    fun archive(id: Int) {
        val index = notes.indexOfFirst { it.id == id }
        if (index != -1) {
            val note = notes[index]
            notes[index] = note.copy(isArchived = true, isPinned = false)
        }
    }

    fun restore(id: Int) {
        val index = notes.indexOfFirst { it.id == id }
        if (index != -1) {
            val note = notes[index]
            notes[index] = note.copy(isArchived = false)
        }
    }

    fun deletePermanently(id: Int) {
        notes.removeAll { it.id == id }
    }

    fun saveNote(
        category: NoteCategory,
        title: String,
        body: String,
        colorIndex: Int,
        isPinned: Boolean,
        isFavorite: Boolean
    ) {
        val editingId = editingNoteId
        if (editingId != null) {
            val index = notes.indexOfFirst { it.id == editingId }
            if (index != -1) {
                val old = notes[index]
                notes[index] = old.copy(
                    category = category,
                    title = title,
                    body = body,
                    colorIndex = colorIndex,
                    isPinned = isPinned,
                    isFavorite = isFavorite,
                    date = "Today"
                )
            }
        } else {
            val newId = (notes.maxOfOrNull { it.id } ?: 0) + 1
            val newNote = Note(
                id = newId,
                category = category,
                title = title,
                body = body,
                date = "Today",
                createdDate = "Today",
                colorIndex = colorIndex,
                isPinned = isPinned,
                isFavorite = isFavorite
            )
            notes.add(0, newNote)
        }
        editingNoteId = null
    }

    fun search(query: String): List<Note> {
        if (query.isBlank()) return emptyList()
        val q = query.lowercase()
        return notes.filter { !it.isArchived && (it.title.lowercase().contains(q) || it.body.lowercase().contains(q) || it.category.label.lowercase().contains(q)) }
    }

    fun addRecentSearch(query: String) {
        val trimmed = query.trim()
        if (trimmed.isNotEmpty() && !_recentSearches.contains(trimmed)) {
            _recentSearches.add(0, trimmed)
        }
    }

    fun removeRecentSearch(query: String) {
        _recentSearches.remove(query)
    }

    fun clearRecentSearches() {
        _recentSearches.clear()
    }

    fun setThemeMode(mode: ThemeMode) {
        settings = settings.copy(themeMode = mode)
    }

    fun setDefaultColor(index: Int) {
        settings = settings.copy(defaultColorIndex = index)
    }

    fun setSortOrder(order: SortOrder) {
        settings = settings.copy(sortOrder = order)
    }

    fun setDailyReminder(enabled: Boolean) {
        settings = settings.copy(dailyReminder = enabled)
    }

    private fun sort(list: List<Note>): List<Note> {
        return when (settings.sortOrder) {
            SortOrder.Date -> list.sortedByDescending { it.id }
            SortOrder.Title -> list.sortedBy { it.title }
            SortOrder.Category -> list.sortedBy { it.category.name }
        }
    }
}
