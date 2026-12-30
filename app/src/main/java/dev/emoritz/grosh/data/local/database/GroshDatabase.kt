package dev.emoritz.grosh.data.local.database

import androidx.room3.Database
import androidx.room3.RoomDatabase
import dev.emoritz.grosh.data.local.dao.AccountCurrencyPeriodDao
import dev.emoritz.grosh.data.local.dao.AccountDao
import dev.emoritz.grosh.data.local.dao.CategoryDao
import dev.emoritz.grosh.data.local.dao.OperationDao
import dev.emoritz.grosh.data.local.dao.SubcategoryDao
import dev.emoritz.grosh.data.local.entities.account.AccountCurrencyPeriodEntity
import dev.emoritz.grosh.data.local.entities.account.AccountEntity
import dev.emoritz.grosh.data.local.entities.category.CategoryEntity
import dev.emoritz.grosh.data.local.entities.category.SubcategoryEntity
import dev.emoritz.grosh.data.local.entities.currency.CurrencyEntity
import dev.emoritz.grosh.data.local.entities.operation.OperationEntity

/**
 * Room database for Grosh accounts, operations, and reference data.
 */
@Database(
    entities = [
        AccountEntity::class,
        AccountCurrencyPeriodEntity::class,
        OperationEntity::class,
        CategoryEntity::class,
        SubcategoryEntity::class,
        CurrencyEntity::class,
    ],
    version = 1,
)
abstract class GroshDatabase : RoomDatabase() {

    abstract fun accountDao(): AccountDao

    abstract fun accountCurrencyPeriodDao(): AccountCurrencyPeriodDao

    abstract fun operationDao(): OperationDao

    abstract fun categoryDao(): CategoryDao

    abstract fun subcategoryDao(): SubcategoryDao
}
