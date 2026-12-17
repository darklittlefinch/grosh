package dev.emoritz.grosh.data.mappers.category

import dev.emoritz.grosh.data.remote.entities.category.CategoriesDto
import dev.emoritz.grosh.entities.category.Categories
import dev.emoritz.grosh.entities.category.Category

fun CategoriesDto.toCategories(): Categories? {
    val expenseCategories = expenses?.map { it.toCategory() ?: return null } ?: return null
    val incomeCategories = incomes?.map { it.toCategory() ?: return null } ?: return null

    return Categories(expenses = expenseCategories, incomes = incomeCategories)
}

fun Categories.toCategoriesDto(): CategoriesDto = CategoriesDto(
    expenses = expenses.map(Category::toCategoryDto),
    incomes = incomes.map(Category::toCategoryDto),
)
