package com.darius.aiobservatory.common.extensions

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.darius.aiobservatory.app_theme.AppTheme

fun Modifier.conditional(
    condition: Boolean,
    modifier: () -> Modifier
): Modifier {
    return if (condition) {
        this.then(modifier())
    } else {
        this
    }
}

fun Modifier.shimmerEffect(
    baseColor: Color? = null,
    highlightColor: Color? = null
): Modifier = composed {
    val resolvedBase = baseColor ?: AppTheme.colors.surfaceContainerHighest
    val resolvedHighlight = highlightColor ?: AppTheme.colors.onSurface.copy(alpha = 0.08f)
    val shimmerColors = listOf(
        resolvedBase,
        compositeHighlight(resolvedBase, resolvedHighlight),
        resolvedBase
    )

    val transition = rememberInfiniteTransition(label = "shimmer")
    val translateX by transition.animateFloat(
        initialValue = -600f,
        targetValue = 1200f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer_translate"
    )

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset(x = translateX, y = 0f),
        end = Offset(x = translateX + 400f, y = 200f)
    )

    background(brush = brush)
}

private fun compositeHighlight(base: Color, overlay: Color): Color {
    val alpha = overlay.alpha
    val invAlpha = 1f - alpha
    return Color(
        red = overlay.red * alpha + base.red * invAlpha,
        green = overlay.green * alpha + base.green * invAlpha,
        blue = overlay.blue * alpha + base.blue * invAlpha,
        alpha = 1f
    )
}
