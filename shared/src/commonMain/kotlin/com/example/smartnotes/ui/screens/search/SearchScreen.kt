package com.example.smartnotes.ui.screens.search

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.components.AppIcons
import com.example.smartnotes.core.components.CircleIconButton
import com.example.smartnotes.core.components.EmptyState
import com.example.smartnotes.core.components.NotesGrid
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.core.theme.AppTypography
import com.example.smartnotes.data.model.Note

@Composable
fun SearchScreen(
    recentSearches: List<String>,
    search: (String) -> List<Note>,
    onBack: () -> Unit,
    onSubmitQuery: (String) -> Unit,
    onRemoveRecent: (String) -> Unit,
    onClearRecent: () -> Unit,
    onNoteClick: (Note) -> Unit,
    onFavoriteClick: (Note) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    val results = search(query)

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .padding(horizontal = 20.dp)
    ) {

        Spacer(Modifier.height(16.dp))

        // Search field row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CircleIconButton(
                icon = AppIcons.Back,
                contentDescription = "Back",
                onClick = onBack
            )

            Spacer(Modifier.width(12.dp))

            val fieldShape = RoundedCornerShape(16.dp)
            Row(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(fieldShape)
                    .background(AppColors.Surface)
                    .border(1.5.dp, AppColors.Primary, fieldShape)
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = AppIcons.Search,
                    contentDescription = null,
                    tint = AppColors.Primary,
                    modifier = Modifier.size(20.dp)
                )

                Spacer(Modifier.width(8.dp))

                BasicTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier
                        .weight(1f)
                        .focusRequester(focusRequester),
                    singleLine = true,
                    textStyle = AppTypography.Body.copy(color = AppColors.TextPrimary),
                    cursorBrush = SolidColor(AppColors.Primary),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { onSubmitQuery(query) }),
                    decorationBox = { inner ->
                        if (query.isEmpty()) {
                            Text("Search notes, ideas, tags...", style = AppTypography.SearchHint)
                        }
                        inner()
                    }
                )

                if (query.isNotEmpty()) {
                    Icon(
                        imageVector = AppIcons.Close,
                        contentDescription = "Clear",
                        tint = AppColors.TextSecondary,
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { query = "" }
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {

            // Recent searches
            if (recentSearches.isNotEmpty()) {
                Spacer(Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Recent Searches", style = AppTypography.SectionTitle)
                    Text(
                        text = "Clear all",
                        style = AppTypography.Category.copy(color = AppColors.Primary),
                        modifier = Modifier.clickable { onClearRecent() }
                    )
                }

                Spacer(Modifier.height(12.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(recentSearches) { term ->
                        RecentChip(
                            text = term,
                            onClick = { query = term },
                            onRemove = { onRemoveRecent(term) }
                        )
                    }
                }
            }

            // Matching notes
            if (query.isNotBlank()) {
                Spacer(Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Matching Notes", style = AppTypography.SectionTitle)
                    Text(
                        text = if (results.size == 1) "1 result" else "${results.size} results",
                        style = AppTypography.Small.copy(color = AppColors.TextMuted)
                    )
                }

                Spacer(Modifier.height(12.dp))

                if (results.isEmpty()) {
                    EmptyState(
                        title = "No matching notes",
                        message = "Try a different keyword or category."
                    )
                } else {
                    NotesGrid(
                        notes = results,
                        highlight = query,
                        onNoteClick = {
                            onSubmitQuery(query)
                            onNoteClick(it)
                        },
                        onFavoriteClick = onFavoriteClick
                    )
                }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun RecentChip(
    text: String,
    onClick: () -> Unit,
    onRemove: () -> Unit
) {
    val shape = RoundedCornerShape(50)
    Row(
        modifier = Modifier
            .height(36.dp)
            .clip(shape)
            .background(AppColors.Surface)
            .border(1.dp, AppColors.Border, shape)
            .clickable { onClick() }
            .padding(start = 12.dp, end = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = AppIcons.History,
            contentDescription = null,
            tint = AppColors.TextSecondary,
            modifier = Modifier.size(16.dp)
        )
        Spacer(Modifier.width(6.dp))
        Text(text, style = AppTypography.Category.copy(color = AppColors.TextPrimary))
        Spacer(Modifier.width(8.dp))
        Icon(
            imageVector = AppIcons.Close,
            contentDescription = "Remove",
            tint = AppColors.TextSecondary,
            modifier = Modifier
                .size(14.dp)
                .clickable { onRemove() }
        )
    }
}
