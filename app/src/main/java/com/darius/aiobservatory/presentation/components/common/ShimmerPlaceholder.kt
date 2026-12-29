package com.darius.aiobservatory.presentation.components.common

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import com.darius.aiobservatory.app_theme.AppTheme
import com.darius.aiobservatory.common.extensions.shimmerEffect

@Composable
fun ShimmerPlaceholder(
    modifier: Modifier = Modifier,
    shape: Shape = AppTheme.shapes.small
) {
    Box(
        modifier = modifier
            .clip(shape)
            .shimmerEffect()
    )
}
