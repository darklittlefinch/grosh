package dev.emoritz.grosh.data.mappers.category

import dev.emoritz.grosh.data.local.entities.category.SubcategoryEntity
import dev.emoritz.grosh.data.remote.entities.category.SubcategoryDto
import dev.emoritz.grosh.entities.category.Subcategory

fun SubcategoryEntity.toSubcategory(): Subcategory = Subcategory(
    id = id,
    nameKey = nameKey,
)

fun Subcategory.toSubcategoryEntity(
    categoryId: String,
    updatedAt: Long,
    isDeleted: Boolean,
): SubcategoryEntity = SubcategoryEntity(
    categoryId = categoryId,
    id = id,
    nameKey = nameKey,
    updatedAt = updatedAt,
    isDeleted = isDeleted,
)

fun SubcategoryDto.toSubcategory(): Subcategory? {
    val subcategoryId = id?.takeIf { it.isNotBlank() } ?: return null
    val subcategoryNameKey = nameKey?.takeIf { it.isNotBlank() } ?: return null

    return Subcategory(id = subcategoryId, nameKey = subcategoryNameKey)
}

fun Subcategory.toSubcategoryDto(): SubcategoryDto = SubcategoryDto(
    id = id,
    nameKey = nameKey,
)
