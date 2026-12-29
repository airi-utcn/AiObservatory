package com.darius.aiobservatory.presentation.navigation

import kotlinx.serialization.Serializable

/** Type-safe navigation destinations. Add arguments as constructor properties. */
sealed interface Screen {
    @Serializable
    data object Home : Screen

    @Serializable
    data object Settings : Screen

    @Serializable
    data object Saved : Screen
}
