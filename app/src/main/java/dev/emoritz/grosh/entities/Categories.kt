package dev.emoritz.grosh.entities

/**
 * Starter categories for expenses and income.
 */
data class Categories(
    val expenses: List<Category>,
    val incomes: List<Category>,
)
