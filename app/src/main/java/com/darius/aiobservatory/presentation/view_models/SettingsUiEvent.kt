package com.darius.aiobservatory.presentation.view_models

import com.darius.aiobservatory.domain.model.ThemeMode

sealed interface SettingsUiEvent {
    data class ThemeModeSelected(val mode: ThemeMode) : SettingsUiEvent
    data object ErrorShown : SettingsUiEvent
}
