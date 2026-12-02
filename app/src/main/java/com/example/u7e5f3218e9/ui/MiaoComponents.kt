package com.example.u7e5f3218e9.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.alpha
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.ButtonDefaults as M3ButtonDefaults
import androidx.compose.material3.Card as M3Card
import androidx.compose.material3.CardDefaults as M3CardDefaults
import androidx.compose.material3.DropdownMenu as M3DropdownMenu
import androidx.compose.material3.DropdownMenuItem as M3DropdownMenuItem
import androidx.compose.material3.Icon as M3Icon
import androidx.compose.material3.IconButton as M3IconButton
import androidx.compose.material3.MaterialTheme as M3Theme
import androidx.compose.material3.OutlinedTextField as M3OutlinedTextField
import androidx.compose.material3.Slider as M3Slider
import androidx.compose.material3.Switch as M3Switch
import androidx.compose.material3.Text as M3Text
import androidx.compose.material3.TextButton as M3TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import top.yukonga.miuix.kmp.basic.BasicComponent
import top.yukonga.miuix.kmp.basic.ButtonDefaults as MiuixButtonDefaults
import top.yukonga.miuix.kmp.basic.Card as MiuixCard
import top.yukonga.miuix.kmp.basic.CardDefaults as MiuixCardDefaults
import top.yukonga.miuix.kmp.basic.Icon as MiuixIcon
import top.yukonga.miuix.kmp.basic.IconButton as MiuixIconButton
import top.yukonga.miuix.kmp.basic.Text as MiuixText
import top.yukonga.miuix.kmp.basic.TextButton as MiuixTextButton
import top.yukonga.miuix.kmp.basic.TextField as MiuixTextField
import top.yukonga.miuix.kmp.preference.ArrowPreference
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.Back
import top.yukonga.miuix.kmp.preference.OverlayDropdownPreference
import top.yukonga.miuix.kmp.preference.SliderPreference
import top.yukonga.miuix.kmp.preference.SwitchPreference

@Composable
fun MiaoText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MiaoTheme.colors.onSurface,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    fontStyle: androidx.compose.ui.text.font.FontStyle? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
) {
    if (MiaoTheme.isMaterial3) {
        M3Text(
            text = text,
            modifier = modifier,
            color = color,
            fontSize = fontSize,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            fontStyle = fontStyle,
            textAlign = textAlign ?: TextAlign.Unspecified,
            lineHeight = lineHeight,
            maxLines = maxLines,
            overflow = overflow,
            style = M3Theme.typography.bodyLarge,
        )
    } else {
        MiuixText(
            text = text,
            modifier = modifier,
            color = color,
            fontSize = fontSize,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            fontStyle = fontStyle,
            textAlign = textAlign ?: TextAlign.Unspecified,
            lineHeight = lineHeight,
            maxLines = maxLines,
            overflow = overflow,
        )
    }
}

@Composable
fun MiaoIcon(
    imageVector: ImageVector,
    contentDescription: String? = null,
    modifier: Modifier = Modifier,
    tint: Color = MiaoTheme.colors.onSurface,
) {
    if (MiaoTheme.isMaterial3) {
        M3Icon(imageVector, contentDescription, modifier, tint)
    } else {
        MiuixIcon(imageVector, contentDescription, modifier, tint)
    }
}

@Composable
fun MiaoIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    if (MiaoTheme.isMaterial3) {
        M3IconButton(onClick = onClick, modifier = modifier, content = content)
    } else {
        MiuixIconButton(onClick = onClick, modifier = modifier, content = content)
    }
}

@Composable
fun MiaoTextButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    primary: Boolean = false,
) {
    if (MiaoTheme.isMaterial3) {
        M3TextButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            colors = if (primary) {
                M3ButtonDefaults.textButtonColors(
                    containerColor = MiaoTheme.colors.primaryContainer,
                    contentColor = MiaoTheme.colors.onPrimaryContainer,
                )
            } else {
                M3ButtonDefaults.textButtonColors()
            },
        ) {
            MiaoText(text, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        }
    } else {
        MiuixTextButton(
            text = text,
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            colors = if (primary) MiuixButtonDefaults.textButtonColorsPrimary() else MiuixButtonDefaults.textButtonColors(),
        )
    }
}

@Composable
fun MiaoTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    minLines: Int = 1,
    maxLines: Int = Int.MAX_VALUE,
) {
    if (MiaoTheme.isMaterial3) {
        M3OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            label = label?.let { { MiaoText(it) } },
            minLines = minLines,
            maxLines = maxLines,
            singleLine = maxLines == 1,
            shape = RoundedCornerShape(18.dp),
        )
    } else {
        MiuixTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            label = label.orEmpty(),
            minLines = minLines,
            maxLines = maxLines,
        )
    }
}

@Composable
fun MiaoCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    insideMargin: PaddingValues = PaddingValues(16.dp),
    containerColor: Color? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val glass = containerColor == null && MiaoGlass.active && LocalGlassBackdrop.current != null
    val cornerRadius = if (glass) MiaoGlass.params.cornerRadius else if (MiaoTheme.isMaterial3) 24.dp else 28.dp
    val shape = RoundedCornerShape(cornerRadius)
    val glassModifier = if (glass) {
        Modifier.miaoGlass(
            shape = shape,
            tint = MiaoTheme.colors.surfaceContainer,
            backdrop = LocalGlassBackdrop.current,
        )
    } else {
        Modifier
    }
    if (MiaoTheme.isMaterial3) {
        if (onClick != null) {
            M3Card(
                onClick = onClick,
                modifier = modifier.then(glassModifier).clip(shape),
                shape = shape,
                colors = M3CardDefaults.cardColors(
                    containerColor = if (glass) Color.Transparent else containerColor ?: MiaoTheme.colors.surfaceContainer,
                ),
                elevation = M3CardDefaults.cardElevation(defaultElevation = 0.dp),
            ) {
                Column(Modifier.padding(insideMargin), content = content)
            }
        } else {
            M3Card(
                modifier = modifier.then(glassModifier).clip(shape),
                shape = shape,
                colors = M3CardDefaults.cardColors(
                    containerColor = if (glass) Color.Transparent else containerColor ?: MiaoTheme.colors.surfaceContainer,
                ),
                elevation = M3CardDefaults.cardElevation(defaultElevation = 0.dp),
            ) {
                Column(Modifier.padding(insideMargin), content = content)
            }
        }
    } else {
        if (onClick != null) {
            MiuixCard(
                modifier = modifier.then(glassModifier).clip(shape),
                cornerRadius = cornerRadius,
                insideMargin = insideMargin,
                colors = MiuixCardDefaults.defaultColors(
                    color = if (glass) Color.Transparent else containerColor ?: MiaoTheme.colors.surfaceContainer,
                ),
                onClick = onClick,
                content = content,
            )
        } else {
            MiuixCard(
                modifier = modifier.then(glassModifier).clip(shape),
                cornerRadius = cornerRadius,
                insideMargin = insideMargin,
                colors = MiuixCardDefaults.defaultColors(
                    color = if (glass) Color.Transparent else containerColor ?: MiaoTheme.colors.surfaceContainer,
                ),
                content = content,
            )
        }
    }
}

@Composable
fun MiaoSwitchRow(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    title: String,
    summary: String? = null,
    startAction: @Composable () -> Unit = {},
    enabled: Boolean = true,
) {
    val rowAlpha = if (enabled) 1f else 0.38f
    if (MiaoTheme.isMaterial3) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .alpha(rowAlpha)
                .clickable(enabled = enabled) { onCheckedChange(!checked) }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.padding(end = 12.dp)) { startAction() }
            Column(modifier = Modifier.weight(1f)) {
                MiaoText(title, fontSize = 16.sp)
                if (!summary.isNullOrBlank()) {
                    Spacer(Modifier.height(2.dp))
                    MiaoText(summary, fontSize = 13.sp, color = MiaoTheme.colors.onSurfaceVariant)
                }
            }
            M3Switch(checked = checked, onCheckedChange = onCheckedChange, enabled = enabled)
        }
    } else {
        SwitchPreference(
            checked = checked,
            onCheckedChange = onCheckedChange,
            title = title,
            summary = summary,
            startAction = startAction,
            modifier = Modifier.alpha(rowAlpha),
            enabled = enabled,
        )
    }
}

@Composable
fun MiaoArrowRow(
    title: String,
    onClick: () -> Unit,
    summary: String? = null,
    startAction: @Composable () -> Unit = {},
    enabled: Boolean = true,
) {
    val rowAlpha = if (enabled) 1f else 0.38f
    if (MiaoTheme.isMaterial3) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .alpha(rowAlpha)
                .clickable(enabled = enabled, onClick = onClick)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.padding(end = 12.dp)) { startAction() }
            Column(modifier = Modifier.weight(1f)) {
                MiaoText(title, fontSize = 16.sp)
                if (!summary.isNullOrBlank()) {
                    Spacer(Modifier.height(2.dp))
                    MiaoText(summary, fontSize = 13.sp, color = MiaoTheme.colors.onSurfaceVariant)
                }
            }
            M3Icon(
                Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = null,
                tint = MiaoTheme.colors.onSurfaceVariant,
            )
        }
    } else {
        ArrowPreference(
            title = title,
            summary = summary,
            startAction = startAction,
            modifier = Modifier.alpha(rowAlpha),
            enabled = enabled,
            onClick = onClick,
        )
    }
}

@Composable
fun MiaoDropdownRow(
    title: String,
    items: List<String>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    summary: String? = null,
    startAction: @Composable () -> Unit = {},
) {
    if (MiaoTheme.isMaterial3) {
        var expanded by remember { mutableStateOf(false) }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.padding(end = 12.dp)) { startAction() }
            Column(modifier = Modifier.weight(1f)) {
                MiaoText(title, fontSize = 16.sp)
                if (!summary.isNullOrBlank()) {
                    Spacer(Modifier.height(2.dp))
                    MiaoText(summary, fontSize = 13.sp, color = MiaoTheme.colors.onSurfaceVariant)
                }
            }
            Box {
                Row(
                    modifier = Modifier.padding(start = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    MiaoText(
                        text = items.getOrElse(selectedIndex.coerceIn(0, items.lastIndex)) { "" },
                        fontSize = 14.sp,
                        color = MiaoTheme.colors.primary,
                    )
                    M3Icon(
                        Icons.Rounded.ExpandMore,
                        contentDescription = null,
                        tint = MiaoTheme.colors.onSurfaceVariant,
                    )
                }
                M3DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier.widthIn(min = 180.dp),
                    shape = RoundedCornerShape(18.dp),
                ) {
                    items.forEachIndexed { index, item ->
                        M3DropdownMenuItem(
                            text = { MiaoText(item, fontSize = 15.sp) },
                            onClick = {
                                expanded = false
                                onSelectedIndexChange(index)
                            },
                            trailingIcon = if (index == selectedIndex) {
                                { M3Icon(Icons.Rounded.Check, contentDescription = null, tint = MiaoTheme.colors.primary) }
                            } else {
                                null
                            },
                        )
                    }
                }
            }
        }
    } else {
        OverlayDropdownPreference(
            items = items,
            selectedIndex = selectedIndex,
            title = title,
            summary = summary,
            startAction = startAction,
            onSelectedIndexChange = onSelectedIndexChange,
        )
    }
}

@Composable
fun MiaoSliderRow(
    value: Float,
    onValueChange: (Float) -> Unit,
    title: String,
    valueText: String,
    valueRange: ClosedFloatingPointRange<Float>,
    startAction: @Composable () -> Unit = {},
) {
    if (MiaoTheme.isMaterial3) {
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.padding(end = 12.dp)) { startAction() }
                MiaoText(title, modifier = Modifier.weight(1f), fontSize = 15.sp)
                MiaoText(valueText, fontSize = 13.sp, color = MiaoTheme.colors.primary)
            }
            M3Slider(value = value, onValueChange = onValueChange, valueRange = valueRange)
        }
    } else {
        SliderPreference(
            value = value,
            onValueChange = onValueChange,
            title = title,
            valueText = valueText,
            valueRange = valueRange,
            startAction = startAction,
        )
    }
}

@Composable
fun MiaoBasicRow(
    title: String,
    summary: String? = null,
    startAction: @Composable () -> Unit = {},
    onClick: (() -> Unit)? = null,
) {
    if (MiaoTheme.isMaterial3) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.padding(end = 12.dp)) { startAction() }
            Column(modifier = Modifier.weight(1f)) {
                MiaoText(title, fontSize = 16.sp)
                if (!summary.isNullOrBlank()) {
                    Spacer(Modifier.height(2.dp))
                    MiaoText(summary, fontSize = 13.sp, color = MiaoTheme.colors.onSurfaceVariant)
                }
            }
        }
    } else {
        BasicComponent(
            title = title,
            summary = summary,
            startAction = startAction,
        )
    }
}

@Composable
fun MiaoSectionHeader(text: String) {
    MiaoText(
        text = text,
        modifier = Modifier.padding(start = 14.dp, bottom = 6.dp),
        fontSize = 13.sp,
        fontWeight = FontWeight.Medium,
        color = MiaoTheme.colors.onSurfaceVariant,
    )
}

@Composable
fun MiaoDivider() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(1.dp)
            .background(MiaoTheme.colors.dividerLine.copy(alpha = 0.45f)),
    )
}

@Composable
fun MiaoBackButton(onClick: () -> Unit) {
    MiaoIconButton(onClick = onClick) {
        if (MiaoTheme.isMaterial3) {
            M3Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回", tint = MiaoTheme.colors.onSurface)
        } else {
            MiaoIcon(
                imageVector = MiuixIcons.Back,
                contentDescription = "返回",
                modifier = Modifier.size(24.dp),
                tint = MiaoTheme.colors.onSurface,
            )
        }
    }
}
