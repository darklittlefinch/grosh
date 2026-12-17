package dev.emoritz.grosh.entities.operation

/**
 * Financial operation associated with an account's currency period.
 *
 * @property amountMinor Positive expense or income amount, or signed balance adjustment, in minor units.
 * @property occurredAt Time of the operation in Unix epoch milliseconds.
 * @property createdAt Creation time in Unix epoch milliseconds.
 * @property updatedAt Last modification time in Unix epoch milliseconds.
 * @property targetBalanceMinor Original target balance in minor units for a balance adjustment.
 */
data class Operation(
    val id: String,
    val currencyPeriodId: String,
    val type: OperationType,
    val amountMinor: Long,
    val targetBalanceMinor: Long?,

    val categoryId: String?,
    val subcategoryId: String?,
    val comment: String?,

    val occurredAt: Long,
    val createdAt: Long,
    val updatedAt: Long,
    val isDeleted: Boolean,
)
