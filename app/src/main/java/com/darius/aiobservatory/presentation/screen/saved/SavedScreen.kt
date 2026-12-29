package com.darius.aiobservatory.presentation.screen.saved

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.darius.aiobservatory.R
import com.darius.aiobservatory.app_theme.AppTheme
import com.darius.aiobservatory.presentation.components.AiObservatoryBottomBar
import com.darius.aiobservatory.presentation.components.AiObservatoryTopBar
import com.darius.aiobservatory.presentation.components.NewsActionsBottomSheet
import com.darius.aiobservatory.presentation.components.NewsCard
import com.darius.aiobservatory.presentation.navigation.Screen


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedScreen(
    modifier: Modifier = Modifier,
    onNavigate: (Screen) -> Unit
) {
    var showActionsSheet by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            AiObservatoryTopBar(
                title = stringResource(R.string.saved_news_title),
                showDate = true,
                showSearchBar = true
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
            LazyColumn(
                modifier = Modifier
                    .padding(horizontal = 12.dp)
            ) {
                items(2) { index ->
                    NewsCard(
                        title = "Saved Title ${index + 1}",
                        source = "Source ${index + 1}",
                        updatedAt = "Updated today",
                        imageUrl = null,
                        isLoading = false,
                        onClick = {},
                        onMoreClick = { showActionsSheet = !showActionsSheet }
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }

    if (showActionsSheet) {
        NewsActionsBottomSheet(
            onDismissRequest = { showActionsSheet = false },
            onShareClick = { showActionsSheet = false },
            onSaveClick = { showActionsSheet = false }
        )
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
