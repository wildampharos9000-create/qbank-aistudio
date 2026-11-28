package com.example.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.dp

/**
 * Material 3 Shape scale for the QBank Cobalt aesthetic:
 * generous rounded geometry for cards, tonal panels, and bottom sheets,
 * paired with full-pill controls for search bars, chips, and primary CTAs.
 */
val QBankShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

@Immutable
data class QBankShapeTokens(
    val pill: CornerBasedShape = CircleShape,
    val heroCard: CornerBasedShape = RoundedCornerShape(30.dp),
    val bottomSheet: CornerBasedShape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    val dockTop: CornerBasedShape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
    val iconBadge: CornerBasedShape = RoundedCornerShape(14.dp),
    val gradeButton: CornerBasedShape = RoundedCornerShape(16.dp),
    val keypadKey: CornerBasedShape = RoundedCornerShape(14.dp),
    val keypadChip: CornerBasedShape = RoundedCornerShape(12.dp),
    val segmentedTop: CornerBasedShape = RoundedCornerShape(
        topStart = 22.dp,
        topEnd = 22.dp,
        bottomStart = 8.dp,
        bottomEnd = 8.dp,
    ),
    val segmentedMiddle: CornerBasedShape = RoundedCornerShape(8.dp),
    val segmentedBottom: CornerBasedShape = RoundedCornerShape(
        topStart = 8.dp,
        topEnd = 8.dp,
        bottomStart = 22.dp,
        bottomEnd = 22.dp,
    ),
)

val DefaultQBankShapeTokens = QBankShapeTokens()
