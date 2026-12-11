package com.example.smartnotes.core.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.core.theme.AppTypography
import com.example.smartnotes.data.model.Note

@Composable
fun NoteCard(
    note: Note,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    onFavoriteClick: () -> Unit = {}
) {
    val shape = RoundedCornerShape(20.dp)

    Column(
        modifier = modifier
            .shadow(3.dp, shape)
            .clip(shape)
            .background(AppColors.Surface)
            .border(
                BorderStroke(1.dp, AppColors.Border),
                shape
            )
            .clickable { onClick() }
            .padding(17.dp)
    ) {

        // Category and Pin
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

            if (note.isPinned) {
                Icon(
                    imageVector = AppIcons.Pin,
                    contentDescription = "Pinned",
                    tint = AppColors.Primary,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        Spacer(Modifier.height(6.dp))

        // Title
        Text(
            text = note.title,
            style = AppTypography.NoteTitle,
            maxLines = 2
        )

        Spacer(Modifier.height(4.dp))

        // Description
        Text(
            text = note.body,
            style = AppTypography.NoteBody,
            maxLines = 3
        )

        Spacer(Modifier.weight(1f))

        // Date and Favorite
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = note.date,
                style = AppTypography.Date
            )

            Icon(
                imageVector = if (note.isFavorite) {
                    AppIcons.Favorite
                } else {
                    AppIcons.FavoriteBorder
                },
                contentDescription = "Favorite",
                tint = if (note.isFavorite) {
                    AppColors.Heart
                } else {
                    AppColors.TextSecondary
                },
                modifier = Modifier
                    .size(20.dp)
                    .clickable { onFavoriteClick() }
            )
        }
    }
}
