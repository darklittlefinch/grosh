package dev.emoritz.grosh.data.config.dto

import kotlinx.serialization.Serializable

/**
 * Remote Config payload for reminder settings.
 */
@Serializable
data class PushSettingsDto(val pushRemindersEnabled: Boolean?)
