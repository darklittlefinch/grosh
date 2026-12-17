package dev.emoritz.grosh.data.mappers.category

import dev.emoritz.grosh.data.local.entities.category.CategoryEntity
import dev.emoritz.grosh.data.local.entities.category.SubcategoryEntity
import dev.emoritz.grosh.data.remote.entities.category.CategoryDto
import dev.emoritz.grosh.entities.category.Category
import dev.emoritz.grosh.entities.category.CategoryType
import dev.emoritz.grosh.entities.category.Subcategory

/**
 * Reassembles a category from its row and the supplied subcategory rows.
 */
fun CategoryEntity.toCategory(subcategories: List<SubcategoryEntity>): Category = Category(
    id = id,
    nameKey = nameKey,
    subcategories = subcategories
        .filter { it.categoryId == id }
        .map(SubcategoryEntity::toSubcategory),
)

fun Category.toCategoryEntity(
    type: CategoryType,
    updatedAt: Long,
    isDeleted: Boolean,
): CategoryEntity = CategoryEntity(
    id = id,
    type = type,
    nameKey = nameKey,
    updatedAt = updatedAt,
    isDeleted = isDeleted,
)

fun CategoryDto.toCategory(): Category? {
    val categoryId = id?.takeIf { it.isNotBlank() } ?: return null
    val categoryNameKey = nameKey?.takeIf { it.isNotBlank() } ?: return null
    val mappedSubcategories = subcategories.orEmpty().map { it.toSubcategory() ?: return null }

    return Category(id = categoryId, nameKey = categoryNameKey, subcategories = mappedSubcategories)
}

fun Category.toCategoryDto(): CategoryDto = CategoryDto(
    id = id,
    nameKey = nameKey,
    subcategories = subcategories.map(Subcategory::toSubcategoryDto),
)
