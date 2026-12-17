package dev.emoritz.grosh.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import dev.emoritz.grosh.data.local.entities.operation.OperationEntity
import dev.emoritz.grosh.entities.operation.OperationType

/**
 * Local access to financial operations, history, and statistics.
 */
@Dao
interface OperationDao {

    @Insert
    suspend fun insertOperation(operation: OperationEntity)

    @Query("SELECT * FROM transactions WHERE id = :id")
    suspend fun getOperation(id: String): OperationEntity?

    @Query(
        """
        UPDATE transactions
        SET currencyPeriodId = :currencyPeriodId,
            type = :type,
            amountMinor = :amountMinor,
            occurredAt = :occurredAt,
            categoryId = :categoryId,
            subcategoryId = :subcategoryId,
            comment = :comment,
            updatedAt = :updatedAt
        WHERE id = :id
          AND isDeleted = 0
          AND type IN ('EXPENSE', 'INCOME')
          AND :type IN ('EXPENSE', 'INCOME')
        """,
    )
    suspend fun updateOperation(
        id: String,
        currencyPeriodId: String,
        type: OperationType,
        amountMinor: Long,
        occurredAt: Long,
        categoryId: String,
        subcategoryId: String?,
        comment: String?,
        updatedAt: Long,
    ): Int

    @Query(
        """
        UPDATE transactions SET isDeleted = 1, updatedAt = :updatedAt
        WHERE id = :id AND isDeleted = 0 AND type IN ('EXPENSE', 'INCOME')
        """,
    )
    suspend fun markOperationDeleted(id: String, updatedAt: Long): Int

    @Query(
        """
        UPDATE transactions SET isDeleted = 0, updatedAt = :updatedAt
        WHERE id = :id AND isDeleted = 1 AND type IN ('EXPENSE', 'INCOME')
        """,
    )
    suspend fun restoreOperation(id: String, updatedAt: Long): Int

    @Query(
        """
        SELECT operation.* FROM transactions AS operation
        INNER JOIN account_currency_periods AS period ON period.id = operation.currencyPeriodId
        INNER JOIN accounts AS account ON account.id = period.accountId
        WHERE account.id = :accountId
          AND account.isDeleted = 0
          AND period.isDeleted = 0
          AND operation.isDeleted = 0
          AND operation.type IN ('EXPENSE', 'INCOME', 'BALANCE_ADJUSTMENT')
          AND (:type IS NULL OR operation.type = :type)
          AND (:fromInclusive IS NULL OR operation.occurredAt >= :fromInclusive)
          AND (:toExclusive IS NULL OR operation.occurredAt < :toExclusive)
          AND (:includeAllCategories OR operation.categoryId IN (:categoryIds))
        ORDER BY operation.occurredAt DESC, operation.createdAt DESC, operation.id DESC
        """,
    )
    suspend fun getOperationHistory(
        accountId: String,
        type: OperationType? = null,
        fromInclusive: Long? = null,
        toExclusive: Long? = null,
        categoryIds: List<String> = emptyList(),
        includeAllCategories: Boolean = categoryIds.isEmpty(),
    ): List<OperationEntity>

    /**
     * Operations for one currency period so amounts can be aggregated in the same currency.
     */
    @Query(
        """
        SELECT operation.* FROM transactions AS operation
        INNER JOIN account_currency_periods AS period ON period.id = operation.currencyPeriodId
        INNER JOIN accounts AS account ON account.id = period.accountId
        WHERE period.id = :currencyPeriodId
          AND account.isDeleted = 0
          AND period.isDeleted = 0
          AND operation.isDeleted = 0
          AND operation.type IN ('EXPENSE', 'INCOME')
          AND operation.occurredAt >= :fromInclusive
          AND operation.occurredAt < :toExclusive
        """,
    )
    suspend fun getOperationsForStatistics(
        currencyPeriodId: String,
        fromInclusive: Long,
        toExclusive: Long,
    ): List<OperationEntity>
}
