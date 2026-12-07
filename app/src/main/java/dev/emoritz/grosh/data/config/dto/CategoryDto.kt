package dev.emoritz.grosh.data.config.dto

import kotlinx.serialization.Serializable

/**
 * Remote Config payload for one starter category.
 */
@Serializable
data class CategoryDto(
    val id: String?,
    val nameKey: String?,
    val subcategories: List<SubcategoryDto>?,
)
