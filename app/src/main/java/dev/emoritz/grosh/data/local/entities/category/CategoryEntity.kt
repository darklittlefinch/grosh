package dev.emoritz.grosh.data.local.entities.category

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import dev.emoritz.grosh.entities.category.CategoryType

/**
 * Local record for a starter category.
 *
 * @property nameKey String resource key for the category name.
 * @property updatedAt Last modification time in Unix epoch milliseconds.
 */
@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey val id: String,
    val type: CategoryType,
    val nameKey: String,

    val updatedAt: Long,
    val isDeleted: Boolean = false,
)
