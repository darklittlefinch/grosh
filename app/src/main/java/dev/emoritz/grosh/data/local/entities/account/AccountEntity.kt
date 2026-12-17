package dev.emoritz.grosh.data.local.entities.account

import androidx.room3.Entity
import androidx.room3.PrimaryKey

/**
 * Local record for a financial account across its currency periods.
 *
 * @property updatedAt Last modification time in Unix epoch milliseconds.
 * @property isDeleted Flag for a soft-deleted account.
 */
@Entity(tableName = "accounts")
data class AccountEntity(
    @PrimaryKey val id: String,
    val name: String,
    val updatedAt: Long,
    val isDeleted: Boolean = false,
)
