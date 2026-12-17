package dev.emoritz.grosh.entities.account

/**
 * Financial account with a stable identity across currency changes.
 *
 * @property updatedAt Last modification time in Unix epoch milliseconds.
 */
data class Account(
    val id: String,
    val name: String,

    val updatedAt: Long,
    val isDeleted: Boolean,
)
