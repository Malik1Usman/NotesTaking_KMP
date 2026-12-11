package com.example.smartnotes.ui.screens.settings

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.components.AppIcons
import com.example.smartnotes.core.components.BottomNavigationBar
import com.example.smartnotes.core.components.NoteColorPicker
import com.example.smartnotes.core.components.ScreenHeader
import com.example.smartnotes.core.components.SegmentedControl
import com.example.smartnotes.core.data.model.AppSettings
import com.example.smartnotes.core.data.model.SortOrder
import com.example.smartnotes.core.data.model.ThemeMode
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.core.theme.AppTypography

@Composable
fun SettingsScreen(
    settings: AppSettings,
    onThemeModeChange: (ThemeMode) -> Unit,
    onDefaultColorChange: (Int) -> Unit,
    onSortOrderChange: (SortOrder) -> Unit,
    onDailyReminderChange: (Boolean) -> Unit,
    onTabSelected: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background)
            .statusBarsPadding()
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {

            ScreenHeader(title = "Settings")

            ProfileCard()

            SectionLabel("Preferences")
            SettingsCard {
                // Appearance
                Column(Modifier.padding(16.dp)) {
                    RowTitle(AppIcons.Palette, "Appearance")
                    Spacer(Modifier.height(12.dp))
                    SegmentedControl(
                        options = ThemeMode.values().map { it.label },
                        selectedIndex = settings.themeMode.ordinal,
                        onSelected = { onThemeModeChange(ThemeMode.values()[it]) }
                    )
                }

                Divider()

                // Default color
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    RowTitle(AppIcons.ColorFill, "Default Color")
                    NoteColorPicker(
                        selectedIndex = settings.defaultColorIndex,
                        onSelected = onDefaultColorChange
                    )
                }

                Divider()

                // Sort
                Column(Modifier.padding(16.dp)) {
                    RowTitle(AppIcons.Sort, "Sort Notes")
                    Spacer(Modifier.height(12.dp))
                    SegmentedControl(
                        options = SortOrder.values().map { it.label },
                        selectedIndex = settings.sortOrder.ordinal,
                        onSelected = { onSortOrderChange(SortOrder.values()[it]) }
                    )
                }
            }

            SectionLabel("Reminders")
            SettingsCard {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("Daily Reminder", style = rowTitleStyle())
                        Spacer(Modifier.height(2.dp))
                        Text(
                            "Nudge at 9:00 AM for pinned notes.",
                            style = AppTypography.NoteBody
                        )
                    }
                    Switch(
                        checked = settings.dailyReminder,
                        onCheckedChange = onDailyReminderChange,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = AppColors.OnPrimary,
                            checkedTrackColor = AppColors.Primary,
                            checkedBorderColor = AppColors.Primary,
                            uncheckedThumbColor = AppColors.OnPrimary,
                            uncheckedTrackColor = AppColors.Border,
                            uncheckedBorderColor = AppColors.Border
                        )
                    )
                }
            }

            SectionLabel("Information")
            SettingsCard {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    RowTitle(AppIcons.Shield, "About NoteFlow")
                    Text("v2.4.0", style = AppTypography.NoteBody)
                }

                Divider()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    RowTitle(AppIcons.Shield, "Privacy Policy")
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = AppColors.TextMuted,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(Modifier.height(24.dp))
        }

        BottomNavigationBar(
            selectedIndex = 3,
            onSelected = onTabSelected
        )
    }
}

@Composable
private fun rowTitleStyle() = AppTypography.Body.copy(
    color = AppColors.TextPrimary,
    fontWeight = FontWeight.SemiBold
)

@Composable
private fun ProfileCard() {
    SettingsCard {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(AppColors.AvatarBg)
                    .border(1.dp, AppColors.Border, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = AppIcons.Person,
                    contentDescription = "Profile",
                    tint = AppColors.Primary,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(Modifier.width(14.dp))

            Column(Modifier.weight(1f)) {
                Text("Elena Vance", style = AppTypography.SectionTitle)
                Text("elena.vance@noteflow.app", style = AppTypography.NoteBody)
            }

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(AppColors.PrimarySoft)
                    .padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = AppIcons.CloudDone,
                    contentDescription = null,
                    tint = AppColors.Primary,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    "Synced",
                    style = AppTypography.Small.copy(color = AppColors.Primary)
                )
            }
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = AppTypography.Category.copy(color = AppColors.TextMuted),
        modifier = Modifier.padding(top = 24.dp, bottom = 10.dp, start = 4.dp)
    )
}

@Composable
private fun SettingsCard(content: @Composable () -> Unit) {
    val shape = RoundedCornerShape(20.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(3.dp, shape)
            .clip(shape)
            .background(AppColors.Surface)
            .border(BorderStroke(1.dp, AppColors.Border), shape)
    ) {
        content()
    }
}

@Composable
private fun RowTitle(icon: ImageVector, title: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = AppColors.Primary,
            modifier = Modifier.size(20.dp)
        )
        Spacer(Modifier.width(10.dp))
        Text(title, style = rowTitleStyle())
    }
}

@Composable
private fun Divider() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(AppColors.Border)
    )
}
