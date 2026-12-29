package com.darius.aiobservatory.presentation.components

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.darius.aiobservatory.R
import com.darius.aiobservatory.app_theme.AppTheme
import com.darius.aiobservatory.presentation.components.common.ShimmerPlaceholder

@Composable
fun NewsCard(
    modifier: Modifier = Modifier,
    title: String,
    source: String,
    updatedAt: String,
    imageUrl: String?,
    isLoading: Boolean,
    onClick: () -> Unit,
    onMoreClick: () -> Unit
) {
    val cardShape = RoundedCornerShape(20.dp)
    val spacing = AppTheme.content.spacing

    OutlinedCard(
        onClick = onClick,
        enabled = !isLoading,
        modifier = modifier.fillMaxWidth(),
        shape = cardShape,
        colors = CardDefaults.outlinedCardColors(
            containerColor = AppTheme.colors.surfaceContainer,
            contentColor = AppTheme.colors.onSurface,
            disabledContainerColor = AppTheme.colors.surfaceContainer,
            disabledContentColor = AppTheme.colors.onSurface
        ),
        border = BorderStroke(1.dp, AppTheme.colors.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(spacing.large),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (isLoading) {
                ShimmerPlaceholder(
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .height(24.dp),
                    shape = AppTheme.shapes.small
                )
            } else {
                Text(
                    text = title,
                    style = AppTheme.typography.titleLarge,
                    color = AppTheme.colors.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            if (isLoading) {
                ShimmerPlaceholder(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f),
                    shape = AppTheme.shapes.medium
                )
            } else {
                NewsCardImage(
                    imageUrl = imageUrl,
                    contentDescription = title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(spacing.medium)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(spacing.small)
                ) {
                    if (isLoading) {
                        ShimmerPlaceholder(
                            modifier = Modifier
                                .fillMaxWidth(0.35f)
                                .height(14.dp),
                            shape = AppTheme.shapes.extraSmall
                        )
                        ShimmerPlaceholder(
                            modifier = Modifier
                                .fillMaxWidth(0.5f)
                                .height(14.dp),
                            shape = AppTheme.shapes.extraSmall
                        )
                    } else {
                        Text(
                            text = source,
                            style = AppTheme.typography.bodySmall,
                            color = AppTheme.colors.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = updatedAt,
                            style = AppTheme.typography.bodySmall,
                            color = AppTheme.colors.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(AppTheme.colors.surfaceContainerHighest)
                        .clickable(
                            enabled = !isLoading,
                            role = Role.Button,
                            onClick = onMoreClick
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MoreVert,
                        contentDescription = stringResource(R.string.cd_more_options),
                        modifier = Modifier.size(AppTheme.content.iconSizes.small + 4.dp),
                        tint = if (isLoading) {
                            AppTheme.colors.onSurfaceVariant.copy(alpha = 0.38f)
                        } else {
                            AppTheme.colors.onSurface
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun NewsCardImage(
    imageUrl: String?,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    var isImageLoading by remember(imageUrl) { mutableStateOf(!imageUrl.isNullOrBlank()) }
    var isImageError by remember(imageUrl) { mutableStateOf(false) }

    Box(
        modifier = modifier
            .clip(AppTheme.shapes.medium)
            .background(AppTheme.colors.surfaceContainerHighest),
        contentAlignment = Alignment.Center
    ) {
        if (!imageUrl.isNullOrBlank() && !isImageError) {
            AsyncImage(
                model = imageUrl,
                contentDescription = contentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                onLoading = { isImageLoading = true },
                onSuccess = {
                    isImageLoading = false
                    isImageError = false
                },
                onError = {
                    isImageLoading = false
                    isImageError = true
                }
            )
            if (isImageLoading) {
                ShimmerPlaceholder(
                    modifier = Modifier.fillMaxSize(),
                    shape = AppTheme.shapes.medium
                )
            }
        } else {
            Icon(
                imageVector = Icons.Rounded.Category,
                contentDescription = null,
                modifier = Modifier.size(72.dp),
                tint = AppTheme.colors.onSurfaceVariant.copy(alpha = 0.45f)
            )
        }
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Composable
private fun NewsCardPreview() {
    AppTheme {
        Box(
            modifier = Modifier
                .background(AppTheme.colors.background)
                .padding(AppTheme.content.spacing.large)
        ) {
            NewsCard(
                title = "Title",
                source = "Source",
                updatedAt = "Updated today",
                imageUrl = null,
                isLoading = false,
                onClick = {},
                onMoreClick = {}
            )
        }
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Composable
private fun NewsCardLoadingPreview() {
    AppTheme {
        Box(
            modifier = Modifier
                .background(AppTheme.colors.background)
                .padding(AppTheme.content.spacing.large)
        ) {
            NewsCard(
                title = "Title",
                source = "Source",
                updatedAt = "Updated today",
                imageUrl = null,
                isLoading = true,
                onClick = {},
                onMoreClick = {}
            )
        }
    }
}
