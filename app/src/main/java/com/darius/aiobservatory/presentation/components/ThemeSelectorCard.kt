package com.darius.aiobservatory.presentation.components

import android.content.res.Configuration
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.darius.aiobservatory.R
import com.darius.aiobservatory.app_theme.AppTheme
import com.darius.aiobservatory.domain.model.ThemeMode

@Composable
fun ThemeSelectorCard(
    selectedThemeMode: ThemeMode,
    onThemeModeSelected: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = AppTheme.content.spacing

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = AppTheme.shapes.extraLarge,
        color = AppTheme.colors.surfaceContainer,
        contentColor = AppTheme.colors.onSurface,
        border = BorderStroke(1.dp, AppTheme.colors.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            Text(
                text = stringResource(R.string.settings_theme_section),
                style = AppTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                color = AppTheme.colors.onSurface
            )

            Text(
                text = stringResource(R.string.settings_theme_subtitle),
                style = AppTheme.typography.bodyMedium,
                color = AppTheme.colors.onSurfaceVariant,
                modifier = Modifier.padding(top = spacing.small)
            )

            ThemeSegmentedSelector(
                selectedThemeMode = selectedThemeMode,
                onThemeModeSelected = onThemeModeSelected,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = spacing.large)
            )
        }
    }
}

@Composable
private fun ThemeSegmentedSelector(
    selectedThemeMode: ThemeMode,
    onThemeModeSelected: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier
) {
    val modes = ThemeMode.entries
    val selectedIndex = modes.indexOf(selectedThemeMode).coerceAtLeast(0)
    val trackPadding = AppTheme.content.spacing.small

    BoxWithConstraints(
        modifier = modifier
            .height(48.dp)
            .clip(CircleShape)
            .background(AppTheme.colors.surfaceContainerLowest)
            .padding(trackPadding)
    ) {
        val segmentWidth = maxWidth / modes.size
        val indicatorOffset by animateDpAsState(
            targetValue = segmentWidth * selectedIndex,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMediumLow
            ),
            label = "themeIndicatorOffset"
        )

        Box(
            modifier = Modifier
                .offset(x = indicatorOffset)
                .width(segmentWidth)
                .fillMaxHeight()
                .clip(CircleShape)
                .background(AppTheme.colors.secondaryContainer)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .selectableGroup()
        ) {
            modes.forEach { mode ->
                val isSelected = mode == selectedThemeMode
                ThemeSegmentItem(
                    label = stringResource(mode.labelRes()),
                    selected = isSelected,
                    onClick = { onThemeModeSelected(mode) },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )
            }
        }
    }
}

@Composable
private fun ThemeSegmentItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val contentColor by animateColorAsState(
        targetValue = if (selected) {
            AppTheme.colors.onSecondaryContainer
        } else {
            AppTheme.colors.onSurfaceVariant
        },
        animationSpec = tween(durationMillis = 150),
        label = "themeSegmentContentColor"
    )

    Row(
        modifier = modifier
            .clip(CircleShape)
            .selectable(
                selected = selected,
                onClick = onClick,
                role = Role.RadioButton
            )
            .padding(horizontal = AppTheme.content.spacing.medium),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        AnimatedVisibility(
            visible = selected,
            enter = fadeIn(tween(150)) + expandHorizontally(tween(150)),
            exit = fadeOut(tween(120)) + shrinkHorizontally(tween(120))
        ) {
            Icon(
                imageVector = Icons.Rounded.Check,
                contentDescription = null,
                modifier = Modifier
                    .padding(end = 6.dp)
                    .size(AppTheme.content.iconSizes.small),
                tint = contentColor
            )
        }

        Text(
            text = label,
            style = AppTheme.typography.labelLarge.copy(
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
            ),
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

private fun ThemeMode.labelRes(): Int = when (this) {
    ThemeMode.SYSTEM -> R.string.theme_mode_system
    ThemeMode.LIGHT -> R.string.theme_mode_light
    ThemeMode.DARK -> R.string.theme_mode_dark
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Composable
private fun ThemeSelectorCardPreview() {
    AppTheme {
        Box(
            modifier = Modifier
                .background(AppTheme.colors.background)
                .padding(AppTheme.content.spacing.large)
        ) {
            ThemeSelectorCard(
                selectedThemeMode = ThemeMode.DARK,
                onThemeModeSelected = {}
            )
        }
    }
}
