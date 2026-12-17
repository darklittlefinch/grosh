package dev.emoritz.grosh.data.local.entities.account

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey

/**
 * Currency and balances for a period of a financial account.
 *
 * @property currencyCode ISO 4217 currency code.
 * @property startsAt Inclusive start in Unix epoch milliseconds.
 * @property endsAt Exclusive end in Unix epoch milliseconds, or null for an open period.
 * @property openingBalanceMinor Opening balance in the currency's minor units.
 * @property currentBalanceMinor Balance after the period's operations, in the same minor units.
 * @property updatedAt Last modification time in Unix epoch milliseconds.
 * @property isDeleted Flag for a soft-deleted period.
 */
@Entity(
    tableName = "account_currency_periods",
    foreignKeys = [
        ForeignKey(
            entity = AccountEntity::class,
            parentColumns = ["id"],
            childColumns = ["accountId"],
            onDelete = ForeignKey.RESTRICT,
        ),
    ],
    indices = [Index(value = ["accountId", "startsAt"])],
)
data class AccountCurrencyPeriodEntity(
    @PrimaryKey val id: String,
    val accountId: String,
    val currencyCode: String,
    val startsAt: Long,
    val endsAt: Long?,
    val openingBalanceMinor: Long,
    val currentBalanceMinor: Long,
    val updatedAt: Long,
    val isDeleted: Boolean = false,
)
