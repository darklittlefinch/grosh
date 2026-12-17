package dev.emoritz.grosh.data.local.entities.currency

import androidx.room3.Entity
import androidx.room3.PrimaryKey

/**
 * Local currency catalog entry and its availability for selection.
 *
 * @property updatedAt Last modification time in Unix epoch milliseconds.
 */
@Entity(tableName = "currencies")
data class CurrencyEntity(
    @PrimaryKey val code: String,
    val isSelectable: Boolean,
    val updatedAt: Long,
)
