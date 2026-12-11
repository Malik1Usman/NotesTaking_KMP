package com.example.smartnotes.core.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartnotes.data.model.Note

@Composable
fun NotesGrid(
    notes: List<Note>,
    highlight: String = "",
    onNoteClick: (Note) -> Unit,
    onFavoriteClick: (Note) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        notes.chunked(2).forEach { rowNotes ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowNotes.forEach { note ->
                    Box(modifier = Modifier.weight(1f)) {
                        NoteCard(
                            note = note,
                            onClick = { onNoteClick(note) },
                            onFavoriteClick = { onFavoriteClick(note) }
                        )
                    }
                }
                if (rowNotes.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
