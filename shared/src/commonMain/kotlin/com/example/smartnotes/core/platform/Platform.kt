package com.example.smartnotes.core.platform

import androidx.compose.runtime.Composable

@Composable
expect fun rememberShareAction(): (String) -> Unit
