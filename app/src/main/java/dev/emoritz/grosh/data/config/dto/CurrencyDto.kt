package dev.emoritz.grosh.data.config.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Remote Config payload for one currency.
 */
@Serializable
data class CurrencyDto(
    @SerialName("code") val code: String?,
    @SerialName("selectable") val isSelectable: Boolean?,
)
