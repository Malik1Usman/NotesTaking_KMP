package com.example.smartnotes.core.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.core.theme.AppTypography

@Composable
fun AppSearchBar(
    onSearchClick: () -> Unit = {},
    onFilterClick: () -> Unit = {}
) {
    val shape = RoundedCornerShape(16.dp)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .shadow(
                elevation = 2.dp,
                shape = shape
            )
            .clip(shape)
            .background(AppColors.Surface)
            .border(
                BorderStroke(1.dp, AppColors.Border),
                shape
            )
            .clickable {
                onSearchClick()
            }
            .padding(horizontal = 17.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        // Search Icon
        Icon(
            imageVector = AppIcons.Search,
            contentDescription = "Search",
            tint = AppColors.TextSecondary,
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        // Placeholder
        Text(
            text = "Search notes, ideas, tags...",
            style = AppTypography.SearchHint,
            modifier = Modifier.weight(1f),
            maxLines = 1
        )

        // Filter Icon
        Icon(
            imageVector = AppIcons.Tune,
            contentDescription = "Filters",
            tint = AppColors.TextSecondary,
            modifier = Modifier
                .size(18.dp)
                .clickable {
                    onFilterClick()
                }
        )
    }
}
