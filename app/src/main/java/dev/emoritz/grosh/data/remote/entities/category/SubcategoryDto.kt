package dev.emoritz.grosh.data.remote.entities.category

import kotlinx.serialization.Serializable

/**
 * Remote Config payload for one starter subcategory.
 */
@Serializable
data class SubcategoryDto(
    val id: String?,
    val nameKey: String?,
)
