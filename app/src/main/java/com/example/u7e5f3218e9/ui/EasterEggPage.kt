package com.example.u7e5f3218e9.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.u7e5f3218e9.R
import com.example.u7e5f3218e9.config.AppConfig

@Composable
internal fun EasterEggPage(
    config: AppConfig,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    val text = remember {
        val candidates = listOf(
            R.raw.easter_egg_zh,
            R.raw.easter_egg_en,
            R.raw.easter_egg_fr,
        )
        context.resources.openRawResource(candidates.random())
            .use { it.bufferedReader().readText() }
    }

    MiaoPage(
        title = R.string.easter_egg_title,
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
                    text = "ฅ^•ﻌ•^ฅ",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MiaoTheme.colors.primary,
                )
                Spacer(Modifier.height(4.dp))
                MiaoText(
                    text = stringResource(R.string.easter_egg_hint),
                    fontSize = 13.sp,
                    color = MiaoTheme.colors.onSurfaceVariant,
                )
                Spacer(Modifier.height(14.dp))
                SelectionContainer {
                    MiaoText(
                        text = text,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                    )
                }
            }
        }
    }
}
