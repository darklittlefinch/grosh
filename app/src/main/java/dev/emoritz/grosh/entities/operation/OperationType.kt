package dev.emoritz.grosh.entities.operation

/**
 * Type of financial operation in the application model.
 *
 * Room persists these names in the transactions table.
 */
enum class OperationType {

    EXPENSE,
    INCOME,
    BALANCE_ADJUSTMENT,
    TRANSFER,
}
