package com.example.smartnotes.core.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.components.AppTopBar
import com.example.smartnotes.core.components.GreetingSection
import com.example.smartnotes.core.components.AppSearchBar

@Composable
fun HomeHeader(
    totalNotes: Int,
    totalCategories: Int,
    onProfileClick: () -> Unit = {},
    onSearchClick: () -> Unit = {},
    onFilterClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        // App Logo and Profile
        AppTopBar(
            onProfileClick = onProfileClick
        )

        // Greeting and Notes Count
        Column{
            GreetingSection(
                totalNotes = totalNotes,
                totalCategories = totalCategories
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Search Bar
            AppSearchBar(
                onSearchClick = onSearchClick,
                onFilterClick = onFilterClick
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
