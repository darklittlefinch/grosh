package dev.emoritz.grosh.entities.category

/**
 * Starter category with a stable identifier, a string resource key, and optional subcategories.
 */
data class Category(
    val id: String,
    val nameKey: String,
    val subcategories: List<Subcategory>,
)
