
package com.example.smartnotes.ui.screens.home

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.components.CategoryChip
import com.example.smartnotes.core.data.model.NoteCategory

@Composable
fun FilterSection(
    selectedCategory: NoteCategory?,
    onCategorySelected: (NoteCategory?) -> Unit
) {
    val categories: List<NoteCategory?> =
        listOf(null) + NoteCategory.values().toList()

    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(10.dp)
    ) {
        items(categories) { category ->

            CategoryChip(
                label = category?.label ?: "All",
                category = category,
                isSelected = selectedCategory == category,
                onClick = {
                    onCategorySelected(category)
                }
            )
        }
    }
}
