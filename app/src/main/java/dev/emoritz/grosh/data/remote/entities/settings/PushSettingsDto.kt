package dev.emoritz.grosh.data.remote.entities.settings

import kotlinx.serialization.Serializable

/**
 * Remote Config payload for reminder settings.
 */
@Serializable
data class PushSettingsDto(val pushRemindersEnabled: Boolean?)
