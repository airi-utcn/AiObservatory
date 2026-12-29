package com.darius.aiobservatory.presentation.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.darius.aiobservatory.presentation.screen.home.HomeScreen
import com.darius.aiobservatory.presentation.screen.saved.SavedScreen
import com.darius.aiobservatory.presentation.screen.settings.SettingsScreen
import com.darius.aiobservatory.presentation.view_models.SettingsViewModel

@Composable
fun AppNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home,
        modifier = modifier,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable<Screen.Home> {
            HomeScreen(
                modifier = modifier,
                onNavigate = { navController.navigate(it) }
            )
        }

        composable<Screen.Saved> {
            SavedScreen(
                modifier = modifier,
                onNavigate = { navController.navigate(it) }
            )
        }

        composable<Screen.Settings> {
            val settingsViewModel = hiltViewModel<SettingsViewModel>()
            val uiState = settingsViewModel.uiState.collectAsStateWithLifecycle().value

            SettingsScreen(
                modifier = modifier,
                uiStateProvider = { uiState },
                onEvent = { settingsViewModel.onEvent(it) },
                onNavigate = { navController.navigate(it) }
            )
        }
    }
}
