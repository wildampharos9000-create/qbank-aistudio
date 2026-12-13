package com.example.ui.components

import android.graphics.Bitmap
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.repository.FigureLoadResult
import com.example.domain.FigureHelper
import com.example.domain.QuestionCard
import com.example.domain.SpacedRepetitionEngine
import com.example.domain.SrsState
import com.example.ui.theme.AnkiFlagColors
import com.example.ui.theme.DMSansFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.QBankTheme
import java.io.File

@Composable
fun HeroCardContainer(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val extras = QBankTheme.extras
    val heroShape = QBankTheme.shapes.heroCard
    val surfaceBg = MaterialTheme.colorScheme.surfaceContainerLow
    val primaryGlow = MaterialTheme.colorScheme.primary.copy(alpha = 0.22f)
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(heroShape)
            .drawBehind {
                drawRect(color = surfaceBg)
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(primaryGlow, Color.Transparent),
                        center = Offset(size.width * 0.92f, size.height * 0.08f),
                        radius = size.maxDimension * 0.72f,
                    ),
                )
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(extras.glowSecondary, Color.Transparent),
                        center = Offset(size.width * 0.08f, size.height * 0.95f),
                        radius = size.maxDimension * 0.58f,
                    ),
                )
            },
        color = Color.Transparent,
        shape = heroShape,
        border = BorderStroke(1.dp, extras.glassBorder),
    ) {
        Column(
            modifier = Modifier.padding(22.dp),
            content = content,
        )
    }
}

@Composable
fun TonalShortcutTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconBg: Color,
    iconFg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTagName: String = "",
) {
    val extras = QBankTheme.extras
    val reducedMotion = QBankTheme.reducedMotion
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val tileScale by animateFloatAsState(
        targetValue = if (pressed && !reducedMotion) 0.95f else 1f,
        animationSpec = if (reducedMotion) tween(0) else spring(
            dampingRatio = 0.72f,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "shortcut_tile_scale",
    )
    val iconScale by animateFloatAsState(
        targetValue = if (pressed && !reducedMotion) 1.09f else 1f,
        animationSpec = if (reducedMotion) tween(0) else spring(
            dampingRatio = 0.62f,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "shortcut_icon_scale",
    )
    val iconRotate by animateFloatAsState(
        targetValue = if (pressed && !reducedMotion) -5f else 0f,
        animationSpec = if (reducedMotion) tween(0) else spring(
            dampingRatio = 0.62f,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "shortcut_icon_rotate",
    )

    Surface(
        onClick = onClick,
        interactionSource = interactionSource,
        modifier = modifier
            .scale(tileScale)
            .heightIn(min = 116.dp)
            .then(if (testTagName.isNotEmpty()) Modifier.testTag(testTagName) else Modifier),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, extras.glassBorder),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .scale(iconScale)
                    .rotate(iconRotate)
                    .clip(QBankTheme.shapes.iconBadge)
                    .background(iconBg),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconFg,
                    modifier = Modifier.size(22.dp),
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (actionLabel != null && onAction != null) {
            TextButton(
                onClick = onAction,
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
            ) {
                Text(text = actionLabel, style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
fun StatusPill(
    text: String,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = containerColor,
        contentColor = contentColor,
        shape = CircleShape,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun EmptyStateBlock(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(28.dp),
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (action != null) {
                Spacer(Modifier.height(4.dp))
                action()
            }
        }
    }
}

@Composable
fun ContinueReadingCard(
    kicker: String,
    title: String,
    subtitle: String,
    progressFraction: Float? = null,
    progressLabel: String? = null,
    compact: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTagName: String = "",
) {
    Surface(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, QBankTheme.extras.glassBorder),
        modifier = modifier
            .fillMaxWidth()
            .then(if (testTagName.isNotEmpty()) Modifier.testTag(testTagName) else Modifier),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = if (compact) 12.dp else 16.dp),
            verticalArrangement = Arrangement.spacedBy(if (compact) 6.dp else 10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(if (compact) 38.dp else 44.dp)
                        .clip(QBankTheme.shapes.iconBadge)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = kicker,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(if (compact) 20.dp else 22.dp),
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = kicker.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Text(
                        text = title,
                        style = if (compact) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = if (compact) 1 else 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    if (subtitle.isNotBlank()) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = "Continue reading",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (progressFraction != null) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    LinearProgressIndicator(
                        progress = { progressFraction.coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(CircleShape),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    )
                    if (!progressLabel.isNullOrBlank()) {
                        Text(
                            text = progressLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}

/**
 * Single-line continue reading bar: Subject · Topic, slim progress track, percentage, and chevron.
 * Omits redundant board-group codes and multi-line chrome.
 */
@Composable
fun CompactContinueReadingBar(
    subject: String,
    topic: String,
    progressFraction: Float,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTagName: String = "",
) {
    val pct = (progressFraction.coerceIn(0f, 1f) * 100f).toInt()
    val label = buildString {
        if (subject.isNotBlank()) {
            append(subject)
            if (topic.isNotBlank()) append(" · ")
        }
        append(topic)
    }
    Surface(
        onClick = onClick,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, QBankTheme.extras.glassBorder),
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .then(if (testTagName.isNotEmpty()) Modifier.testTag(testTagName) else Modifier),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                contentDescription = "Continue reading",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            LinearProgressIndicator(
                progress = { progressFraction.coerceIn(0f, 1f) },
                modifier = Modifier
                    .width(48.dp)
                    .height(4.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            )
            Text(
                text = "$pct%",
                style = QBankTheme.mono.statValue,
                color = MaterialTheme.colorScheme.primary,
            )
            Icon(
                imageVector = Icons.Rounded.ChevronRight,
                contentDescription = "Open reading pack",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp),
            )
        }
    }
}

/**
 * Native Jetpack Compose Markdown renderer tailored for ME Board Exam notes & primers.
 * Supports H1/H2/H3, paragraphs, bold/italic/inline-code, bullet/numbered lists, callout quotes,
 * code blocks, tappable wiki links, and Markdown tables inside horizontal scrollable tonal cards.
 */
@Composable
fun MarkdownArticleView(
    markdown: String,
    fontSizeSp: Float,
    useSerif: Boolean,
    modifier: Modifier = Modifier,
    resolveLink: ((String) -> Boolean)? = null,
    onLinkClick: ((String) -> Unit)? = null,
    noteFolder: String = "",
    figureLoader: (suspend (folder: String, file: String, reqWidthPx: Int) -> FigureLoadResult)? = null,
    figureZoomLoader: (suspend (file: File, maxWidthPx: Int) -> Bitmap?)? = null,
) {
    val bodyFamily = if (useSerif) FontFamily.Serif else DMSansFamily
    val blocks = remember(markdown) { parseMarkdownBlocks(markdown) }
    val primary = MaterialTheme.colorScheme.primary
    val onSurface = MaterialTheme.colorScheme.onSurface
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
    val codeBg = MaterialTheme.colorScheme.surfaceContainerHigh

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        for (block in blocks) {
            when (block) {
                is MdBlock.Heading -> {
                    val size = when (block.level) {
                        1 -> (fontSizeSp + 8f).sp
                        2 -> (fontSizeSp + 4f).sp
                        else -> (fontSizeSp + 1.5f).sp
                    }
                    Text(
                        text = renderInline(block.text, primary, codeBg, resolveLink, onLinkClick),
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontSize = size,
                            lineHeight = (size.value + 7f).sp,
                            fontWeight = FontWeight.Bold,
                        ),
                        color = onSurface,
                        modifier = Modifier.padding(top = if (block.level <= 2) 10.dp else 4.dp),
                    )
                }
                is MdBlock.Paragraph -> {
                    Text(
                        text = renderInline(block.text, primary, codeBg, resolveLink, onLinkClick),
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontFamily = bodyFamily,
                            fontSize = fontSizeSp.sp,
                            lineHeight = (fontSizeSp * 1.58f).sp,
                        ),
                        color = onSurface,
                    )
                }
                is MdBlock.BulletList -> {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        block.items.forEach { item ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Text(
                                    text = "•",
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontSize = fontSizeSp.sp,
                                        fontWeight = FontWeight.Bold,
                                    ),
                                    color = primary,
                                )
                                Text(
                                    text = renderInline(item, primary, codeBg, resolveLink, onLinkClick),
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontFamily = bodyFamily,
                                        fontSize = fontSizeSp.sp,
                                        lineHeight = (fontSizeSp * 1.52f).sp,
                                    ),
                                    color = onSurface,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
                is MdBlock.OrderedList -> {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        block.items.forEach { (num, item) ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Text(
                                    text = "$num.",
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontSize = fontSizeSp.sp,
                                        fontWeight = FontWeight.SemiBold,
                                    ),
                                    color = primary,
                                )
                                Text(
                                    text = renderInline(item, primary, codeBg, resolveLink, onLinkClick),
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontFamily = bodyFamily,
                                        fontSize = fontSizeSp.sp,
                                        lineHeight = (fontSizeSp * 1.52f).sp,
                                    ),
                                    color = onSurface,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
                is MdBlock.Callout -> {
                    val extras = QBankTheme.extras
                    val accentColor = when (block.type) {
                        "tip", "hint", "success", "check", "done" -> extras.good
                        "warning", "caution", "attention" -> extras.warn
                        "important", "danger", "error", "bug" -> extras.bad
                        "info" -> extras.info
                        "question", "help", "faq" -> Color(0xFF9B6BFF)
                        "note", "quote", "cite" -> onSurfaceVariant
                        else -> primary
                    }
                    var expanded by remember(block) { mutableStateOf(block.defaultOpen) }
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Box(
                                modifier = Modifier
                                    .width(4.dp)
                                    .heightIn(min = 44.dp)
                                    .background(accentColor),
                            )
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .then(
                                            if (block.foldable) {
                                                Modifier.clickable { expanded = !expanded }
                                            } else Modifier,
                                        ),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text(
                                        text = renderInline(block.title, accentColor, codeBg, resolveLink, onLinkClick),
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                        ),
                                        color = accentColor,
                                        modifier = Modifier.weight(1f),
                                    )
                                    if (block.foldable) {
                                        Icon(
                                            imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                            contentDescription = if (expanded) "Collapse" else "Expand",
                                            tint = accentColor,
                                            modifier = Modifier.size(20.dp),
                                        )
                                    }
                                }
                                AnimatedVisibility(visible = !block.foldable || expanded) {
                                    if (block.body.isNotBlank()) {
                                        Text(
                                            text = renderInline(block.body, primary, codeBg, resolveLink, onLinkClick),
                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                fontFamily = bodyFamily,
                                                fontSize = (fontSizeSp - 0.5f).sp,
                                                lineHeight = (fontSizeSp * 1.5f).sp,
                                            ),
                                            color = onSurface,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                is MdBlock.Quote -> {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        shape = MaterialTheme.shapes.medium,
                    ) {
                        Row(modifier = Modifier.fillMaxWidth().padding(14.dp)) {
                            Box(
                                modifier = Modifier
                                    .width(3.dp)
                                    .heightIn(min = 24.dp)
                                    .clip(CircleShape)
                                    .background(primary),
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(
                                text = renderInline(block.text, primary, codeBg, resolveLink, onLinkClick),
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontFamily = bodyFamily,
                                    fontSize = (fontSizeSp - 0.5f).sp,
                                    lineHeight = (fontSizeSp * 1.5f).sp,
                                ),
                                color = onSurfaceVariant,
                            )
                        }
                    }
                }
                is MdBlock.CodeBlock -> {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        shape = MaterialTheme.shapes.medium,
                    ) {
                        Text(
                            text = block.code,
                            style = QBankTheme.mono.codeBlock.copy(
                                fontSize = (fontSizeSp - 2f).coerceAtLeast(12f).sp,
                                lineHeight = (fontSizeSp * 1.4f).sp,
                            ),
                            color = onSurface,
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState())
                                .padding(14.dp),
                        )
                    }
                }
                is MdBlock.Table -> {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = MaterialTheme.shapes.medium,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState())
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                block.headers.forEach { h ->
                                    Text(
                                        text = renderInline(h, primary, codeBg, resolveLink, onLinkClick),
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = primary,
                                        modifier = Modifier.width(148.dp),
                                    )
                                }
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            block.rows.forEachIndexed { rIdx, row ->
                                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                    row.forEach { cell ->
                                        Text(
                                            text = renderInline(cell, primary, codeBg, resolveLink, onLinkClick),
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                fontSize = (fontSizeSp - 2f).coerceAtLeast(12.5f).sp,
                                            ),
                                            color = onSurface,
                                            modifier = Modifier.width(148.dp),
                                        )
                                    }
                                }
                                if (rIdx < block.rows.lastIndex) {
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))
                                }
                            }
                        }
                    }
                }
                is MdBlock.Math -> {
                    val mathBg = MaterialTheme.colorScheme.surfaceContainer
                    Surface(
                        color = mathBg,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                        ) {
                            KaTeXFormulaBlock(
                                tex = block.tex,
                                fontSizeSp = fontSizeSp,
                                containerColor = mathBg,
                                contentColor = onSurface,
                            )
                        }
                    }
                }
                is MdBlock.Figure -> {
                    ReaderFigureCard(
                        folder = noteFolder,
                        file = block.file,
                        caption = block.caption,
                        figureLoader = figureLoader,
                        figureZoomLoader = figureZoomLoader,
                    )
                }
                MdBlock.Divider -> HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            }
        }
    }
}

private sealed interface MdBlock {
    data class Heading(val level: Int, val text: String) : MdBlock
    data class Paragraph(val text: String) : MdBlock
    data class BulletList(val items: List<String>) : MdBlock
    data class OrderedList(val items: List<Pair<Int, String>>) : MdBlock
    data class Callout(
        val type: String,
        val title: String,
        val foldable: Boolean,
        val defaultOpen: Boolean,
        val body: String,
    ) : MdBlock
    data class Quote(val text: String) : MdBlock
    data class CodeBlock(val code: String) : MdBlock
    data class Table(val headers: List<String>, val rows: List<List<String>>) : MdBlock
    data class Math(val tex: String) : MdBlock
    data class Figure(val file: String, val caption: String) : MdBlock
    data object Divider : MdBlock
}

private val ORDERED_PREFIX_RE = Regex("^(\\d+)\\.\\s+(.*)$")

private fun parseMarkdownBlocks(raw: String): List<MdBlock> {
    val lines = raw.replace("\r\n", "\n").lines()
    val out = mutableListOf<MdBlock>()
    var i = 0
    while (i < lines.size) {
        val line = lines[i]
        val trimmed = line.trim()
        val parsedFigures = if (trimmed.startsWith("![")) FigureHelper.parseFigureLine(trimmed) else emptyList()
        when {
            trimmed.isEmpty() -> i++
            trimmed.startsWith("$$") -> {
                // display math: $$ ... $$ on one line or spread over several
                val sb = StringBuilder(trimmed.removePrefix("$$"))
                i++
                if (!sb.trimEnd().endsWith("$$") || sb.isBlank()) {
                    while (i < lines.size) {
                        val t = lines[i].trim()
                        i++
                        sb.append('\n').append(t)
                        if (t.endsWith("$$")) break
                    }
                }
                val tex = sb.toString().trim().removeSuffix("$$").trim()
                if (tex.isNotEmpty()) out.add(MdBlock.Math(tex))
            }
            parsedFigures.isNotEmpty() -> {
                parsedFigures.forEach { fig ->
                    out.add(MdBlock.Figure(file = fig.file, caption = fig.caption))
                }
                i++
            }
            trimmed.startsWith("```") -> {
                i++
                val sb = StringBuilder()
                while (i < lines.size && !lines[i].trim().startsWith("```")) {
                    if (sb.isNotEmpty()) sb.append('\n')
                    sb.append(lines[i])
                    i++
                }
                if (i < lines.size) i++
                out.add(MdBlock.CodeBlock(sb.toString()))
            }
            trimmed == "---" || trimmed == "***" -> {
                out.add(MdBlock.Divider)
                i++
            }
            trimmed.startsWith("#") -> {
                val m = Regex("^(#{1,4})\\s+(.+)$").find(trimmed)
                if (m != null) {
                    out.add(MdBlock.Heading(m.groupValues[1].length.coerceAtMost(3), m.groupValues[2]))
                } else {
                    out.add(MdBlock.Paragraph(trimmed))
                }
                i++
            }
            trimmed.startsWith(">") -> {
                val qLines = mutableListOf<String>()
                while (i < lines.size && lines[i].trim().startsWith(">")) {
                    qLines.add(lines[i].trim().removePrefix(">").trim())
                    i++
                }
                val callout = Regex("^\\[!(\\w+)\\]([-+]?)\\s*(.*)$").find(qLines.firstOrNull().orEmpty())
                if (callout != null) {
                    val type = callout.groupValues[1].lowercase()
                    val fold = callout.groupValues[2]
                    val title = callout.groupValues[3].ifBlank {
                        type.replaceFirstChar { it.uppercase() }
                    }
                    val body = qLines.drop(1).filter { it.isNotBlank() }.joinToString("\n")
                    out.add(
                        MdBlock.Callout(
                            type = type,
                            title = title,
                            foldable = fold.isNotEmpty(),
                            defaultOpen = fold != "-",
                            body = body,
                        ),
                    )
                } else {
                    out.add(MdBlock.Quote(qLines.filter { it.isNotBlank() }.joinToString("\n")))
                }
            }
            trimmed.startsWith("|") && i + 1 < lines.size && lines[i + 1].trim().matches(Regex("^\\|?\\s*:?-+:?.*$")) -> {
                val headers = trimmed.trim('|').split('|').map { it.trim() }
                i += 2
                val rows = mutableListOf<List<String>>()
                while (i < lines.size && lines[i].trim().startsWith("|")) {
                    rows.add(lines[i].trim().trim('|').split('|').map { it.trim() })
                    i++
                }
                out.add(MdBlock.Table(headers, rows))
            }
            ORDERED_PREFIX_RE.matches(trimmed) -> {
                val items = mutableListOf<Pair<Int, String>>()
                while (i < lines.size) {
                    val m = ORDERED_PREFIX_RE.matchEntire(lines[i].trim()) ?: break
                    items.add((m.groupValues[1].toIntOrNull() ?: (items.size + 1)) to m.groupValues[2])
                    i++
                }
                out.add(MdBlock.OrderedList(items))
            }
            trimmed.startsWith("- ") || trimmed.startsWith("* ") -> {
                val items = mutableListOf<String>()
                while (i < lines.size) {
                    val t = lines[i].trim()
                    val bullet = when {
                        t.startsWith("- ") -> t.removePrefix("- ")
                        t.startsWith("* ") -> t.removePrefix("* ")
                        else -> null
                    }
                    if (bullet != null) {
                        items.add(bullet)
                        i++
                    } else break
                }
                out.add(MdBlock.BulletList(items))
            }
            else -> {
                val pLines = mutableListOf<String>()
                while (i < lines.size) {
                    val t = lines[i].trim()
                    if (t.isEmpty() || t.startsWith("#") || t.startsWith("```") ||
                        t.startsWith(">") || t.startsWith("- ") || t.startsWith("* ") ||
                        ORDERED_PREFIX_RE.matches(t) ||
                        t.startsWith("|") || t == "---" || t.startsWith("$$") || t.startsWith("![[")
                    ) break
                    pLines.add(t)
                    i++
                }
                out.add(MdBlock.Paragraph(pLines.joinToString(" ")))
            }
        }
    }
    return out
}

private fun renderInline(
    raw: String,
    accent: Color,
    codeBg: Color,
    resolveLink: ((String) -> Boolean)? = null,
    onLinkClick: ((String) -> Unit)? = null,
): AnnotatedString = markdownInline(raw, accent, codeBg, resolveLink, onLinkClick)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CardActionBottomSheet(
    card: QuestionCard,
    srsState: SrsState?,
    onDismiss: () -> Unit,
    onSetFlag: (Int) -> Unit,
    onToggleBury: () -> Unit,
    onToggleSuspend: () -> Unit,
    onSetDueDays: (Int) -> Unit,
    onResetSrs: () -> Unit,
    onEditCard: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val now = System.currentTimeMillis()
    val isBuried = srsState != null && srsState.buriedUntil > now
    val isSuspended = srsState?.suspended == true
    val activeFlag = srsState?.flagColor ?: 0

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = QBankTheme.shapes.bottomSheet,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Card Actions",
                    style = MaterialTheme.typography.titleLarge,
                )
                Text(
                    text = "${card.group} · ${card.subjectArea} · #${card.id}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            // Anki 7-color Flag Picker
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "FLAG COLOR",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    AnkiFlagColors.forEachIndexed { idx, (name, color) ->
                        val colorIdx = idx + 1
                        val selected = activeFlag == colorIdx
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(color.copy(alpha = if (selected) 1f else 0.24f))
                                .clickable { onSetFlag(colorIdx) }
                                .testTag("flag_color_$colorIdx"),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (selected) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = "$name flag selected",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp),
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Rounded.Flag,
                                    contentDescription = "$name flag",
                                    tint = color,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // Quick Due Date Reschedule Chips
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "DUE DATE",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    listOf(0 to "Today", 1 to "+1d", 3 to "+3d", 7 to "+7d", 30 to "+30d").forEach { (days, lbl) ->
                        Surface(
                            onClick = {
                                onSetDueDays(days)
                                onDismiss()
                            },
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            modifier = Modifier.heightIn(min = 40.dp),
                        ) {
                            Box(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(lbl, style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // Action Rows
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                SheetActionRow(
                    icon = Icons.Outlined.Edit,
                    title = "Edit card",
                    subtitle = if (card.edited) "Has local edits" else "",
                    onClick = {
                        onDismiss()
                        onEditCard()
                    },
                    testTag = "sheet_edit_card",
                )
                SheetActionRow(
                    icon = Icons.Outlined.VisibilityOff,
                    title = if (isBuried) "Unbury" else "Bury",
                    subtitle = if (isBuried) "" else "Until tomorrow",
                    onClick = {
                        onToggleBury()
                        onDismiss()
                    },
                    testTag = "sheet_bury_card",
                )
                SheetActionRow(
                    icon = Icons.Rounded.Block,
                    title = if (isSuspended) "Unsuspend" else "Suspend",
                    subtitle = "",
                    onClick = {
                        onToggleSuspend()
                        onDismiss()
                    },
                    testTag = "sheet_suspend_card",
                )
                SheetActionRow(
                    icon = Icons.Outlined.RestartAlt,
                    title = "Reset progress",
                    subtitle = "${SpacedRepetitionEngine.dueBadgeText(srsState, now)} · ${srsState?.reps ?: 0} reps · ${srsState?.lapses ?: 0} lapses",
                    onClick = {
                        onResetSrs()
                        onDismiss()
                    },
                    testTag = "sheet_reset_srs",
                )
                SheetActionRow(
                    icon = Icons.Outlined.Info,
                    title = "Card info",
                    subtitle = "${card.statusLabel}${if (card.source.isNotBlank()) " · ${card.source}" else ""}",
                    onClick = onDismiss,
                )
            }
        }
    }
}

@Composable
private fun SheetActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    testTag: String = "",
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .clickable(onClick = onClick)
            .heightIn(min = 50.dp)
            .padding(horizontal = 8.dp, vertical = 10.dp)
            .then(if (testTag.isNotEmpty()) Modifier.testTag(testTag) else Modifier),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(22.dp),
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.titleSmall)
            if (subtitle.isNotBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
