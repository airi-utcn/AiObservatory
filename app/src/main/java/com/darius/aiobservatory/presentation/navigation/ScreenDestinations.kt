package com.darius.aiobservatory.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.darius.aiobservatory.R

/**
 * Order matters for the Bottom App Bar!!
 */
enum class ScreenDestinations(
    val label: Int,
    val icon: ImageVector,
    val destination: Screen
) {
    SAVED(
        label = R.string.saved_title,
        icon = Icons.Outlined.BookmarkBorder,
        destination = Screen.Saved
    ),
    HOME(
        label = R.string.home_title,
        icon = Icons.Outlined.Home,
        destination = Screen.Home
    ),
    SETTINGS(
        label = R.string.settings_title,
        icon = Icons.Outlined.Settings,
        destination = Screen.Settings
    )
}
