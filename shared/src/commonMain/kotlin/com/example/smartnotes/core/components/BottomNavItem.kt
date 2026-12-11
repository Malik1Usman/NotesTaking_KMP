package com.example.smartnotes.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.smartnotes.core.theme.AppColors
import com.example.smartnotes.core.theme.AppTypography

private data class BottomNavItem(
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

private val navItems = listOf(
    BottomNavItem("Home", AppIcons.Home),
    BottomNavItem("Favorites", AppIcons.FavoriteBorder),
    BottomNavItem("Archive", AppIcons.Archive),
    BottomNavItem("Settings", AppIcons.Settings)
)

@Composable
fun BottomNavigationBar(
    selectedIndex: Int,
    onSelected: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.Surface)
            .navigationBarsPadding()
    ) {

        // Top Border
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(AppColors.Border)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            navItems.forEachIndexed { index, item ->

                val isSelected = selectedIndex == index

                val tint = if (isSelected) {
                    AppColors.Primary
                } else {
                    AppColors.TextSecondary
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable {
                            onSelected(index)
                        }
                        .padding(vertical = 4.dp),

                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {

                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label,
                        tint = tint,
                        modifier = Modifier.size(22.dp)
                    )

                    Text(
                        text = item.label,
                        style = AppTypography.Small.copy(
                            color = tint
                        )
                    )
                }
            }
        }
    }
}
