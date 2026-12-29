package com.darius.aiobservatory.presentation.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.darius.aiobservatory.app_theme.AppTheme
import com.darius.aiobservatory.presentation.navigation.Screen
import com.darius.aiobservatory.presentation.navigation.ScreenDestinations

@Composable
fun AiObservatoryBottomBar(
    currentScreenProvider: () -> Screen,
    onNavigate: (Screen) -> Unit,
    modifier: Modifier = Modifier
) {
    val currentScreen = currentScreenProvider()

    NavigationBar(
        modifier = modifier,
        containerColor = AppTheme.colors.surfaceContainer,
        contentColor = AppTheme.colors.onSurface
    ) {
        ScreenDestinations.entries.forEach { screen ->
            val isSelected = screen.destination == currentScreen

            NavigationBarItem(
                selected = isSelected,
                onClick = { onNavigate(screen.destination) },
                icon = {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = null
                    )
                },
                label = {
                    Text(
                        text = stringResource(screen.label),
                        style = AppTheme.typography.labelMedium
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AppTheme.colors.onSecondaryContainer,
                    selectedTextColor = AppTheme.colors.onSurface,
                    indicatorColor = AppTheme.colors.secondaryContainer,
                    unselectedIconColor = AppTheme.colors.onSurfaceVariant,
                    unselectedTextColor = AppTheme.colors.onSurfaceVariant
                )
            )
        }
    }
}
