package dev.emoritz.grosh.entities.category

/**
 * Starter categories for expenses and income.
 */
data class Categories(
    val expenses: List<Category>,
    val incomes: List<Category>,
)
