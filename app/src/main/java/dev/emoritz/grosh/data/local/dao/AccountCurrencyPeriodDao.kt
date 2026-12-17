package dev.emoritz.grosh.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import dev.emoritz.grosh.data.local.entities.account.AccountCurrencyPeriodEntity

/**
 * Local access to currency periods and their balances.
 */
@Dao
interface AccountCurrencyPeriodDao {

    @Insert
    suspend fun insertCurrencyPeriod(period: AccountCurrencyPeriodEntity)

    @Query("SELECT * FROM account_currency_periods WHERE id = :id AND isDeleted = 0")
    suspend fun getCurrencyPeriod(id: String): AccountCurrencyPeriodEntity?

    @Query(
        """
        SELECT * FROM account_currency_periods
        WHERE accountId = :accountId AND isDeleted = 0 AND endsAt IS NULL
        ORDER BY startsAt DESC, id DESC
        LIMIT 1
        """,
    )
    suspend fun getOpenCurrencyPeriod(accountId: String): AccountCurrencyPeriodEntity?

    @Query(
        """
        SELECT * FROM account_currency_periods
        WHERE accountId = :accountId
          AND isDeleted = 0
          AND startsAt <= :occurredAt
          AND (endsAt IS NULL OR :occurredAt < endsAt)
        ORDER BY startsAt DESC, id DESC
        LIMIT 1
        """,
    )
    suspend fun getCurrencyPeriodAt(
        accountId: String,
        occurredAt: Long,
    ): AccountCurrencyPeriodEntity?

    @Query(
        """
        UPDATE account_currency_periods
        SET currentBalanceMinor = :balanceMinor, updatedAt = :updatedAt
        WHERE id = :id AND isDeleted = 0
        """,
    )
    suspend fun updateCurrencyPeriodBalance(id: String, balanceMinor: Long, updatedAt: Long): Int

    @Query(
        """
        UPDATE account_currency_periods
        SET endsAt = :endsAt, updatedAt = :updatedAt
        WHERE id = :id AND isDeleted = 0 AND endsAt IS NULL AND :endsAt > startsAt
        """,
    )
    suspend fun closeCurrencyPeriod(id: String, endsAt: Long, updatedAt: Long): Int
}
