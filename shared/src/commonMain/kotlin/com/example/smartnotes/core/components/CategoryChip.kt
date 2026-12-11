
package com.example.smartnotes.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.data.model.NoteCategory
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.core.theme.AppTypography

@Composable
fun CategoryChip(
    label: String,
    category: NoteCategory? = null,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(50)

    Row(
        modifier = Modifier
            .height(36.dp)
            .clip(shape)
            .background(
                if (isSelected) AppColors.Primary
                else AppColors.Surface
            )
            .then(
                if (isSelected) Modifier
                else Modifier.border(
                    1.dp,
                    AppColors.Border,
                    shape
                )
            )
            .clickable { onClick() }
            .padding(horizontal = 16.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        // Category color dot
        if (category != null) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(category.color)
            )

            Spacer(modifier = Modifier.width(6.dp))
        }

        // Category name
        Text(
            text = label,
            style = AppTypography.Category.copy(
                color = if (isSelected) {
                    AppColors.OnPrimary
                } else {
                    AppColors.TextPrimary
                }
            )
        )
    }
}
