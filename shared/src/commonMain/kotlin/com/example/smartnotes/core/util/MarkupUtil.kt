package com.example.smartnotes.core.util

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString

fun parseMarkup(text: String): AnnotatedString {
    return buildAnnotatedString {
        append(text)
    }
}

fun stripMarkup(text: String): String {
    return text
        .replace("**", "")
        .replace("__", "")
        .replace("*", "")
}

fun readTimeMinutes(body: String): Int {
    val words = body.split(Regex("\\s+")).size
    return maxOf(1, words / 40)
}
