package com.darius.aiobservatory.presentation.view_models

import com.darius.aiobservatory.domain.model.ThemeMode
import com.darius.aiobservatory.domain.util.UiText

data class SettingsUiState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val errorMessage: UiText? = null
)
