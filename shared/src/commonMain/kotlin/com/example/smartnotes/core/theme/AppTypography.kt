package com.example.smartnotes.core.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object AppTypography {

    // Main screen heading
    val Heading = TextStyle(
        fontSize = 28.sp,
        lineHeight = 34.sp,
        fontWeight = FontWeight.Bold,
        color = AppColors.TextPrimary
    )

    // App logo/title
    val AppTitle = TextStyle(
        fontSize = 20.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.Bold,
        color = AppColors.TextPrimary
    )

    // Section headings
    val SectionTitle = TextStyle(
        fontSize = 16.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.Bold,
        color = AppColors.TextPrimary
    )

    // Note card title
    val NoteTitle = TextStyle(
        fontSize = 16.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Bold,
        color = AppColors.TextPrimary
    )

    // Body / Description
    val Body = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Normal,
        color = AppColors.TextSecondary
    )

    // Note description
    val NoteBody = TextStyle(
        fontSize = 13.sp,
        lineHeight = 18.sp,
        fontWeight = FontWeight.Normal,
        color = AppColors.TextSecondary
    )

    // Category label
    val Category = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Medium,
        color = AppColors.TextSecondary
    )

    // Small labels
    val Small = TextStyle(
        fontSize = 11.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Medium,
        color = AppColors.TextSecondary
    )

    // Date
    val Date = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        color = AppColors.TextPrimary
    )

    // Search placeholder
    val SearchHint = TextStyle(
        fontSize = 14.sp,
        color = AppColors.TextMuted
    )
}
