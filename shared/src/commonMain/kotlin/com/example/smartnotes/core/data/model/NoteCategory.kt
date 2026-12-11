package com.example.smartnotes.core.data.model

import androidx.compose.ui.graphics.Color
import com.example.smartnotes.core.theme.AppColors

enum class NoteCategory(
    val label: String,
    val color: Color
) {
    Personal(
        label = "Personal",
        color = AppColors.Personal
    ),

    Work(
        label = "Work",
        color = AppColors.Work
    ),

    Ideas(
        label = "Ideas",
        color = AppColors.Ideas
    ),

    Study(
        label = "Study",
        color = AppColors.Study
    )
}
