package dev.emoritz.grosh.domain.repositories

import dev.emoritz.grosh.entities.category.Categories
import dev.emoritz.grosh.entities.currency.Currency
import dev.emoritz.grosh.entities.settings.DiagramSettings
import dev.emoritz.grosh.entities.settings.PushSettings

/**
 * Contract for validated application settings.
 */
interface RemoteConfigRepository {

    suspend fun getCurrencies(): List<Currency>

    suspend fun getDefaultCategories(): Categories

    suspend fun getMaxCategoriesBeforeOther(): DiagramSettings

    suspend fun getPushSettings(): PushSettings
}
