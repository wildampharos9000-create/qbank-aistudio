package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.QBankTheme
import kotlin.math.roundToInt

enum class QBankButtonVariant {
    Primary,
    Secondary,
}

/**
 * Shared expressive pill button matching `reskin.css` `.btn` / `.btn-sec`:
 * - Pill shape, 50.dp min height, Plus Jakarta Sans weight 600
 * - Primary has soft accent-colored shadow (accent at 28%, ~12.dp blur/elevation)
 * - Press morphs scale to 0.96 and corners from pill (25.dp) to 18.dp with a spring (damping 0.7)
 * - Skips springs when system "remove animations" is enabled.
 */
@Composable
fun QBankButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: QBankButtonVariant = QBankButtonVariant.Primary,
    enabled: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(horizontal = 22.dp, vertical = 13.dp),
    content: @Composable RowScope.() -> Unit,
) {
    val reducedMotion = QBankTheme.reducedMotion
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val targetCorner = if (pressed && enabled) 18.dp else 25.dp
    val cornerRadius by animateDpAsState(
        targetValue = if (reducedMotion) 25.dp else targetCorner,
        animationSpec = if (reducedMotion) tween(0) else spring(
            dampingRatio = 0.7f,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "qbank_btn_corner",
    )
    val targetScale = if (pressed && enabled && !reducedMotion) 0.96f else 1f
    val scale by animateFloatAsState(
        targetValue = targetScale,
        animationSpec = if (reducedMotion) tween(0) else spring(
            dampingRatio = 0.7f,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "qbank_btn_scale",
    )

    val shape = RoundedCornerShape(cornerRadius)
    val isPrimary = variant == QBankButtonVariant.Primary
    val containerColor = when {
        !enabled -> MaterialTheme.colorScheme.surfaceContainerHighest
        isPrimary -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.primaryContainer
    }
    val contentColor = when {
        !enabled -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f)
        isPrimary -> MaterialTheme.colorScheme.onPrimary
        else -> MaterialTheme.colorScheme.primary
    }
    val shadowMod = if (isPrimary && enabled) {
        val accentShadow = MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)
        Modifier.shadow(
            elevation = if (pressed) 4.dp else 12.dp,
            shape = shape,
            ambientColor = accentShadow,
            spotColor = accentShadow,
            clip = false,
        )
    } else {
        Modifier
    }

    val buttonTextStyle = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = (-0.1).sp,
    )

    Surface(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interactionSource,
        shape = shape,
        color = containerColor,
        contentColor = contentColor,
        modifier = modifier
            .scale(scale)
            .then(shadowMod)
            .heightIn(min = 50.dp),
    ) {
        CompositionLocalProvider(LocalContentColor provides contentColor) {
            MaterialTheme(
                typography = MaterialTheme.typography.copy(labelLarge = buttonTextStyle),
            ) {
                Row(
                    modifier = Modifier.padding(contentPadding),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    content = content,
                )
            }
        }
    }
}

@Composable
fun QBankButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: QBankButtonVariant = QBankButtonVariant.Primary,
    enabled: Boolean = true,
    leadingIcon: ImageVector? = null,
) {
    QBankButton(
        onClick = onClick,
        modifier = modifier,
        variant = variant,
        enabled = enabled,
    ) {
        if (leadingIcon != null) {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                modifier = Modifier.size(19.dp),
            )
            Spacer(Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = TextStyle(
                fontFamily = PlusJakartaSansFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                lineHeight = 20.sp,
                letterSpacing = (-0.1).sp,
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

enum class ChoiceRowState {
    Neutral,
    Selected,
    Correct,
    Wrong,
    Dimmed,
}

/**
 * Expressive MCQ choice row matching `reskin.css` `.choice` / `.choice.ok` / `.choice.no`:
 * - 20.dp corners on surfaceContainerHigh (--bg3) with 28.dp circular letter badge
 * - Correct: good tint, 2.dp good border, filled good letter circle, pop scale (1 -> 1.03 -> 1)
 * - Wrong: bad tint, 2.dp bad border, filled bad letter circle, sideways nudge (±6.dp, 3 times)
 */
@Composable
fun ChoiceRow(
    letter: String,
    state: ChoiceRowState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    animateFeedback: Boolean = false,
    trailing: (@Composable () -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    val extras = QBankTheme.extras
    val reducedMotion = QBankTheme.reducedMotion
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val popScale = remember { Animatable(1f) }
    val shakeOffset = remember { Animatable(0f) }

    LaunchedEffect(state, animateFeedback, reducedMotion) {
        if (reducedMotion || !animateFeedback) {
            popScale.snapTo(1f)
            shakeOffset.snapTo(0f)
            return@LaunchedEffect
        }
        when (state) {
            ChoiceRowState.Correct -> {
                popScale.snapTo(1f)
                popScale.animateTo(
                    targetValue = 1f,
                    animationSpec = keyframes {
                        durationMillis = 360
                        1.03f at 140
                        1.0f at 360
                    },
                )
            }
            ChoiceRowState.Wrong -> {
                shakeOffset.snapTo(0f)
                shakeOffset.animateTo(
                    targetValue = 0f,
                    animationSpec = keyframes {
                        durationMillis = 360
                        -6f at 50
                        6f at 110
                        -6f at 170
                        6f at 230
                        -4f at 290
                        0f at 360
                    },
                )
            }
            else -> {
                popScale.snapTo(1f)
                shakeOffset.snapTo(0f)
            }
        }
    }

    val pressScale by animateFloatAsState(
        targetValue = if (pressed && enabled && !reducedMotion) 0.985f else 1f,
        animationSpec = if (reducedMotion) tween(0) else spring(
            dampingRatio = 0.72f,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "choice_press_scale",
    )

    val baseSurface = MaterialTheme.colorScheme.surfaceContainerLow
    val containerColor = when (state) {
        ChoiceRowState.Correct -> extras.good.copy(alpha = 0.16f).compositeOver(baseSurface)
        ChoiceRowState.Wrong -> extras.bad.copy(alpha = 0.15f).compositeOver(baseSurface)
        ChoiceRowState.Selected -> MaterialTheme.colorScheme.primaryContainer
        ChoiceRowState.Neutral, ChoiceRowState.Dimmed -> MaterialTheme.colorScheme.surfaceContainerHigh
    }
    val borderStroke = when (state) {
        ChoiceRowState.Correct -> BorderStroke(2.dp, extras.good)
        ChoiceRowState.Wrong -> BorderStroke(2.dp, extras.bad)
        ChoiceRowState.Selected -> BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
        ChoiceRowState.Neutral, ChoiceRowState.Dimmed -> BorderStroke(1.dp, extras.glassBorder)
    }
    val letterBg = when (state) {
        ChoiceRowState.Correct -> extras.good
        ChoiceRowState.Wrong -> extras.bad
        ChoiceRowState.Selected -> MaterialTheme.colorScheme.primary
        ChoiceRowState.Neutral, ChoiceRowState.Dimmed -> MaterialTheme.colorScheme.surfaceContainerLow
    }
    val letterFg = when (state) {
        ChoiceRowState.Correct -> extras.onGood
        ChoiceRowState.Wrong -> extras.onBad
        ChoiceRowState.Selected -> MaterialTheme.colorScheme.onPrimary
        ChoiceRowState.Neutral, ChoiceRowState.Dimmed -> MaterialTheme.colorScheme.primary
    }
    val rowAlpha = if (state == ChoiceRowState.Dimmed) 0.58f else 1f

    Surface(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interactionSource,
        shape = RoundedCornerShape(20.dp),
        color = containerColor,
        border = borderStroke,
        modifier = modifier
            .fillMaxWidth()
            .scale(popScale.value * pressScale)
            .offset { IntOffset(shakeOffset.value.dp.toPx().roundToInt(), 0) }
            .alpha(rowAlpha),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 54.dp)
                .padding(horizontal = 14.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(letterBg),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = letter,
                    style = TextStyle(
                        fontFamily = PlusJakartaSansFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        lineHeight = 16.sp,
                    ),
                    color = letterFg,
                )
            }
            Box(modifier = Modifier.weight(1f)) {
                content()
            }
            if (trailing != null) {
                trailing()
            }
        }
    }
}

/**
 * Subtle spring press-scale modifier for chips and small pills (targetScale = 0.93f by default).
 * Respects system reduced-motion setting.
 */
fun Modifier.chipPressScale(
    interactionSource: MutableInteractionSource,
    targetScale: Float = 0.93f,
): Modifier = composed {
    val reducedMotion = QBankTheme.reducedMotion
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && !reducedMotion) targetScale else 1f,
        animationSpec = if (reducedMotion) tween(0) else spring(
            dampingRatio = 0.72f,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "chip_press_scale",
    )
    this.scale(scale)
}
