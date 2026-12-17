package dev.emoritz.grosh.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import dev.emoritz.grosh.data.local.entities.account.AccountEntity

/**
 * Local access to financial accounts.
 */
@Dao
interface AccountDao {

    @Insert
    suspend fun insertAccount(account: AccountEntity)

    @Query("SELECT * FROM accounts WHERE id = :id AND isDeleted = 0")
    suspend fun getAccount(id: String): AccountEntity?

    @Query("SELECT * FROM accounts WHERE isDeleted = 0 ORDER BY name, id")
    suspend fun getAccounts(): List<AccountEntity>

    @Update
    suspend fun updateAccount(account: AccountEntity): Int
}
