package dev.emoritz.grosh.entities.currency

/**
 * Currency code and its availability for selection in the app.
 */
data class Currency(
    val code: String,
    val isSelectable: Boolean,
)
