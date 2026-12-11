package com.example.smartnotes.core.data.local

import com.example.smartnotes.core.data.model.NoteCategory
import com.example.smartnotes.data.model.Note

object NoteData {
    val seed = listOf(
        Note(
            id = 1,
            category = NoteCategory.Work,
            title = "Q4 Design Sprint",
            body = "Finalize onboarding checklist and sync mobile widget metrics",
            date = "Dec 5",
            createdDate = "Dec 1",
            colorIndex = 0,
            isFavorite = true,
            isPinned = true
        ),
        Note(
            id = 2,
            category = NoteCategory.Personal,
            title = "Morning Routine",
            body = "15m sunlight walk, espresso, and 3 top priorities before work starts",
            date = "Dec 5",
            createdDate = "Dec 2",
            colorIndex = 1,
            isFavorite = false,
            isPinned = true
        ),
        Note(
            id = 3,
            category = NoteCategory.Ideas,
            title = "Audio Capture Flow",
            body = "Quick voice-to-note widget from lock screen with automatic transcription",
            date = "Dec 4",
            createdDate = "Dec 2",
            colorIndex = 2,
            isFavorite = true
        ),
        Note(
            id = 4,
            category = NoteCategory.Study,
            title = "Cognitive Load Notes",
            body = "Chunking reduces working memory friction when learning new interfaces",
            date = "Dec 4",
            createdDate = "Dec 3",
            colorIndex = 3,
            isFavorite = false
        ),
        Note(
            id = 5,
            category = NoteCategory.Work,
            title = "Design System Tokens",
            body = "Audit light and dark surface contrast ratios across mobile card components",
            date = "Dec 2",
            createdDate = "Nov 28",
            colorIndex = 4,
            isFavorite = true
        ),
        Note(
            id = 6,
            category = NoteCategory.Personal,
            title = "Kyoto Trip Packing",
            body = "Compact mirrorless camera, rain shell, JR Pass confirmation, and power adapter",
            date = "Nov 30",
            createdDate = "Nov 25",
            colorIndex = 0,
            isFavorite = false,
            isArchived = true
        )
    )

    val pinnedNotes = seed.filter { it.isPinned && !it.isArchived }
    val allNotes = seed.filter { !it.isPinned && !it.isArchived }
}
