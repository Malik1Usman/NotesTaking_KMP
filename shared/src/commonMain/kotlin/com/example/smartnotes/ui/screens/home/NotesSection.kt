package com.example.smartnotes.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.components.NotesGrid
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.core.theme.AppTypography
import com.example.smartnotes.data.model.Note

@Composable
fun NotesSection(
    title: String,
    notes: List<Note>,
    onNoteClick: (Note) -> Unit,
    onFavoriteClick: (Note) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = title, style = AppTypography.SectionTitle)
            Text(
                text = "${notes.size}",
                style = AppTypography.Small.copy(color = AppColors.TextMuted)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (notes.isEmpty()) {
            Text(text = "No notes found", style = AppTypography.Body)
        } else {
            NotesGrid(
                notes = notes,
                onNoteClick = onNoteClick,
                onFavoriteClick = onFavoriteClick
            )
        }
    }
}
