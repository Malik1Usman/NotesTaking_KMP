package com.example.smartnotes.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.components.AppIcons
import com.example.smartnotes.core.components.BottomNavigationBar
import com.example.smartnotes.core.components.HomeHeader
import com.example.smartnotes.core.data.local.NoteData
import com.example.smartnotes.core.data.model.NoteCategory
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.core.theme.AppTheme
import com.example.smartnotes.data.model.Note

@Composable
fun HomeScreen(
    pinnedNotes: List<Note>,
    otherNotes: List<Note>,
    onNoteClick: (Note) -> Unit,
    onFavoriteClick: (Note) -> Unit,
    onSearchClick: () -> Unit,
    onAddClick: () -> Unit,
    onProfileClick: () -> Unit,
    onTabSelected: (Int) -> Unit
) {
    var selectedCategory by remember { mutableStateOf<NoteCategory?>(null) }

    val pinned = pinnedNotes.filter { selectedCategory == null || it.category == selectedCategory }
    val others = otherNotes.filter { selectedCategory == null || it.category == selectedCategory }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
            .statusBarsPadding()
    ) {

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                contentPadding = PaddingValues(bottom = 96.dp)
            ) {

                item {
                    HomeHeader(
                        totalNotes = pinnedNotes.size + otherNotes.size,
                        totalCategories = NoteCategory.values().size,
                        onProfileClick = onProfileClick,
                        onSearchClick = onSearchClick,
                        onFilterClick = onSearchClick
                    )
                }

                item {
                    FilterSection(
                        selectedCategory = selectedCategory,
                        onCategorySelected = { selectedCategory = it }
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }

                if (pinned.isNotEmpty()) {
                    item {
                        NotesSection(
                            title = "Pinned Notes",
                            notes = pinned,
                            onNoteClick = onNoteClick,
                            onFavoriteClick = onFavoriteClick
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                    }
                }

                item {
                    NotesSection(
                        title = "All Notes",
                        notes = others,
                        onNoteClick = onNoteClick,
                        onFavoriteClick = onFavoriteClick
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }

            AddNoteButton(
                onClick = onAddClick,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(20.dp)
            )
        }

        BottomNavigationBar(
            selectedIndex = 0,
            onSelected = onTabSelected
        )
    }
}

@Composable
private fun AddNoteButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(56.dp)
            .shadow(8.dp, CircleShape)
            .clip(CircleShape)
            .background(AppColors.Primary)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = AppIcons.Add,
            contentDescription = "Add note",
            tint = AppColors.OnPrimary,
            modifier = Modifier.size(28.dp)
        )
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    AppTheme {
        HomeScreen(
            pinnedNotes = NoteData.seed.filter { it.isPinned },
            otherNotes = NoteData.seed.filter { !it.isPinned && !it.isArchived },
            onNoteClick = {},
            onFavoriteClick = {},
            onSearchClick = {},
            onAddClick = {},
            onProfileClick = {},
            onTabSelected = {}
        )
    }
}
