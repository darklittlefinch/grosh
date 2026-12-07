package dev.emoritz.grosh.ui.compose.lists

import androidx.compose.foundation.shape.RoundedCornerShape
import dev.emoritz.grosh.ui.theme.shapes.GroshShapes

/**
 * Row position and corresponding corner shape within a section.
 */
enum class ListRowPosition(internal val shape: RoundedCornerShape) {

    FIRST(
        GroshShapes.extraSmall.copy(
            topStart = GroshShapes.largeIncreased.topStart,
            topEnd = GroshShapes.largeIncreased.topEnd
        )
    ),
    MIDDLE(GroshShapes.extraSmall),
    LAST(
        GroshShapes.extraSmall.copy(
            bottomStart = GroshShapes.largeIncreased.bottomStart,
            bottomEnd = GroshShapes.largeIncreased.bottomEnd
        )
    ),
    SINGLE(GroshShapes.largeIncreased)
}
