
package com.example.smartnotes.core.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.theme.AppTypography

@Composable
fun GreetingSection(
    totalNotes: Int = 6,
    totalCategories: Int = 4
) {
    Column {

        Text(
            text = "Good Morning!",
            style = AppTypography.Heading
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "You have $totalNotes notes organized across $totalCategories spaces.",
            style = AppTypography.Body
        )
    }
}
