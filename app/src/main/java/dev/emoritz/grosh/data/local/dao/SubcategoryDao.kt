package dev.emoritz.grosh.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import dev.emoritz.grosh.data.local.entities.category.SubcategoryEntity

/**
 * Local access to subcategories within expense and income categories.
 */
@Dao
interface SubcategoryDao {

    @Insert
    suspend fun insertSubcategories(subcategories: List<SubcategoryEntity>)

    @Query(
        """
        SELECT subcategory.* FROM subcategories AS subcategory
        INNER JOIN categories AS category ON category.id = subcategory.categoryId
        WHERE subcategory.categoryId = :categoryId
          AND subcategory.id = :id
          AND subcategory.isDeleted = 0
          AND category.isDeleted = 0
        """,
    )
    suspend fun getSubcategory(categoryId: String, id: String): SubcategoryEntity?

    @Query(
        """
        SELECT subcategory.* FROM subcategories AS subcategory
        INNER JOIN categories AS category ON category.id = subcategory.categoryId
        WHERE subcategory.categoryId = :categoryId
          AND subcategory.isDeleted = 0
          AND category.isDeleted = 0
        ORDER BY subcategory.id
        """,
    )
    suspend fun getSubcategories(categoryId: String): List<SubcategoryEntity>
}
