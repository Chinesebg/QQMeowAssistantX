package com.example.u7e5f3218e9.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.u7e5f3218e9.R
import com.example.u7e5f3218e9.config.AppConfig

@Composable
internal fun PrivacyPage(
    config: AppConfig,
    onBack: () -> Unit,
) {
    val items = listOf(
        PermissionRow(
            name = stringResource(R.string.privacy_perm_accessibility),
            fullName = stringResource(R.string.privacy_perm_accessibility_full),
            purpose = stringResource(R.string.privacy_perm_accessibility_purpose),
            highlight = true,
        ),
        PermissionRow(
            name = stringResource(R.string.privacy_perm_internet),
            fullName = stringResource(R.string.privacy_perm_internet_full),
            purpose = stringResource(R.string.privacy_perm_internet_purpose),
            highlight = true,
        ),
        PermissionRow(
            name = stringResource(R.string.privacy_perm_overlay),
            fullName = stringResource(R.string.privacy_perm_overlay_full),
            purpose = stringResource(R.string.privacy_perm_overlay_purpose),
            highlight = false,
        ),
        PermissionRow(
            name = stringResource(R.string.privacy_perm_shizuku),
            fullName = stringResource(R.string.privacy_perm_shizuku_full),
            purpose = stringResource(R.string.privacy_perm_shizuku_purpose),
            highlight = false,
        ),
    )
    MiaoPage(
        title = R.string.settings_privacy,
        bottomInnerPadding = 0.dp,
        transparentBackground = config.backgroundUri.isNotEmpty(),
        navigationIcon = { MiaoBackButton(onBack) },
    ) {
        item {
            MiaoCard(
                modifier = Modifier.fillMaxWidth(),
                insideMargin = PaddingValues(20.dp),
            ) {
                MiaoText(
                    text = stringResource(R.string.privacy_intro),
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                    color = MiaoTheme.colors.onSurfaceVariant,
                )
            }
            Spacer(Modifier.height(12.dp))
            MiaoCard(
                modifier = Modifier.fillMaxWidth(),
                insideMargin = PaddingValues(0.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                ) {
                    MiaoText(
                        text = stringResource(R.string.privacy_col_permission),
                        modifier = Modifier.weight(1f),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MiaoTheme.colors.onSurfaceVariant,
                    )
                    Spacer(Modifier.width(12.dp))
                    MiaoText(
                        text = stringResource(R.string.privacy_col_purpose),
                        modifier = Modifier.weight(1f),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MiaoTheme.colors.onSurfaceVariant,
                    )
                }
                MiaoDivider()
                items.forEachIndexed { index, item ->
                    PermissionRowView(item)
                    if (index != items.lastIndex) MiaoDivider()
                }
            }
        }
    }
}

private data class PermissionRow(
    val name: String,
    val fullName: String,
    val purpose: String,
    val highlight: Boolean,
)

@Composable
private fun PermissionRowView(item: PermissionRow) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 13.dp),
    ) {
        Column(modifier = Modifier.weight(1f)) {
            MiaoText(
                text = item.name,
                fontSize = 15.sp,
                fontWeight = if (item.highlight) FontWeight.SemiBold else FontWeight.Normal,
                color = if (item.highlight) MiaoTheme.colors.error else MiaoTheme.colors.onSurface,
            )
            Spacer(Modifier.height(3.dp))
            MiaoText(
                text = item.fullName,
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                lineHeight = 14.sp,
                color = MiaoTheme.colors.onSurfaceVariant,
            )
        }
        Spacer(Modifier.width(12.dp))
        MiaoText(
            text = item.purpose,
            modifier = Modifier.weight(1f),
            fontSize = 12.sp,
            lineHeight = 17.sp,
            color = MiaoTheme.colors.onSurfaceVariant,
        )
    }
}
