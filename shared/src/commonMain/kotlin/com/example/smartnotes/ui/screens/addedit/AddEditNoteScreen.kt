package com.example.smartnotes.ui.screens.addedit

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smartnotes.core.components.AppIcons
import com.example.smartnotes.core.components.CategoryChip
import com.example.smartnotes.core.components.CircleIconButton
import com.example.smartnotes.core.components.NoteColorPicker
import com.example.smartnotes.core.data.model.NoteCategory
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.core.theme.AppTypography
import com.example.smartnotes.data.model.Note

@Composable
fun AddEditNoteScreen(
    note: Note?,
    defaultColorIndex: Int,
    onBack: () -> Unit,
    onSave: (
        category: NoteCategory,
        title: String,
        body: String,
        colorIndex: Int,
        isPinned: Boolean,
        isFavorite: Boolean
    ) -> Unit
) {
    var category by remember(note?.id) { mutableStateOf(note?.category ?: NoteCategory.Personal) }
    var title by remember(note?.id) { mutableStateOf(note?.title ?: "") }
    var body by remember(note?.id) { mutableStateOf(TextFieldValue(note?.body ?: "")) }
    var colorIndex by remember(note?.id) { mutableStateOf(note?.colorIndex ?: defaultColorIndex) }
    var isPinned by remember(note?.id) { mutableStateOf(note?.isPinned ?: false) }
    var isFavorite by remember(note?.id) { mutableStateOf(note?.isFavorite ?: false) }

    val isDirty = if (note == null) {
        title.isNotBlank() || body.text.isNotBlank()
    } else {
        category != note.category ||
                title != note.title ||
                body.text != note.body ||
                colorIndex != note.colorIndex ||
                isPinned != note.isPinned ||
                isFavorite != note.isFavorite
    }
    val canSave = title.isNotBlank() || body.text.isNotBlank()
    val statusLabel = when {
        isDirty -> "Unsaved"
        note == null -> "New note"
        else -> "Saved"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
    ) {

        // ---- Top bar (fixed below status bar) ----
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CircleIconButton(
                icon = AppIcons.Back,
                contentDescription = "Back",
                onClick = onBack
            )

            Spacer(Modifier.width(10.dp))

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(AppColors.PrimarySoft)
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = AppIcons.CloudDone,
                    contentDescription = null,
                    tint = AppColors.Primary,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(statusLabel, style = AppTypography.Small.copy(color = AppColors.Primary))
            }

            Spacer(Modifier.weight(1f))

            CircleIconButton(
                icon = if (isPinned) AppIcons.Pin else AppIcons.Unpin,
                contentDescription = "Pin",
                tint = if (isPinned) AppColors.Primary else AppColors.TextSecondary,
                onClick = { isPinned = !isPinned }
            )

            Spacer(Modifier.width(8.dp))

            CircleIconButton(
                icon = if (isFavorite) AppIcons.Favorite else AppIcons.FavoriteBorder,
                contentDescription = "Favorite",
                tint = if (isFavorite) AppColors.Heart else AppColors.TextSecondary,
                onClick = { isFavorite = !isFavorite }
            )

            Spacer(Modifier.width(10.dp))

            Box(
                modifier = Modifier
                    .height(40.dp)
                    .alpha(if (canSave) 1f else 0.5f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.Primary)
                    .clickable(enabled = canSave) {
                        onSave(category, title, body.text, colorIndex, isPinned, isFavorite)
                    }
                    .padding(horizontal = 18.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Save",
                    style = AppTypography.Category.copy(
                        color = AppColors.OnPrimary,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp
                    )
                )
            }
        }

        // ---- Scrollable content (weight 1f, imePadding) ----
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {

            val cardShape = RoundedCornerShape(20.dp)

            // Category + color
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(3.dp, cardShape)
                    .clip(cardShape)
                    .background(AppColors.Surface)
                    .border(BorderStroke(1.dp, AppColors.Border), cardShape)
                    .padding(16.dp)
            ) {
                Text("Category", style = AppTypography.Category.copy(color = AppColors.TextMuted))
                Spacer(Modifier.height(10.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(NoteCategory.values().toList()) { item ->
                        CategoryChip(
                            label = item.label,
                            category = item,
                            isSelected = category == item,
                            onClick = { category = item }
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                Text("Note Color", style = AppTypography.Category.copy(color = AppColors.TextMuted))
                Spacer(Modifier.height(10.dp))
                NoteColorPicker(
                    selectedIndex = colorIndex,
                    onSelected = { colorIndex = it }
                )
            }

            Spacer(Modifier.height(16.dp))

            // Editor
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(3.dp, cardShape)
                    .clip(cardShape)
                    .background(AppColors.NoteColorOptions.getOrElse(colorIndex) { AppColors.Surface })
                    .border(BorderStroke(1.dp, AppColors.Border), cardShape)
                    .padding(20.dp)
            ) {
                BasicTextField(
                    value = title,
                    onValueChange = { title = it },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = AppTypography.Heading.copy(fontSize = 24.sp, lineHeight = 30.sp),
                    cursorBrush = SolidColor(AppColors.Primary),
                    decorationBox = { inner ->
                        if (title.isEmpty()) {
                            Text(
                                "Title",
                                style = AppTypography.Heading.copy(
                                    fontSize = 24.sp,
                                    lineHeight = 30.sp,
                                    color = AppColors.TextMuted
                                )
                            )
                        }
                        inner()
                    }
                )

                Spacer(Modifier.height(14.dp))

                BasicTextField(
                    value = body,
                    onValueChange = { body = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 220.dp),
                    textStyle = AppTypography.Body.copy(
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        color = AppColors.TextPrimary
                    ),
                    cursorBrush = SolidColor(AppColors.Primary),
                    decorationBox = { inner ->
                        if (body.text.isEmpty()) {
                            Text(
                                "Start writing...",
                                style = AppTypography.Body.copy(
                                    fontSize = 16.sp,
                                    lineHeight = 24.sp,
                                    color = AppColors.TextMuted
                                )
                            )
                        }
                        inner()
                    }
                )
            }

            Spacer(Modifier.height(16.dp))
        }

        // ---- Formatting toolbar (anchored above keyboard/navigation bar) ----
        val toolbarShape = RoundedCornerShape(20.dp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .background(AppColors.Background)
                .padding(horizontal = 20.dp, vertical = 8.dp)
                .shadow(6.dp, toolbarShape)
                .clip(toolbarShape)
                .background(AppColors.Surface)
                .border(BorderStroke(1.dp, AppColors.Border), toolbarShape)
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ToolbarButton("B", "Bold") { body = wrapSelection(body, "**") }
            ToolbarButton("I", "Italic") { body = wrapSelection(body, "*") }
            ToolbarButton("U", "Underline") { body = wrapSelection(body, "__") }
            ToolbarButton("•", "Bulleted list") { body = toggleBullet(body) }
            ToolbarButton("1.", "Numbered list") { body = toggleNumbered(body) }
        }
    }
}

@Composable
private fun ToolbarButton(
    label: String,
    description: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(10.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = AppTypography.SectionTitle.copy(
                color = AppColors.TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        )
    }
}

// ----------------------------------------------------------------------
// Text editing helpers
// ----------------------------------------------------------------------

private fun wrapSelection(value: TextFieldValue, marker: String): TextFieldValue {
    val text = value.text
    val start = value.selection.min
    val end = value.selection.max
    val selected = text.substring(start, end)
    val newText = text.substring(0, start) + marker + selected + marker + text.substring(end)
    val newSelection = if (start == end) {
        TextRange(start + marker.length)
    } else {
        TextRange(start + marker.length, end + marker.length)
    }
    return value.copy(text = newText, selection = newSelection)
}

private fun lineStartOf(text: String, cursor: Int): Int {
    if (cursor <= 0) return 0
    return text.lastIndexOf('\n', cursor - 1) + 1
}

private fun toggleBullet(value: TextFieldValue): TextFieldValue {
    val text = value.text
    val cursor = value.selection.min
    val lineStart = lineStartOf(text, cursor)
    val prefix = "• "

    return if (text.startsWith(prefix, lineStart)) {
        value.copy(
            text = text.removeRange(lineStart, lineStart + prefix.length),
            selection = TextRange(maxOf(lineStart, cursor - prefix.length))
        )
    } else {
        value.copy(
            text = text.substring(0, lineStart) + prefix + text.substring(lineStart),
            selection = TextRange(cursor + prefix.length)
        )
    }
}

private fun toggleNumbered(value: TextFieldValue): TextFieldValue {
    val text = value.text
    val cursor = value.selection.min
    val lineStart = lineStartOf(text, cursor)
    val lineEnd = text.indexOf('\n', lineStart).let { if (it < 0) text.length else it }
    val line = text.substring(lineStart, lineEnd)

    val existing = Regex("^(\\d+)\\. ").find(line)
    if (existing != null) {
        val length = existing.value.length
        return value.copy(
            text = text.removeRange(lineStart, lineStart + length),
            selection = TextRange(maxOf(lineStart, cursor - length))
        )
    }

    val previousLine = if (lineStart == 0) "" else {
        text.substring(0, lineStart - 1).substringAfterLast('\n')
    }
    val previousNumber = Regex("^(\\d+)\\. ").find(previousLine)?.groupValues?.get(1)?.toIntOrNull() ?: 0
    val prefix = "${previousNumber + 1}. "

    return value.copy(
        text = text.substring(0, lineStart) + prefix + text.substring(lineStart),
        selection = TextRange(cursor + prefix.length)
    )
}
