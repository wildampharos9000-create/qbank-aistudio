package com.example.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import com.example.domain.PaletteOption

// =========================================================================
// Pixel Cobalt Brand Tokens (Default QBank Aesthetic — Dark & Light)
// Contrast verified to WCAG >= 4.5:1 body text / >= 3:1 interactive chrome.
// =========================================================================

// Cobalt Dark Tokens
val CobaltDarkPrimary = Color(0xFF8AB4F8)
val CobaltDarkOnPrimary = Color(0xFF062147)
val CobaltDarkPrimaryContainer = Color(0xFF1A3A6B)
val CobaltDarkOnPrimaryContainer = Color(0xFFD6E4FF)
val CobaltDarkSecondary = Color(0xFF7CE0C3)
val CobaltDarkOnSecondary = Color(0xFF032D22)
val CobaltDarkSecondaryContainer = Color(0xFF15493C)
val CobaltDarkOnSecondaryContainer = Color(0xFFBFF5E3)
val CobaltDarkTertiary = Color(0xFFFBC046)
val CobaltDarkOnTertiary = Color(0xFF332100)
val CobaltDarkTertiaryContainer = Color(0xFF4C3508)
val CobaltDarkOnTertiaryContainer = Color(0xFFFFE5AD)
val CobaltDarkBackground = Color(0xFF0B0F17)
val CobaltDarkOnBackground = Color(0xFFEEF3FB)
val CobaltDarkSurface = Color(0xFF0B0F17)
val CobaltDarkOnSurface = Color(0xFFEEF3FB)
val CobaltDarkSurfaceVariant = Color(0xFF1E2636)
val CobaltDarkOnSurfaceVariant = Color(0xFF9BA8BE)
val CobaltDarkSurfaceDim = Color(0xFF080C12)
val CobaltDarkSurfaceBright = Color(0xFF2A3447)
val CobaltDarkSurfaceContainerLowest = Color(0xFF080C12)
val CobaltDarkSurfaceContainerLow = Color(0xFF151B26)
val CobaltDarkSurfaceContainer = Color(0xFF1A2130)
val CobaltDarkSurfaceContainerHigh = Color(0xFF1E2636)
val CobaltDarkSurfaceContainerHighest = Color(0xFF2A3447)
val CobaltDarkOutline = Color(0xFF3D4B63)
val CobaltDarkOutlineVariant = Color(0xFF2D384C)
val CobaltDarkError = Color(0xFFFF7B7B)
val CobaltDarkOnError = Color(0xFF470808)
val CobaltDarkErrorContainer = Color(0xFF5D1818)
val CobaltDarkOnErrorContainer = Color(0xFFFFDAD6)
val CobaltDarkInverseSurface = Color(0xFFE4ECF9)
val CobaltDarkInverseOnSurface = Color(0xFF131926)
val CobaltDarkInversePrimary = Color(0xFF1A68E5)
val CobaltDarkScrim = Color(0xFF000000)

// Cobalt Light Tokens
val CobaltLightPrimary = Color(0xFF1A68E5)
val CobaltLightOnPrimary = Color(0xFFFFFFFF)
val CobaltLightPrimaryContainer = Color(0xFFD6E4FF)
val CobaltLightOnPrimaryContainer = Color(0xFF0A2B66)
val CobaltLightSecondary = Color(0xFF0B876A)
val CobaltLightOnSecondary = Color(0xFFFFFFFF)
val CobaltLightSecondaryContainer = Color(0xFFD3F4EA)
val CobaltLightOnSecondaryContainer = Color(0xFF063C2E)
val CobaltLightTertiary = Color(0xFFB45309)
val CobaltLightOnTertiary = Color(0xFFFFFFFF)
val CobaltLightTertiaryContainer = Color(0xFFFEF0CD)
val CobaltLightOnTertiaryContainer = Color(0xFF472000)
val CobaltLightBackground = Color(0xFFF4F7FC)
val CobaltLightOnBackground = Color(0xFF111827)
val CobaltLightSurface = Color(0xFFF4F7FC)
val CobaltLightOnSurface = Color(0xFF111827)
val CobaltLightSurfaceVariant = Color(0xFFE8EEF8)
val CobaltLightOnSurfaceVariant = Color(0xFF4B5870)
val CobaltLightSurfaceDim = Color(0xFFDDE5F4)
val CobaltLightSurfaceBright = Color(0xFFFFFFFF)
val CobaltLightSurfaceContainerLowest = Color(0xFFFFFFFF)
val CobaltLightSurfaceContainerLow = Color(0xFFFFFFFF)
val CobaltLightSurfaceContainer = Color(0xFFEFF4FB)
val CobaltLightSurfaceContainerHigh = Color(0xFFE8EEF8)
val CobaltLightSurfaceContainerHighest = Color(0xFFD8E2F2)
val CobaltLightOutline = Color(0xFF7C89A0)
val CobaltLightOutlineVariant = Color(0xFFCFD9EA)
val CobaltLightError = Color(0xFFC5221F)
val CobaltLightOnError = Color(0xFFFFFFFF)
val CobaltLightErrorContainer = Color(0xFFFFE0E0)
val CobaltLightOnErrorContainer = Color(0xFF690005)
val CobaltLightInverseSurface = Color(0xFF1A2232)
val CobaltLightInverseOnSurface = Color(0xFFEEF3FB)
val CobaltLightInversePrimary = Color(0xFF8AB4F8)
val CobaltLightScrim = Color(0xFF000000)

@Immutable
data class QBankExtras(
    val good: Color,
    val onGood: Color,
    val goodContainer: Color,
    val warn: Color,
    val onWarn: Color,
    val warnContainer: Color,
    val bad: Color,
    val onBad: Color,
    val badContainer: Color,
    val info: Color,
    val onInfo: Color,
    val infoContainer: Color,
    val textMuted: Color,
    val frostedBar: Color,
    val glassBorder: Color,
    val accentDim: Color,
    val glowPrimary: Color,
    val glowSecondary: Color,
    val tile1Bg: Color,
    val tile1Fg: Color,
    val tile2Bg: Color,
    val tile2Fg: Color,
    val tile3Bg: Color,
    val tile3Fg: Color,
    val tile4Bg: Color,
    val tile4Fg: Color,
)

val AnkiFlagColors: List<Pair<String, Color>> = listOf(
    "Red" to Color(0xFFFF3B30),
    "Orange" to Color(0xFFFF9500),
    "Green" to Color(0xFF34C759),
    "Blue" to Color(0xFF007AFF),
    "Pink" to Color(0xFFFF2D55),
    "Turquoise" to Color(0xFF30B0C7),
    "Purple" to Color(0xFFAF52DE),
)

// 1. Pixel Cobalt (Default — QBank Cobalt Aesthetic)
val CobaltDarkColorScheme = darkColorScheme(
    primary = CobaltDarkPrimary,
    onPrimary = CobaltDarkOnPrimary,
    primaryContainer = CobaltDarkPrimaryContainer,
    onPrimaryContainer = CobaltDarkOnPrimaryContainer,
    secondary = CobaltDarkSecondary,
    onSecondary = CobaltDarkOnSecondary,
    secondaryContainer = CobaltDarkSecondaryContainer,
    onSecondaryContainer = CobaltDarkOnSecondaryContainer,
    tertiary = CobaltDarkTertiary,
    onTertiary = CobaltDarkOnTertiary,
    tertiaryContainer = CobaltDarkTertiaryContainer,
    onTertiaryContainer = CobaltDarkOnTertiaryContainer,
    background = CobaltDarkBackground,
    onBackground = CobaltDarkOnBackground,
    surface = CobaltDarkSurface,
    onSurface = CobaltDarkOnSurface,
    surfaceVariant = CobaltDarkSurfaceVariant,
    onSurfaceVariant = CobaltDarkOnSurfaceVariant,
    surfaceTint = CobaltDarkPrimary,
    surfaceDim = CobaltDarkSurfaceDim,
    surfaceBright = CobaltDarkSurfaceBright,
    surfaceContainerLowest = CobaltDarkSurfaceContainerLowest,
    surfaceContainerLow = CobaltDarkSurfaceContainerLow,
    surfaceContainer = CobaltDarkSurfaceContainer,
    surfaceContainerHigh = CobaltDarkSurfaceContainerHigh,
    surfaceContainerHighest = CobaltDarkSurfaceContainerHighest,
    outline = CobaltDarkOutline,
    outlineVariant = CobaltDarkOutlineVariant,
    error = CobaltDarkError,
    onError = CobaltDarkOnError,
    errorContainer = CobaltDarkErrorContainer,
    onErrorContainer = CobaltDarkOnErrorContainer,
    inverseSurface = CobaltDarkInverseSurface,
    inverseOnSurface = CobaltDarkInverseOnSurface,
    inversePrimary = CobaltDarkInversePrimary,
    scrim = CobaltDarkScrim,
)

val CobaltLightColorScheme = lightColorScheme(
    primary = CobaltLightPrimary,
    onPrimary = CobaltLightOnPrimary,
    primaryContainer = CobaltLightPrimaryContainer,
    onPrimaryContainer = CobaltLightOnPrimaryContainer,
    secondary = CobaltLightSecondary,
    onSecondary = CobaltLightOnSecondary,
    secondaryContainer = CobaltLightSecondaryContainer,
    onSecondaryContainer = CobaltLightOnSecondaryContainer,
    tertiary = CobaltLightTertiary,
    onTertiary = CobaltLightOnTertiary,
    tertiaryContainer = CobaltLightTertiaryContainer,
    onTertiaryContainer = CobaltLightOnTertiaryContainer,
    background = CobaltLightBackground,
    onBackground = CobaltLightOnBackground,
    surface = CobaltLightSurface,
    onSurface = CobaltLightOnSurface,
    surfaceVariant = CobaltLightSurfaceVariant,
    onSurfaceVariant = CobaltLightOnSurfaceVariant,
    surfaceTint = CobaltLightPrimary,
    surfaceDim = CobaltLightSurfaceDim,
    surfaceBright = CobaltLightSurfaceBright,
    surfaceContainerLowest = CobaltLightSurfaceContainerLowest,
    surfaceContainerLow = CobaltLightSurfaceContainerLow,
    surfaceContainer = CobaltLightSurfaceContainer,
    surfaceContainerHigh = CobaltLightSurfaceContainerHigh,
    surfaceContainerHighest = CobaltLightSurfaceContainerHighest,
    outline = CobaltLightOutline,
    outlineVariant = CobaltLightOutlineVariant,
    error = CobaltLightError,
    onError = CobaltLightOnError,
    errorContainer = CobaltLightErrorContainer,
    onErrorContainer = CobaltLightOnErrorContainer,
    inverseSurface = CobaltLightInverseSurface,
    inverseOnSurface = CobaltLightInverseOnSurface,
    inversePrimary = CobaltLightInversePrimary,
    scrim = CobaltLightScrim,
)

// 2. Botanical Sage
private val SageDarkScheme = darkColorScheme(
    primary = Color(0xFF78DC9D),
    onPrimary = Color(0xFF042B16),
    primaryContainer = Color(0xFF15472B),
    onPrimaryContainer = Color(0xFFCDEED9),
    secondary = Color(0xFFA8E070),
    onSecondary = Color(0xFF193004),
    secondaryContainer = Color(0xFF284811),
    onSecondaryContainer = Color(0xFFDDF7C1),
    tertiary = Color(0xFFF4C653),
    onTertiary = Color(0xFF332400),
    tertiaryContainer = Color(0xFF4A380A),
    onTertiaryContainer = Color(0xFFFFEAB5),
    background = Color(0xFF0A120E),
    onBackground = Color(0xFFECF5EF),
    surface = Color(0xFF0A120E),
    onSurface = Color(0xFFECF5EF),
    surfaceVariant = Color(0xFF1C2B23),
    onSurfaceVariant = Color(0xFF98B0A2),
    surfaceTint = Color(0xFF78DC9D),
    surfaceDim = Color(0xFF070D0A),
    surfaceBright = Color(0xFF273A30),
    surfaceContainerLowest = Color(0xFF070D0A),
    surfaceContainerLow = Color(0xFF131E18),
    surfaceContainer = Color(0xFF17241D),
    surfaceContainerHigh = Color(0xFF1C2B23),
    surfaceContainerHighest = Color(0xFF273A30),
    outline = Color(0xFF425E4F),
    outlineVariant = Color(0xFF2C4035),
    error = Color(0xFFFF827A),
    onError = Color(0xFF4A0A07),
    errorContainer = Color(0xFF5E1915),
    onErrorContainer = Color(0xFFFFDAD6),
    inverseSurface = Color(0xFFE3F0E7),
    inverseOnSurface = Color(0xFF111D16),
    inversePrimary = Color(0xFF147A47),
    scrim = Color(0xFF000000),
)

private val SageLightScheme = lightColorScheme(
    primary = Color(0xFF147A47),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFCDEED9),
    onPrimaryContainer = Color(0xFF06381F),
    secondary = Color(0xFF0E7490),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD4EFF6),
    onSecondaryContainer = Color(0xFF063340),
    tertiary = Color(0xFFA85500),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFDEFC9),
    onTertiaryContainer = Color(0xFF432100),
    background = Color(0xFFF3F8F4),
    onBackground = Color(0xFF111F17),
    surface = Color(0xFFF3F8F4),
    onSurface = Color(0xFF111F17),
    surfaceVariant = Color(0xFFE5EFE8),
    onSurfaceVariant = Color(0xFF465D50),
    surfaceTint = Color(0xFF147A47),
    surfaceDim = Color(0xFFDAE6DE),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFECF4EE),
    surfaceContainerHigh = Color(0xFFE5EFE8),
    surfaceContainerHighest = Color(0xFFD4E3D9),
    outline = Color(0xFF768E80),
    outlineVariant = Color(0xFFC7D8CD),
    error = Color(0xFFC5221F),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFE0DD),
    onErrorContainer = Color(0xFF690005),
    inverseSurface = Color(0xFF16241C),
    inverseOnSurface = Color(0xFFECF5EF),
    inversePrimary = Color(0xFF78DC9D),
    scrim = Color(0xFF000000),
)

// 3. Pinterest Coral
private val CoralDarkScheme = darkColorScheme(
    primary = Color(0xFFFF8FA3),
    onPrimary = Color(0xFF3F0416),
    primaryContainer = Color(0xFF5C182C),
    onPrimaryContainer = Color(0xFFFFD9E0),
    secondary = Color(0xFFFFB673),
    onSecondary = Color(0xFF3C1C00),
    secondaryContainer = Color(0xFF592D08),
    onSecondaryContainer = Color(0xFFFFE3C7),
    tertiary = Color(0xFFFFC059),
    onTertiary = Color(0xFF332000),
    tertiaryContainer = Color(0xFF4E3508),
    onTertiaryContainer = Color(0xFFFFE6B8),
    background = Color(0xFF150E12),
    onBackground = Color(0xFFFBF1F4),
    surface = Color(0xFF150E12),
    onSurface = Color(0xFFFBF1F4),
    surfaceVariant = Color(0xFF2E2028),
    onSurfaceVariant = Color(0xFFBFA5B0),
    surfaceTint = Color(0xFFFF8FA3),
    surfaceDim = Color(0xFF100A0D),
    surfaceBright = Color(0xFF3D2B35),
    surfaceContainerLowest = Color(0xFF100A0D),
    surfaceContainerLow = Color(0xFF21161C),
    surfaceContainer = Color(0xFF281B22),
    surfaceContainerHigh = Color(0xFF2E2028),
    surfaceContainerHighest = Color(0xFF3D2B35),
    outline = Color(0xFF5E4654),
    outlineVariant = Color(0xFF44313C),
    error = Color(0xFFFF7A7A),
    onError = Color(0xFF4A0707),
    errorContainer = Color(0xFF5F1616),
    onErrorContainer = Color(0xFFFFDAD6),
    inverseSurface = Color(0xFFF5E6EB),
    inverseOnSurface = Color(0xFF24151C),
    inversePrimary = Color(0xFFD41C43),
    scrim = Color(0xFF000000),
)

private val CoralLightScheme = lightColorScheme(
    primary = Color(0xFFD41C43),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFD9E0),
    onPrimaryContainer = Color(0xFF590518),
    secondary = Color(0xFFC2590A),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFE7D1),
    onSecondaryContainer = Color(0xFF4A1F00),
    tertiary = Color(0xFFA85500),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFEF0C7),
    onTertiaryContainer = Color(0xFF442200),
    background = Color(0xFFFDF5F7),
    onBackground = Color(0xFF221218),
    surface = Color(0xFFFDF5F7),
    onSurface = Color(0xFF221218),
    surfaceVariant = Color(0xFFF7E9ED),
    onSurfaceVariant = Color(0xFF684C56),
    surfaceTint = Color(0xFFD41C43),
    surfaceDim = Color(0xFFF0DCE2),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFFAF0F3),
    surfaceContainerHigh = Color(0xFFF7E9ED),
    surfaceContainerHighest = Color(0xFFEDD7DE),
    outline = Color(0xFF967882),
    outlineVariant = Color(0xFFE4C9D2),
    error = Color(0xFFC5221F),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFE0E0),
    onErrorContainer = Color(0xFF690005),
    inverseSurface = Color(0xFF2B1820),
    inverseOnSurface = Color(0xFFFBF1F4),
    inversePrimary = Color(0xFFFF8FA3),
    scrim = Color(0xFF000000),
)

// 4. Gemini Iris
private val IrisDarkScheme = darkColorScheme(
    primary = Color(0xFFC4A7FF),
    onPrimary = Color(0xFF230956),
    primaryContainer = Color(0xFF39246E),
    onPrimaryContainer = Color(0xFFE8DCFF),
    secondary = Color(0xFF76E3EA),
    onSecondary = Color(0xFF002D31),
    secondaryContainer = Color(0xFF0E4A50),
    onSecondaryContainer = Color(0xFFC2F5F8),
    tertiary = Color(0xFFFBC046),
    onTertiary = Color(0xFF332100),
    tertiaryContainer = Color(0xFF4B3407),
    onTertiaryContainer = Color(0xFFFFE5AD),
    background = Color(0xFF0D0C18),
    onBackground = Color(0xFFF1EFFF),
    surface = Color(0xFF0D0C18),
    onSurface = Color(0xFFF1EFFF),
    surfaceVariant = Color(0xFF221F38),
    onSurfaceVariant = Color(0xFFA9A4C9),
    surfaceTint = Color(0xFFC4A7FF),
    surfaceDim = Color(0xFF090811),
    surfaceBright = Color(0xFF2F2B4B),
    surfaceContainerLowest = Color(0xFF090811),
    surfaceContainerLow = Color(0xFF171528),
    surfaceContainer = Color(0xFF1C1A30),
    surfaceContainerHigh = Color(0xFF221F38),
    surfaceContainerHighest = Color(0xFF2F2B4B),
    outline = Color(0xFF4F4878),
    outlineVariant = Color(0xFF363154),
    error = Color(0xFFFF7F8F),
    onError = Color(0xFF4A0714),
    errorContainer = Color(0xFF601625),
    onErrorContainer = Color(0xFFFFD9DE),
    inverseSurface = Color(0xFFEAE7FA),
    inverseOnSurface = Color(0xFF181529),
    inversePrimary = Color(0xFF6436DC),
    scrim = Color(0xFF000000),
)

private val IrisLightScheme = lightColorScheme(
    primary = Color(0xFF6436DC),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE9DEFF),
    onPrimaryContainer = Color(0xFF250966),
    secondary = Color(0xFF0E7C86),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD0F3F6),
    onSecondaryContainer = Color(0xFF043439),
    tertiary = Color(0xFFB45309),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFEF0CD),
    onTertiaryContainer = Color(0xFF472000),
    background = Color(0xFFF6F4FC),
    onBackground = Color(0xFF181426),
    surface = Color(0xFFF6F4FC),
    onSurface = Color(0xFF181426),
    surfaceVariant = Color(0xFFECE8F7),
    onSurfaceVariant = Color(0xFF564F73),
    surfaceTint = Color(0xFF6436DC),
    surfaceDim = Color(0xFFE4DEF3),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFF1EEFA),
    surfaceContainerHigh = Color(0xFFECE8F7),
    surfaceContainerHighest = Color(0xFFDFD9F0),
    outline = Color(0xFF837BA3),
    outlineVariant = Color(0xFFD5CEE8),
    error = Color(0xFFC5221F),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFE0E4),
    onErrorContainer = Color(0xFF690005),
    inverseSurface = Color(0xFF1F1B33),
    inverseOnSurface = Color(0xFFF1EFFF),
    inversePrimary = Color(0xFFC4A7FF),
    scrim = Color(0xFF000000),
)

val CobaltExtrasDark = QBankExtras(
    good = Color(0xFF6DD58C),
    onGood = Color(0xFF052912),
    goodContainer = Color(0xFF133A22),
    warn = Color(0xFFFBC046),
    onWarn = Color(0xFF332100),
    warnContainer = Color(0xFF3E2E0C),
    bad = Color(0xFFFF7B7B),
    onBad = Color(0xFF470808),
    badContainer = Color(0xFF471616),
    info = Color(0xFF78C6FF),
    onInfo = Color(0xFF04253D),
    infoContainer = Color(0xFF12344D),
    textMuted = Color(0xFF6E7C94),
    frostedBar = Color(0xC7131924),
    glassBorder = Color(0x1CFFFFFF),
    accentDim = Color(0x2B8AB4F8),
    glowPrimary = Color(0x2964A0FF),
    glowSecondary = Color(0x1C7CE0C3),
    tile1Bg = Color(0x298AB4F8), tile1Fg = Color(0xFF8AB4F8),
    tile2Bg = Color(0x297CE0C3), tile2Fg = Color(0xFF6DD5B5),
    tile3Bg = Color(0x2BFBC046), tile3Fg = Color(0xFFFBC046),
    tile4Bg = Color(0x2BFF8698), tile4Fg = Color(0xFFFF8FA3),
)

val CobaltExtrasLight = QBankExtras(
    good = Color(0xFF188038),
    onGood = Color(0xFFFFFFFF),
    goodContainer = Color(0xFFD7F2DF),
    warn = Color(0xFFB45309),
    onWarn = Color(0xFFFFFFFF),
    warnContainer = Color(0xFFFEF0CD),
    bad = Color(0xFFC5221F),
    onBad = Color(0xFFFFFFFF),
    badContainer = Color(0xFFFFE0E0),
    info = Color(0xFF0284C7),
    onInfo = Color(0xFFFFFFFF),
    infoContainer = Color(0xFFD8F0FD),
    textMuted = Color(0xFF7C89A0),
    frostedBar = Color(0xCCFFFFFF),
    glassBorder = Color(0x14111827),
    accentDim = Color(0x1F1A68E5),
    glowPrimary = Color(0x213B82F6),
    glowSecondary = Color(0x1714B8A6),
    tile1Bg = Color(0xFFDBE9FF), tile1Fg = Color(0xFF1558C8),
    tile2Bg = Color(0xFFD3F4EA), tile2Fg = Color(0xFF0B755B),
    tile3Bg = Color(0xFFFEF0CD), tile3Fg = Color(0xFFA15800),
    tile4Bg = Color(0xFFFFE0E5), tile4Fg = Color(0xFFB91C3A),
)

fun colorSchemeFor(palette: PaletteOption, darkTheme: Boolean): ColorScheme = when (palette) {
    PaletteOption.COBALT -> if (darkTheme) CobaltDarkColorScheme else CobaltLightColorScheme
    PaletteOption.SAGE -> if (darkTheme) SageDarkScheme else SageLightScheme
    PaletteOption.CORAL -> if (darkTheme) CoralDarkScheme else CoralLightScheme
    PaletteOption.IRIS -> if (darkTheme) IrisDarkScheme else IrisLightScheme
}

fun extrasFor(palette: PaletteOption, darkTheme: Boolean): QBankExtras = when (palette) {
    PaletteOption.COBALT -> if (darkTheme) CobaltExtrasDark else CobaltExtrasLight

    PaletteOption.SAGE -> if (darkTheme) QBankExtras(
        good = Color(0xFF78DC9D), onGood = Color(0xFF042B16), goodContainer = Color(0xFF154227),
        warn = Color(0xFFF4C653), onWarn = Color(0xFF332400), warnContainer = Color(0xFF3D300F),
        bad = Color(0xFFFF827A), onBad = Color(0xFF4A0A07), badContainer = Color(0xFF4A1815),
        info = Color(0xFF74D3E8), onInfo = Color(0xFF032A33), infoContainer = Color(0xFF123A44),
        textMuted = Color(0xFF6C8376),
        frostedBar = Color(0xCC111B16),
        glassBorder = Color(0x1AEBFFf2),
        accentDim = Color(0x2B78DC9D),
        glowPrimary = Color(0x265CD68D), glowSecondary = Color(0x1AA8E070),
        tile1Bg = Color(0x2978DC9D), tile1Fg = Color(0xFF78DC9D),
        tile2Bg = Color(0x2974D3E8), tile2Fg = Color(0xFF74D3E8),
        tile3Bg = Color(0x2BF4C653), tile3Fg = Color(0xFFF4C653),
        tile4Bg = Color(0x29FF827A), tile4Fg = Color(0xFFFF8A82),
    ) else QBankExtras(
        good = Color(0xFF147A47), onGood = Color(0xFFFFFFFF), goodContainer = Color(0xFFD1F2DC),
        warn = Color(0xFFA85500), onWarn = Color(0xFFFFFFFF), warnContainer = Color(0xFFFDEFC9),
        bad = Color(0xFFC5221F), onBad = Color(0xFFFFFFFF), badContainer = Color(0xFFFFE0DD),
        info = Color(0xFF0E7490), onInfo = Color(0xFFFFFFFF), infoContainer = Color(0xFFD4EFF6),
        textMuted = Color(0xFF768E80),
        frostedBar = Color(0xD1FFFFFF),
        glassBorder = Color(0x14111F17),
        accentDim = Color(0x1F147A47),
        glowPrimary = Color(0x1F14A05A), glowSecondary = Color(0x140E7490),
        tile1Bg = Color(0xFFD1F2DC), tile1Fg = Color(0xFF106C3E),
        tile2Bg = Color(0xFFD4EFF6), tile2Fg = Color(0xFF0B647D),
        tile3Bg = Color(0xFFFDEFC9), tile3Fg = Color(0xFF944D00),
        tile4Bg = Color(0xFFFFE0DD), tile4Fg = Color(0xFFB42318),
    )

    PaletteOption.CORAL -> if (darkTheme) QBankExtras(
        good = Color(0xFF6DD58C), onGood = Color(0xFF052912), goodContainer = Color(0xFF153B24),
        warn = Color(0xFFFFC059), onWarn = Color(0xFF332000), warnContainer = Color(0xFF42300E),
        bad = Color(0xFFFF7A7A), onBad = Color(0xFF4A0707), badContainer = Color(0xFF4C1717),
        info = Color(0xFF89BFFF), onInfo = Color(0xFF072347), infoContainer = Color(0xFF173152),
        textMuted = Color(0xFF8C727E),
        frostedBar = Color(0xCC1E141A),
        glassBorder = Color(0x1CFFEBF0),
        accentDim = Color(0x2EFF8FA3),
        glowPrimary = Color(0x29FF6987), glowSecondary = Color(0x1AFFB673),
        tile1Bg = Color(0x2BFF8FA3), tile1Fg = Color(0xFFFF8FA3),
        tile2Bg = Color(0x2BFFB673), tile2Fg = Color(0xFFFFB673),
        tile3Bg = Color(0x29FFD25C), tile3Fg = Color(0xFFFFD25C),
        tile4Bg = Color(0x2989BFFF), tile4Fg = Color(0xFF89BFFF),
    ) else QBankExtras(
        good = Color(0xFF188038), onGood = Color(0xFFFFFFFF), goodContainer = Color(0xFFD7F2DF),
        warn = Color(0xFFA85500), onWarn = Color(0xFFFFFFFF), warnContainer = Color(0xFFFEF0C7),
        bad = Color(0xFFC5221F), onBad = Color(0xFFFFFFFF), badContainer = Color(0xFFFFE0E0),
        info = Color(0xFF1D6FD6), onInfo = Color(0xFFFFFFFF), infoContainer = Color(0xFFDBEAFE),
        textMuted = Color(0xFF967882),
        frostedBar = Color(0xD1FFFFFF),
        glassBorder = Color(0x14221218),
        accentDim = Color(0x1CD41C43),
        glowPrimary = Color(0x1FE03058), glowSecondary = Color(0x17F59E0B),
        tile1Bg = Color(0xFFFFDCE3), tile1Fg = Color(0xFFB81438),
        tile2Bg = Color(0xFFFFE7D1), tile2Fg = Color(0xFFA84800),
        tile3Bg = Color(0xFFFEF0C7), tile3Fg = Color(0xFF945200),
        tile4Bg = Color(0xFFDBEAFE), tile4Fg = Color(0xFF1A5DC7),
    )

    PaletteOption.IRIS -> if (darkTheme) QBankExtras(
        good = Color(0xFF6DD58C), onGood = Color(0xFF052912), goodContainer = Color(0xFF153B24),
        warn = Color(0xFFFBC046), onWarn = Color(0xFF332100), warnContainer = Color(0xFF3E2E0C),
        bad = Color(0xFFFF7F8F), onBad = Color(0xFF4A0714), badContainer = Color(0xFF4B1622),
        info = Color(0xFF76E3EA), onInfo = Color(0xFF002D31), infoContainer = Color(0xFF103C42),
        textMuted = Color(0xFF7A749B),
        frostedBar = Color(0xCC161426),
        glassBorder = Color(0x1CF0EBFF),
        accentDim = Color(0x2EC4A7FF),
        glowPrimary = Color(0x299B72FF), glowSecondary = Color(0x1A76E3EA),
        tile1Bg = Color(0x2BC4A7FF), tile1Fg = Color(0xFFC4A7FF),
        tile2Bg = Color(0x2976E3EA), tile2Fg = Color(0xFF76E3EA),
        tile3Bg = Color(0x2BFBC046), tile3Fg = Color(0xFFFBC046),
        tile4Bg = Color(0x29FF7F8F), tile4Fg = Color(0xFFFF8FA3),
    ) else QBankExtras(
        good = Color(0xFF188038), onGood = Color(0xFFFFFFFF), goodContainer = Color(0xFFD7F2DF),
        warn = Color(0xFFB45309), onWarn = Color(0xFFFFFFFF), warnContainer = Color(0xFFFEF0CD),
        bad = Color(0xFFC5221F), onBad = Color(0xFFFFFFFF), badContainer = Color(0xFFFFE0E4),
        info = Color(0xFF0E7C86), onInfo = Color(0xFFFFFFFF), infoContainer = Color(0xFFD0F3F6),
        textMuted = Color(0xFF837BA3),
        frostedBar = Color(0xD1FFFFFF),
        glassBorder = Color(0x14181426),
        accentDim = Color(0x1F6436DC),
        glowPrimary = Color(0x1F6436DC), glowSecondary = Color(0x170E7C86),
        tile1Bg = Color(0xFFE9DEFF), tile1Fg = Color(0xFF5B2BD6),
        tile2Bg = Color(0xFFD0F3F6), tile2Fg = Color(0xFF0A6670),
        tile3Bg = Color(0xFFFEF0CD), tile3Fg = Color(0xFFA15800),
        tile4Bg = Color(0xFFFFE0E8), tile4Fg = Color(0xFFB91C4A),
    )
}

fun palettePreviewColor(palette: PaletteOption, darkTheme: Boolean): Color =
    colorSchemeFor(palette, darkTheme).primary
