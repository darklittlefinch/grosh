package dev.emoritz.grosh.entities.account

/**
 * Currency and balances of an account within a single currency period.
 *
 * @property startsAt Inclusive start in Unix epoch milliseconds.
 * @property endsAt Exclusive end in Unix epoch milliseconds, or null for an open period.
 * @property openingBalanceMinor Opening balance in the currency's minor units.
 * @property currentBalanceMinor Current balance in the currency's minor units.
 * @property updatedAt Last modification time in Unix epoch milliseconds.
 */
data class AccountCurrencyPeriod(
    val id: String,
    val accountId: String,
    val currencyCode: String,

    val startsAt: Long,
    val endsAt: Long?,

    val openingBalanceMinor: Long,
    val currentBalanceMinor: Long,

    val updatedAt: Long,
    val isDeleted: Boolean,
)
