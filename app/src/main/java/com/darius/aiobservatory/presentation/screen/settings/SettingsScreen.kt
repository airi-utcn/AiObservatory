package com.darius.aiobservatory.presentation.screen.settings

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.darius.aiobservatory.R
import com.darius.aiobservatory.app_theme.AppTheme
import com.darius.aiobservatory.domain.model.ThemeMode
import com.darius.aiobservatory.presentation.components.AiObservatoryBottomBar
import com.darius.aiobservatory.presentation.components.AiObservatoryTopBar
import com.darius.aiobservatory.presentation.components.ThemeSelectorCard
import com.darius.aiobservatory.presentation.navigation.Screen
import com.darius.aiobservatory.presentation.util.asString
import com.darius.aiobservatory.presentation.view_models.SettingsUiEvent
import com.darius.aiobservatory.presentation.view_models.SettingsUiState

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    uiStateProvider: () -> SettingsUiState,
    onEvent: (SettingsUiEvent) -> Unit,
    onNavigate: (Screen) -> Unit
) {
    val uiState = uiStateProvider()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val spacing = AppTheme.content.spacing

    // TODO: replace with a shared flow to not miss events
    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let { message ->
            snackbarHostState.showSnackbar(message.asString(context))
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            AiObservatoryTopBar(
                title = stringResource(R.string.settings_title),
            )
        },
        bottomBar = {
            AiObservatoryBottomBar(
                currentScreenProvider = { Screen.Settings },
                onNavigate = onNavigate
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = spacing.large, vertical = spacing.large),
            verticalArrangement = Arrangement.spacedBy(spacing.medium)
        ) {
            Text(
                text = stringResource(R.string.settings_appearance_section),
                style = AppTheme.typography.titleSmall,
                color = AppTheme.colors.onSurface,
                modifier = Modifier.padding(start = spacing.small)
            )

            Spacer(modifier = Modifier.width(spacing.medium))

            ThemeSelectorCard(
                selectedThemeMode = uiState.themeMode,
                onThemeModeSelected = { mode ->
                    onEvent(SettingsUiEvent.ThemeModeSelected(mode))
                }
            )
        }
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Composable
private fun SettingsScreenPreview() {
    AppTheme {
        SettingsScreen(
            uiStateProvider = { SettingsUiState(themeMode = ThemeMode.DARK) },
            onEvent = {},
            onNavigate = {}
        )
    }
}
