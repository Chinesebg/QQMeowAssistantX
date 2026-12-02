package com.example.u7e5f3218e9.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.u7e5f3218e9.R
import com.example.u7e5f3218e9.config.AppConfig

@Composable
internal fun MaintainersPage(
    config: AppConfig,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    var showImage by remember { mutableStateOf(false) }

    MiaoPage(
        title = R.string.maintainers,
        bottomInnerPadding = 0.dp,
        transparentBackground = config.backgroundUri.isNotEmpty(),
        navigationIcon = { MiaoBackButton(onBack) },
    ) {
        item {
            MiaoCard(modifier = Modifier.fillMaxWidth()) {
                MiaoArrowRow(
                    title = "Chinesebg",
                    summary = "GitHub",
                    startAction = { PreferenceIcon(Icons.Rounded.Info) },
                    onClick = {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/Chinesebg")))
                    },
                )
                MiaoArrowRow(
                    title = stringResource(R.string.about_contrib_do_not),
                    summary = stringResource(R.string.about_contrib_do_not),
                    startAction = { PreferenceIcon(Icons.Rounded.Person) },
                    onClick = { showImage = true },
                )
            }
        }
    }

    MiaoDialog(
        show = showImage,
        title = stringResource(R.string.about_contrib_do_not),
        onDismissRequest = { showImage = false },
        maxBodyHeight = 420.dp,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            contentAlignment = Alignment.Center,
        ) {
            MiaoIcon(
                imageVector = Icons.Rounded.Person,
                contentDescription = null,
                modifier = Modifier.size(96.dp),
                tint = MiaoTheme.colors.onSurfaceVariant.copy(alpha = 0.55f),
            )
        }
        Spacer(Modifier.height(12.dp))
        MiaoTextButton(
            text = stringResource(R.string.close),
            onClick = { showImage = false },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
