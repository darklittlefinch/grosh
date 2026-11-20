package dev.emoritz.grosh.ui.theme.dimensions

import androidx.compose.ui.unit.dp

/**
 * Shared dimensions for reusable Grosh UI components.
 * Minimum heights allow controls to grow with larger system fonts.
 */
object GroshDimensions {

    val minimumTouchTargetSize = 48.dp

    /** Baseline minimum height for primary buttons and outlined text fields. */
    val controlMinHeight = 56.dp

    val iconSize = 24.dp
    val pinDotSize = 12.dp
    val pinErrorShakeDistance = 8.dp
    val pinErrorSettleDistance = 5.dp
    val contentPadding = 16.dp
    val listContentPadding = 8.dp
    val spacingUnit = 4.dp
    val borderWidth = 1.dp
    val emphasizedBorderWidth = 2.dp
    val iconButtonFocusRingGap = 2.dp
}
