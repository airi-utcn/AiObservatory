package com.darius.aiobservatory.presentation.view_models

import com.darius.aiobservatory.domain.model.ThemeMode

data class MainUiState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM
)
