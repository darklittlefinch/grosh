package dev.emoritz.grosh.data.mappers.settings

import dev.emoritz.grosh.data.remote.entities.settings.DiagramSettingsDto
import dev.emoritz.grosh.data.remote.entities.settings.PushSettingsDto
import dev.emoritz.grosh.entities.settings.DiagramSettings
import dev.emoritz.grosh.entities.settings.PushSettings

fun DiagramSettingsDto.toDiagramSettings(): DiagramSettings? {
    val maxCategories = maxCategoriesBeforeOther?.takeIf { it > 0 } ?: return null

    return DiagramSettings(maxCategoriesBeforeOther = maxCategories)
}

fun PushSettingsDto.toPushSettings(): PushSettings? {
    val isPushRemindersEnabled = pushRemindersEnabled ?: return null

    return PushSettings(isPushRemindersEnabled = isPushRemindersEnabled)
}
