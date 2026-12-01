package dev.emoritz.grosh.ui.theme.colors

import androidx.compose.ui.graphics.Color

private val LightCategoryPalette = GroshCategoryPalette(
    turquoise = GroshCategoryColors(
        chartSegment = Color(0xFF54D1CD),
        iconBackground = Color(0xFF93F1ED),
        icon = Color(0xFF0B8986)
    ),
    orange = GroshCategoryColors(
        chartSegment = Color(0xFFF4741E),
        iconBackground = Color(0xFFFDD4C0),
        icon = Color(0xFFBC5509)
    ),
    blue = GroshCategoryColors(
        chartSegment = Color(0xFF319CFC),
        iconBackground = Color(0xFFC6E1FF),
        icon = Color(0xFF057AD1)
    ),
    lavender = GroshCategoryColors(
        chartSegment = Color(0xFFBCA1ED),
        iconBackground = Color(0xFFE3D7FD),
        icon = Color(0xFF8463B9)
    ),
    skyBlue = GroshCategoryColors(
        chartSegment = Color(0xFF76CEF4),
        iconBackground = Color(0xFFB4E7FF),
        icon = Color(0xFF0D83A9)
    ),
    green = GroshCategoryColors(
        chartSegment = Color(0xFF47C86E),
        iconBackground = Color(0xFFB4EFBF),
        icon = Color(0xFF019041)
    ),
    pink = GroshCategoryColors(
        chartSegment = Color(0xFFF072B3),
        iconBackground = Color(0xFFFFCEE4),
        icon = Color(0xFFC82F88)
    ),
    purple = GroshCategoryColors(
        chartSegment = Color(0xFFC85FD9),
        iconBackground = Color(0xFFF8CDFF),
        icon = Color(0xFFB42BC8)
    ),
    yellow = GroshCategoryColors(
        chartSegment = Color(0xFFF4BF1B),
        iconBackground = Color(0xFFF7DB98),
        icon = Color(0xFF94720A)
    ),
    indigo = GroshCategoryColors(
        chartSegment = Color(0xFF4F6DCC),
        iconBackground = Color(0xFFD1DEFE),
        icon = Color(0xFF3B59CC)
    ),
    raspberry = GroshCategoryColors(
        chartSegment = Color(0xFFED3575),
        iconBackground = Color(0xFFFFD0D8),
        icon = Color(0xFFDA0163)
    ),
    lime = GroshCategoryColors(
        chartSegment = Color(0xFFAFDA42),
        iconBackground = Color(0xFFD1E9A7),
        icon = Color(0xFF668404)
    ),
    gray = GroshCategoryColors(
        chartSegment = Color(0xFF566060),
        iconBackground = Color(0xFFD5E1E1),
        icon = Color(0xFF475353)
    ),
    remainingChartSegment = Color(0xFFE1D1C0)
)

/**
 * Defines the light Grosh palette, including financial and category colors.
 */
internal val LightColors = GroshColors(
    accent = Color(0xFF8E3EF3),
    textOnAccent = Color(0xFFFFFFFF),
    accentBackground = Color(0xFFE7DFFD),
    textOnAccentBackground = Color(0xFF533088),
    accentOnInvertedBackground = Color(0xFFBC9CFE),
    iconButtonPressedOverlay = Color(0x1F8E3EF3),
    selectedIconButtonPressedOverlay = Color(0x1F000000),
    disabledSelectedBackground = Color(0x338E3EF3),
    secondaryAccent = Color(0xFF635675),
    textOnSecondaryAccent = Color(0xFFFFFFFF),
    secondaryAccentBackground = Color(0xFFEAE3F2),
    textOnSecondaryAccentBackground = Color(0xFF45374F),
    contrastingAccent = Color(0xFF5B6078),
    textOnContrastingAccent = Color(0xFFFFFFFF),
    contrastingAccentBackground = Color(0xFFE2E5F5),
    textOnContrastingAccentBackground = Color(0xFF3E435A),
    screenBackground = Color(0xFFF5F6FA),
    primaryText = Color(0xFF1B1D26),
    cardBackground = Color(0xFFFFFFFF),
    dialogBackground = Color(0xFFFFFFFF),
    mutedBackground = Color(0xFFE8EBF4),
    secondaryText = Color(0xFF585B6B),
    invertedBackground = Color(0xFF262833),
    textOnInvertedBackground = Color(0xFFE6E7EE),
    error = Color(0xFFC62F2F),
    textOnError = Color(0xFFFFFFFF),
    errorBackground = Color(0xFFFDE3E3),
    textOnErrorBackground = Color(0xFF8F1D1D),
    border = Color(0xFF747887),
    divider = Color(0xFFD5D8E3),
    overlay = Color(0xFF000000),
    brightBackground = Color(0xFFFFFFFF),
    listItemBackground = Color(0xFFF3F5FC),
    elevatedBackground = Color(0xFFEBEEF7),
    highestElevationBackground = Color(0xFFE3E6F0),
    lowElevationBackground = Color(0xFFF9FAFE),
    lowestElevationBackground = Color(0xFFFFFFFF),
    dimmedBackground = Color(0xFFDADDE7),
    fixedAccent = Color(0xFFE7DFFD),
    dimmedFixedAccent = Color(0xFFD2BCF8),
    textOnFixedAccent = Color(0xFF33125A),
    secondaryTextOnFixedAccent = Color(0xFF533088),
    fixedSecondaryAccent = Color(0xFFEAE3F2),
    dimmedFixedSecondaryAccent = Color(0xFFCFC1E0),
    textOnFixedSecondaryAccent = Color(0xFF2D2038),
    secondaryTextOnFixedSecondaryAccent = Color(0xFF45374F),
    fixedContrastingAccent = Color(0xFFE2E5F5),
    dimmedFixedContrastingAccent = Color(0xFFC1C5DF),
    textOnFixedContrastingAccent = Color(0xFF282D42),
    secondaryTextOnFixedContrastingAccent = Color(0xFF3E435A),
    income = Color(0xFF15805A),
    expense = Color(0xFFB55416),
    categories = LightCategoryPalette
)
