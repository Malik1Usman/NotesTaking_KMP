package com.example.smartnotes.ui.screens.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smartnotes.core.components.AppIcons
import com.example.smartnotes.core.components.BottomNavigationBar
import com.example.smartnotes.core.components.CircleIconButton
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.core.theme.AppTypography
import com.example.smartnotes.core.util.parseMarkup
import com.example.smartnotes.core.util.readTimeMinutes
import com.example.smartnotes.data.model.Note

@Composable
fun NoteDetailScreen(
    note: Note,
    onBack: () -> Unit,
    onTogglePin: () -> Unit,
    onToggleFavorite: () -> Unit,
    onShare: () -> Unit,
    onArchive: () -> Unit,
    onEdit: () -> Unit,
    onTabSelected: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
            .statusBarsPadding()
    ) {

        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CircleIconButton(
                icon = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                onClick = onBack
            )

            Spacer(Modifier.weight(1f))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CircleIconButton(
                    icon = if (note.isPinned) AppIcons.Pin else AppIcons.Unpin,
                    contentDescription = "Pin",
                    tint = if (note.isPinned) AppColors.Primary else AppColors.TextSecondary,
                    onClick = onTogglePin
                )
                CircleIconButton(
                    icon = if (note.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (note.isFavorite) AppColors.Heart else AppColors.TextSecondary,
                    onClick = onToggleFavorite
                )
                CircleIconButton(
                    icon = Icons.Filled.Share,
                    contentDescription = "Share",
                    onClick = onShare
                )
                CircleIconButton(
                    icon = AppIcons.Delete,
                    contentDescription = "Move to archive",
                    tint = AppColors.Danger,
                    onClick = onArchive
                )
            }
        }

        // Content card
        val cardShape = RoundedCornerShape(24.dp)
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .shadow(3.dp, cardShape)
                .clip(cardShape)
                .background(AppColors.NoteColorOptions.getOrElse(note.colorIndex) { AppColors.Surface })
                .border(BorderStroke(1.dp, AppColors.Border), cardShape)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CategoryPill(note)
                Spacer(Modifier.weight(1f))
                Text(
                    text = "${readTimeMinutes(note.body)} min read",
                    style = AppTypography.Small.copy(color = AppColors.TextMuted)
                )
            }

            Spacer(Modifier.height(16.dp))

            Text(text = note.title, style = AppTypography.Heading)

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Created ${note.createdDate} · Edited ${note.date}",
                style = AppTypography.Small.copy(color = AppColors.TextMuted)
            )

            Spacer(Modifier.height(20.dp))

            NoteBodyText(note.body)
        }

        // Edit button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp)
                .height(52.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(AppColors.Primary)
                .clickable { onEdit() },
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Edit,
                contentDescription = null,
                tint = AppColors.OnPrimary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Edit Note",
                style = AppTypography.SectionTitle.copy(
                    color = AppColors.OnPrimary,
                    fontWeight = FontWeight.SemiBold
                )
            )
        }

        BottomNavigationBar(
            selectedIndex = 0,
            onSelected = onTabSelected
        )
    }
}

@Composable
private fun CategoryPill(note: Note) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(note.category.color.copy(alpha = 0.12f))
            .padding(horizontal = 12.dp, vertical = 6.dp),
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
            style = AppTypography.Category.copy(color = AppColors.TextPrimary)
        )
    }
}

@Composable
private fun NoteBodyText(body: String) {
    val bodyStyle = AppTypography.Body.copy(
        fontSize = 16.sp,
        lineHeight = 24.sp,
        color = AppColors.TextPrimary
    )
    val numbered = Regex("^\\d+\\. .*")

    Column {
        body.split("\n").forEach { line ->
            when {
                line.isBlank() -> Spacer(Modifier.height(12.dp))
                line.startsWith("• ") || numbered.matches(line) -> Text(
                    text = parseMarkup(line),
                    style = bodyStyle,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
                else -> Text(text = parseMarkup(line), style = bodyStyle)
            }
        }
    }
}
