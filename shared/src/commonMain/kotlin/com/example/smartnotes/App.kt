package com.example.smartnotes

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.example.smartnotes.navigation.AppNavigation

@Composable
fun App() {
    MaterialTheme {
        AppNavigation()
    }
}