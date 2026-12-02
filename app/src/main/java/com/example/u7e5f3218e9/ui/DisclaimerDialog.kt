package com.example.u7e5f3218e9.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.u7e5f3218e9.R

/** Blocking first-run gate; it stays in the Activity window so it cannot be dismissed outside. */
@Composable
internal fun DisclaimerDialog(
    show: Boolean,
    onAgree: () -> Unit,
    onDisagree: () -> Unit,
) {
    if (!show) return
    BackHandler(enabled = true) {}
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.42f))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = {},
            ),
        contentAlignment = Alignment.Center,
    ) {
        MiaoCard(
            modifier = Modifier
                .padding(horizontal = 22.dp)
                .fillMaxWidth(),
            insideMargin = PaddingValues(20.dp),
            containerColor = MiaoTheme.colors.surface,
        ) {
            MiaoText(
                text = stringResource(R.string.disclaimer_title),
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(12.dp))
            Column(
                modifier = Modifier
                    .height(380.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                MiaoText(
                    text = stringResource(R.string.disclaimer_message_plain),
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    color = MiaoTheme.colors.onSurfaceVariant,
                )
            }
            Spacer(Modifier.height(14.dp))
            MiaoTextButton(
                text = stringResource(R.string.disclaimer_agree),
                onClick = onAgree,
                modifier = Modifier.fillMaxWidth(),
                primary = true,
            )
            Spacer(Modifier.height(6.dp))
            MiaoTextButton(
                text = stringResource(R.string.disclaimer_disagree),
                onClick = onDisagree,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
