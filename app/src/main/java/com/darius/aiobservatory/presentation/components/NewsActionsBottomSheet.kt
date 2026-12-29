package com.darius.aiobservatory.presentation.components

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.darius.aiobservatory.R
import com.darius.aiobservatory.app_theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsActionsBottomSheet(
    onDismissRequest: () -> Unit,
    onShareClick: () -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        containerColor = AppTheme.colors.surfaceContainerLow,
        contentColor = AppTheme.colors.onSurface,
        dragHandle = { BottomSheetDefaults.DragHandle() }
    ) {
        NewsActionsBottomSheetContent(
            onShareClick = onShareClick,
            onSaveClick = onSaveClick
        )
    }
}

@Composable
private fun NewsActionsBottomSheetContent(
    onShareClick: () -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = AppTheme.content.spacing

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = spacing.large)
    ) {
        BottomSheetActionRow(
            icon = Icons.Outlined.Share,
            label = stringResource(R.string.action_share_news),
            onClick = onShareClick
        )
        BottomSheetActionRow(
            icon = Icons.Outlined.BookmarkBorder,
            label = stringResource(R.string.action_save_for_later),
            onClick = onSaveClick
        )
    }
}

@Composable
private fun BottomSheetActionRow(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = AppTheme.content.spacing

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = spacing.extraLarge, vertical = spacing.large),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(spacing.extraLarge)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(AppTheme.content.iconSizes.medium),
            tint = AppTheme.colors.onSurface
        )
        Text(
            text = label,
            style = AppTheme.typography.bodyLarge,
            color = AppTheme.colors.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Composable
private fun NewsActionsBottomSheetPreview() {
    AppTheme {
        Surface(
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            color = AppTheme.colors.surfaceContainerLow,
            contentColor = AppTheme.colors.onSurface
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                NewsActionsBottomSheetContent(
                    onShareClick = {},
                    onSaveClick = {}
                )
            }
        }
    }
}
