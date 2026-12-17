package dev.emoritz.grosh.entities.category

/**
 * Category grouping for expenses and income.
 *
 * Room persists these names in the categories table.
 */
enum class CategoryType {

    EXPENSE,
    INCOME,
}
