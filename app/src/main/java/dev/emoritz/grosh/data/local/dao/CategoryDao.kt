package dev.emoritz.grosh.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import dev.emoritz.grosh.data.local.entities.category.CategoryEntity
import dev.emoritz.grosh.entities.category.CategoryType

/**
 * Local access to expense and income categories.
 */
@Dao
interface CategoryDao {

    @Insert
    suspend fun insertCategories(categories: List<CategoryEntity>)

    @Query("SELECT * FROM categories WHERE id = :id AND isDeleted = 0")
    suspend fun getCategory(id: String): CategoryEntity?

    @Query("SELECT * FROM categories WHERE type = :type AND isDeleted = 0 ORDER BY id")
    suspend fun getCategories(type: CategoryType): List<CategoryEntity>
}
