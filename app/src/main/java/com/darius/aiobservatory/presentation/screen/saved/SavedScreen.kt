package com.darius.aiobservatory.presentation.screen.saved

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.darius.aiobservatory.R
import com.darius.aiobservatory.app_theme.AppTheme
import com.darius.aiobservatory.presentation.components.AiObservatoryBottomBar
import com.darius.aiobservatory.presentation.components.AiObservatoryTopBar
import com.darius.aiobservatory.presentation.navigation.Screen


@Composable
fun SavedScreen(
    modifier: Modifier = Modifier,
    onNavigate: (Screen) -> Unit
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            AiObservatoryTopBar(
                title = stringResource(R.string.saved_news_title)
            )
        },
        bottomBar = {
            AiObservatoryBottomBar(
                currentScreenProvider = { Screen.Saved },
                onNavigate = onNavigate
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(R.string.app_name),
                style = AppTheme.typography.headlineMedium,
                color = AppTheme.colors.onBackground
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SavedScreenPreview() {
    AppTheme {
        SavedScreen(
            onNavigate = {}
        )
    }
}