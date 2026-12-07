package dev.emoritz.grosh.data.config.dto

import kotlinx.serialization.Serializable

/**
 * Remote Config payload for chart settings.
 */
@Serializable
data class DiagramSettingsDto(val maxCategoriesBeforeOther: Int?)
