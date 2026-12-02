package com.example.u7e5f3218e9.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Policy
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.u7e5f3218e9.BuildConfig
import com.example.u7e5f3218e9.R
import com.example.u7e5f3218e9.config.AppConfig

@Composable
internal fun AboutPage(
    config: AppConfig,
    onBack: () -> Unit,
    onOpenLicenses: () -> Unit,
    onOpenMaintainers: () -> Unit,
) {
    MiaoPage(
        title = R.string.about,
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
                    text = stringResource(R.string.app_name),
                    fontSize = 20.sp,
                )
                Spacer(Modifier.height(4.dp))
                MiaoText(
                    text = stringResource(R.string.version_summary, BuildConfig.VERSION_NAME),
                    color = MiaoTheme.colors.onSurfaceVariant,
                    fontSize = 14.sp,
                )
                Spacer(Modifier.height(12.dp))
                MiaoText(
                    text = stringResource(R.string.about_description),
                    color = MiaoTheme.colors.onSurfaceVariant,
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                )
            }

            Spacer(Modifier.height(12.dp))
            MiaoCard(modifier = Modifier.fillMaxWidth()) {
                MiaoArrowRow(
                    title = "维护者",
                    summary = "Chinesebg / 己所不欲 勿施于人",
                    startAction = { PreferenceIcon(Icons.Rounded.Person) },
                    onClick = onOpenMaintainers,
                )
            }

            Spacer(Modifier.height(12.dp))
            MiaoCard(modifier = Modifier.fillMaxWidth()) {
                MiaoArrowRow(
                    title = stringResource(R.string.third_party_licenses),
                    summary = stringResource(R.string.third_party_licenses_summary),
                    startAction = { PreferenceIcon(Icons.Rounded.Policy) },
                    onClick = onOpenLicenses,
                )
            }
        }
    }
}
