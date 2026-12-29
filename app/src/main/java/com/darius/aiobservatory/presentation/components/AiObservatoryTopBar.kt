package com.darius.aiobservatory.presentation.components

import android.content.res.Configuration
import android.text.format.DateFormat
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.darius.aiobservatory.R
import com.darius.aiobservatory.app_theme.AppTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun AiObservatoryTopBar(
    modifier: Modifier = Modifier,
    title: String,
    showDate: Boolean = false,
    showSearchBar: Boolean = false,
    searchQuery: String = "",
    onSearchQueryChange: (String) -> Unit = {},
    onFilterClick: () -> Unit = {}
) {
    val spacing = AppTheme.content.spacing

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = AppTheme.colors.surface,
        contentColor = AppTheme.colors.onSurface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(TopAppBarDefaults.windowInsets)
                .padding(horizontal = spacing.large)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = if (showSearchBar) 56.dp else 64.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(spacing.medium)
            ) {
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    style = AppTheme.typography.headlineSmall,
                    color = AppTheme.colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                if (showDate) {
                    val locales = LocalConfiguration.current.locales
                    val locale = if (locales.isEmpty) Locale.getDefault() else locales[0]
                    val resolvedDate = remember(locale) {
                        val pattern = DateFormat.getBestDateTimePattern(locale, "dMMM")
                        LocalDate.now().format(DateTimeFormatter.ofPattern(pattern, locale))
                    }

                    if (resolvedDate.isNotBlank()) {
                        Text(
                            text = resolvedDate,
                            style = AppTheme.typography.headlineSmall,
                            color = AppTheme.colors.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            if (showSearchBar) {
                TopBarSearchRow(
                    query = searchQuery,
                    onQueryChange = onSearchQueryChange,
                    onFilterClick = onFilterClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                )
            }
        }
    }
}

@Composable
private fun TopBarSearchRow(
    query: String,
    onQueryChange: (String) -> Unit,
    onFilterClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = AppTheme.content.spacing
    val controlHeight = 48.dp
    val controlShape = AppTheme.shapes.extraLarge
    val controlBorder = BorderStroke(1.dp, AppTheme.colors.outlineVariant)

    Row(
        modifier = modifier.height(controlHeight),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(spacing.medium)
    ) {
        Surface(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            shape = controlShape,
            color = AppTheme.colors.surfaceContainer,
            contentColor = AppTheme.colors.onSurface,
            border = controlBorder
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(spacing.medium)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = null,
                    modifier = Modifier.size(AppTheme.content.iconSizes.small + 4.dp),
                    tint = AppTheme.colors.onSurfaceVariant
                )

                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    textStyle = AppTheme.typography.bodyLarge.copy(
                        color = AppTheme.colors.onSurface
                    ),
                    cursorBrush = SolidColor(AppTheme.colors.primary),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    decorationBox = { innerTextField ->
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (query.isEmpty()) {
                                Text(
                                    text = stringResource(R.string.search_placeholder),
                                    style = AppTheme.typography.bodyLarge,
                                    color = AppTheme.colors.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            innerTextField()
                        }
                    }
                )
            }
        }

        Surface(
            onClick = onFilterClick,
            modifier = Modifier
                .size(controlHeight)
                .semantics { role = Role.Button },
            shape = controlShape,
            color = AppTheme.colors.surfaceContainer,
            contentColor = AppTheme.colors.onSurface,
            border = controlBorder
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.Tune,
                    contentDescription = stringResource(R.string.cd_filter),
                    modifier = Modifier.size(AppTheme.content.iconSizes.small + 4.dp),
                    tint = AppTheme.colors.onSurface
                )
            }
        }
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AiObservatoryTopBarFullPreview() {
    AppTheme {
        AiObservatoryTopBar(
            title = "Home",
            showDate = true,
            showSearchBar = true
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AiObservatoryTopBarMinimalPreview() {
    AppTheme {
        AiObservatoryTopBar(
            title = "Settings"
        )
    }
}
