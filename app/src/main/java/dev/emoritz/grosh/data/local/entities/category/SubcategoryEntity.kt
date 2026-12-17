package dev.emoritz.grosh.data.local.entities.category

import androidx.room3.Entity
import androidx.room3.ForeignKey

/**
 * Local record for a starter subcategory within a category.
 *
 * @property id Stable identifier within the parent category.
 * @property nameKey String resource key for the subcategory name.
 * @property updatedAt Last modification time in Unix epoch milliseconds.
 */
@Entity(
    tableName = "subcategories",
    primaryKeys = ["categoryId", "id"],
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.RESTRICT,
        ),
    ],
)
data class SubcategoryEntity(
    val categoryId: String,
    val id: String,
    val nameKey: String,

    val updatedAt: Long,
    val isDeleted: Boolean = false,
)
