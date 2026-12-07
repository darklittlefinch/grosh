package dev.emoritz.grosh.domain.repositories

import dev.emoritz.grosh.entities.Categories
import dev.emoritz.grosh.entities.Currency
import dev.emoritz.grosh.entities.DiagramSettings
import dev.emoritz.grosh.entities.PushSettings

/**
 * Contract for validated application settings.
 */
interface RemoteConfigRepository {

    suspend fun getCurrencies(): List<Currency>

    suspend fun getDefaultCategories(): Categories

    suspend fun getMaxCategoriesBeforeOther(): DiagramSettings

    suspend fun getPushSettings(): PushSettings
}
