package dev.emoritz.grosh.data.config.dto

import kotlinx.serialization.Serializable

/**
 * Remote Config payload for starter expense and income categories.
 */
@Serializable
data class CategoriesDto(
    val expenses: List<CategoryDto>?,
    val incomes: List<CategoryDto>?,
)
