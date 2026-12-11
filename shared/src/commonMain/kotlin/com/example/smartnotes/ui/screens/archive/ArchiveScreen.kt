package com.example.smartnotes.ui.screens.archive

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.components.AppIcons
import com.example.smartnotes.core.components.BottomNavigationBar
import com.example.smartnotes.core.components.EmptyState
import com.example.smartnotes.core.components.ScreenHeader
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.core.theme.AppTypography
import com.example.smartnotes.core.util.parseMarkup
import com.example.smartnotes.data.model.Note

@Composable
fun ArchiveScreen(
    notes: List<Note>,
    onRestore: (Note) -> Unit,
    onDelete: (Note) -> Unit,
    onTabSelected: (Int) -> Unit
) {
    var deleteTarget by remember { mutableStateOf<Note?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
            .statusBarsPadding()
    ) {

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            item {
                ScreenHeader(
                    title = "Archive",
                    subtitle = "${notes.size} archived notes"
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(AppColors.PrimarySoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = AppIcons.Archive,
                            contentDescription = null,
                            tint = AppColors.Primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            if (notes.isEmpty()) {
                item {
                    EmptyState(
                        title = "Archive is empty",
                        message = "Notes you archive will show up here."
                    )
                }
            }

            items(notes, key = { it.id }) { note ->
                ArchivedNoteCard(
                    note = note,
                    onRestore = { onRestore(note) },
                    onDelete = { deleteTarget = note }
                )
            }
        }

        BottomNavigationBar(
            selectedIndex = 2,
            onSelected = onTabSelected
        )
    }

    deleteTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text("Delete note?") },
            text = { Text("\"${target.title}\" will be permanently deleted. This can't be undone.") },
            confirmButton = {
                TextButton(onClick = {
                    onDelete(target)
                    deleteTarget = null
                }) {
                    Text("Delete", color = AppColors.Danger)
                }
            },
            dismissButton = {
                TextButton(onClick = { deleteTarget = null }) {
                    Text("Cancel", color = AppColors.TextSecondary)
                }
            }
        )
    }
}

@Composable
private fun ArchivedNoteCard(
    note: Note,
    onRestore: () -> Unit,
    onDelete: () -> Unit
) {
    val shape = RoundedCornerShape(20.dp)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(3.dp, shape)
            .clip(shape)
            .background(AppColors.Surface)
            .border(BorderStroke(1.dp, AppColors.Border), shape)
            .padding(17.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(note.category.color)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = note.category.label,
                style = AppTypography.Category,
                modifier = Modifier.weight(1f)
            )
            Text(text = note.date, style = AppTypography.Date)
        }

        Spacer(Modifier.height(8.dp))

        Text(text = note.title, style = AppTypography.NoteTitle, maxLines = 2, overflow = TextOverflow.Ellipsis)

        Spacer(Modifier.height(4.dp))

        Text(
            text = parseMarkup(note.body.replace(Regex("\\s+"), " ")),
            style = AppTypography.NoteBody,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(Modifier.height(14.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(AppColors.Border)
        )

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ActionButton(
                label = "Restore",
                icon = AppIcons.Restore,
                background = AppColors.PrimarySoft,
                contentColor = AppColors.Primary,
                onClick = onRestore,
                modifier = Modifier.weight(1f)
            )
            ActionButton(
                label = "Delete",
                icon = AppIcons.Delete,
                background = AppColors.DangerSoft,
                contentColor = AppColors.Danger,
                onClick = onDelete,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun ActionButton(
    label: String,
    icon: ImageVector,
    background: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .height(40.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(background)
            .clickable { onClick() },
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text = label,
            style = AppTypography.Category.copy(
                color = contentColor,
                fontWeight = FontWeight.SemiBold
            )
        )
    }
}
