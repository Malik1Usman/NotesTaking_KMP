package com.example.smartnotes.ui.screens.favorites

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.components.AppIcons
import com.example.smartnotes.core.components.BottomNavigationBar
import com.example.smartnotes.core.components.EmptyState
import com.example.smartnotes.core.components.NotesGrid
import com.example.smartnotes.core.components.ScreenHeader
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.data.model.Note

@Composable
fun FavoritesScreen(
    notes: List<Note>,
    onNoteClick: (Note) -> Unit,
    onFavoriteClick: (Note) -> Unit,
    onTabSelected: (Int) -> Unit
) {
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
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {

            item {
                ScreenHeader(
                    title = "Favorites",
                    subtitle = "${notes.size} starred notes for quick access"
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(AppColors.HeartSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = AppIcons.Favorite,
                            contentDescription = null,
                            tint = AppColors.Heart,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            item {
                if (notes.isEmpty()) {
                    EmptyState(
                        title = "No favorites yet",
                        message = "Tap the heart on any note to keep it here for quick access."
                    )
                } else {
                    NotesGrid(
                        notes = notes,
                        onNoteClick = onNoteClick,
                        onFavoriteClick = onFavoriteClick
                    )
                }
            }
        }

        BottomNavigationBar(
            selectedIndex = 1,
            onSelected = onTabSelected
        )
    }
}
