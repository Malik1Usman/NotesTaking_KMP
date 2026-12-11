package com.example.smartnotes.core.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

private val defaultVector = ImageVector.Builder(
    defaultWidth = 24.dp,
    defaultHeight = 24.dp,
    viewportWidth = 24f,
    viewportHeight = 24f
).path(fill = SolidColor(Color(0xFF6C4FE0))) {
    moveTo(12f, 2f)
    curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
    curveTo(2f, 17.52f, 6.48f, 22f, 12f, 22f)
    curveTo(17.52f, 22f, 22f, 17.52f, 22f, 12f)
    curveTo(22f, 6.48f, 17.52f, 2f, 12f, 2f)
    close()
}.build()

actual object AppIcons {
    actual val Pin: ImageVector = defaultVector
    actual val Unpin: ImageVector = defaultVector
    actual val Archive: ImageVector = defaultVector
    actual val Delete: ImageVector = defaultVector
    actual val CloudDone: ImageVector = defaultVector
    actual val Palette: ImageVector = defaultVector
    actual val ColorFill: ImageVector = defaultVector
    actual val Sort: ImageVector = defaultVector
    actual val Shield: ImageVector = defaultVector
    actual val Person: ImageVector = defaultVector
    actual val Description: ImageVector = defaultVector
    actual val Tune: ImageVector = defaultVector
    actual val History: ImageVector = defaultVector
    actual val Restore: ImageVector = defaultVector
    actual val Bold: ImageVector = defaultVector
    actual val Italic: ImageVector = defaultVector
    actual val Underline: ImageVector = defaultVector
    actual val BulletList: ImageVector = defaultVector
    actual val NumberList: ImageVector = defaultVector
    actual val Home: ImageVector = defaultVector
    actual val Search: ImageVector = defaultVector
    actual val Settings: ImageVector = defaultVector
    actual val Favorite: ImageVector = defaultVector
    actual val FavoriteBorder: ImageVector = defaultVector
    actual val Add: ImageVector = defaultVector
    actual val Back: ImageVector = defaultVector
    actual val Forward: ImageVector = defaultVector
    actual val Share: ImageVector = defaultVector
    actual val Edit: ImageVector = defaultVector
    actual val Close: ImageVector = defaultVector
}
