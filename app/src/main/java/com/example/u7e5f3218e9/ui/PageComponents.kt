package com.example.u7e5f3218e9.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBar as M3TopAppBar
import androidx.compose.material3.TopAppBarDefaults as M3TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.u7e5f3218e9.R
import top.yukonga.miuix.kmp.basic.SmallTopAppBar
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.blur.LayerBackdrop
import top.yukonga.miuix.kmp.blur.layerBackdrop
import top.yukonga.miuix.kmp.blur.rememberLayerBackdrop
import com.example.u7e5f3218e9.ui.liquid.rememberCombinedBackdrop

private val MiaoPageHorizontalPadding = 12.dp
private val MiaoPageBottomGap = 16.dp

@Composable
internal fun MiaoPage(
    @StringRes title: Int,
    bottomInnerPadding: Dp,
    transparentBackground: Boolean = false,
    onScrollDown: (Boolean) -> Unit = {},
    navigationIcon: @Composable () -> Unit = {},
    content: LazyListScope.() -> Unit,
) {
    val currentOnScrollDown by rememberUpdatedState(onScrollDown)
    val scrollThreshold = with(LocalDensity.current) { 18.dp.toPx() }
    val scrollConnection = remember(scrollThreshold) {
        var accumulated = 0f
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                val dy = available.y
                if (dy == 0f) return Offset.Zero
                accumulated = (accumulated + dy).coerceIn(-scrollThreshold, scrollThreshold)
                if (accumulated <= -scrollThreshold) {
                    accumulated = 0f
                    currentOnScrollDown(true)
                } else if (accumulated >= scrollThreshold) {
                    accumulated = 0f
                    currentOnScrollDown(false)
                }
                return Offset.Zero
            }
        }
    }

    val statusTop = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    val barContentHeight = if (MiaoTheme.isMaterial3) 64.dp else 56.dp
    val barTotalHeight = statusTop + barContentHeight
    val glassActive = MiaoGlass.active
    val backgroundBackdrop = LocalGlassBackdrop.current
    val contentBackdropColor = MiaoTheme.colors.background
    val contentBackdrop = if (glassActive) {
        rememberLayerBackdrop {
            if (backgroundBackdrop == null) drawRect(contentBackdropColor)
            drawContent()
        }
    } else {
        null
    }
    val glassBackdrop: Backdrop? = when {
        backgroundBackdrop != null && contentBackdrop != null ->
            rememberCombinedBackdrop(backgroundBackdrop, contentBackdrop)
        else -> contentBackdrop ?: backgroundBackdrop
    }

    val listState = rememberLazyListState()
    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .then(if (contentBackdrop != null) Modifier.layerBackdrop(contentBackdrop) else Modifier),
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .nestedScroll(scrollConnection)
                    .padding(horizontal = MiaoPageHorizontalPadding),
                contentPadding = PaddingValues(
                    top = barTotalHeight + 8.dp,
                    bottom = bottomInnerPadding + MiaoPageBottomGap,
                ),
                verticalArrangement = Arrangement.Top,
            ) {
                item { Spacer(Modifier.height(4.dp)) }
                content()
            }
        }

        MiaoTopBar(
            title = title,
            statusTop = statusTop,
            barContentHeight = barContentHeight,
            backdrop = glassBackdrop,
            navigationIcon = navigationIcon,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MiaoTopBar(
    @StringRes title: Int,
    statusTop: Dp,
    barContentHeight: Dp,
    backdrop: Backdrop?,
    navigationIcon: @Composable () -> Unit,
) {
    val glassActive = MiaoGlass.active && backdrop != null
    val barColor = MiaoTheme.colors.surface
    val modifier = if (glassActive) {
        Modifier.miaoGlassBar(
            tint = barColor,
            backdrop = backdrop,
            shape = RoundedCornerShape(0.dp),
            blurRadius = 28.dp,
        )
    } else {
        Modifier.background(barColor)
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(statusTop + barContentHeight)
            .then(modifier),
    ) {
        if (MiaoTheme.isMaterial3) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = statusTop)
                    .height(barContentHeight),
            ) {
                M3TopAppBar(
                    title = {
                        MiaoText(
                            text = stringResource(title),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MiaoTheme.colors.onSurface,
                        )
                    },
                    navigationIcon = navigationIcon,
                    colors = M3TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        scrolledContainerColor = Color.Transparent,
                    ),
                    windowInsets = WindowInsets(0, 0, 0, 0),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        } else {
            // SmallTopAppBar always applies the top system-bar inset internally, even
            // when defaultWindowInsetsPadding is false. Give it the full bar height
            // (status bar + content) instead of padding the container ourselves, or the
            // title is pushed into a double inset and gets vertically clipped.
            Box(modifier = Modifier.fillMaxSize()) {
                SmallTopAppBar(
                    title = stringResource(title),
                    color = Color.Transparent,
                    navigationIcon = navigationIcon,
                    defaultWindowInsetsPadding = false,
                )
            }
        }
    }
}

@Composable
internal fun PreferenceIcon(icon: androidx.compose.ui.graphics.vector.ImageVector) {
    MiaoIcon(
        imageVector = icon,
        contentDescription = null,
        modifier = Modifier
            .padding(end = 6.dp)
            .size(24.dp),
        tint = MiaoTheme.colors.onSurfaceVariant,
    )
}

@Composable
internal fun EditorDialog(
    show: Boolean,
    title: String,
    summary: String,
    initialValue: String,
    minLines: Int,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit,
) {
    var value by remember(show, initialValue) { mutableStateOf(initialValue) }
    MiaoDialog(
        show = show,
        title = title,
        summary = summary,
        onDismissRequest = onDismiss,
    ) {
        MiaoTextField(
            value = value,
            onValueChange = { value = it },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 360.dp),
            minLines = minLines,
            maxLines = 14,
        )
        Spacer(Modifier.height(18.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            MiaoTextButton(
                text = stringResource(R.string.cancel),
                onClick = onDismiss,
                modifier = Modifier.weight(1f),
            )
            Spacer(Modifier.width(20.dp))
            MiaoTextButton(
                text = stringResource(R.string.save),
                onClick = { onSave(value) },
                modifier = Modifier.weight(1f),
                primary = true,
            )
        }
    }
}
