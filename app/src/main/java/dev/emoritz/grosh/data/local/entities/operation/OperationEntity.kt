package dev.emoritz.grosh.data.local.entities.operation

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey
import dev.emoritz.grosh.data.local.entities.account.AccountCurrencyPeriodEntity
import dev.emoritz.grosh.entities.operation.OperationType

/**
 * Local record of a financial operation in an account's currency period.
 *
 * @property currencyPeriodId Period that identifies the account and the operation's currency.
 * @property amountMinor Positive amount for an expense or income, or signed delta for a balance adjustment, in minor units.
 * @property occurredAt Time of the operation in Unix epoch milliseconds.
 * @property createdAt Time the record was created in Unix epoch milliseconds.
 * @property updatedAt Last modification time in Unix epoch milliseconds.
 * @property categoryId Category for an expense or income. Null for a balance adjustment.
 * @property subcategoryId Optional subcategory within the operation's category.
 * @property targetBalanceMinor Original target balance in minor units, set only for a balance adjustment.
 * @property isDeleted Flag for a soft-deleted operation.
 */
@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(
            entity = AccountCurrencyPeriodEntity::class,
            parentColumns = ["id"],
            childColumns = ["currencyPeriodId"],
            onDelete = ForeignKey.RESTRICT,
        ),
    ],
    indices = [Index(value = ["currencyPeriodId", "occurredAt"])],
)
data class OperationEntity(
    @PrimaryKey val id: String,
    val currencyPeriodId: String,
    val type: OperationType,
    val amountMinor: Long,
    val occurredAt: Long,
    val createdAt: Long,
    val updatedAt: Long,
    val categoryId: String? = null,
    val subcategoryId: String? = null,
    val comment: String? = null,
    val targetBalanceMinor: Long? = null,
    val isDeleted: Boolean = false,
)
