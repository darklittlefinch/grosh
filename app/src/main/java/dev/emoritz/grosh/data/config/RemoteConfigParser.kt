package dev.emoritz.grosh.data.config

import dev.emoritz.grosh.data.mappers.category.toCategories
import dev.emoritz.grosh.data.mappers.currency.toCurrencies
import dev.emoritz.grosh.data.mappers.settings.toDiagramSettings
import dev.emoritz.grosh.data.mappers.settings.toPushSettings
import dev.emoritz.grosh.data.remote.entities.category.CategoriesDto
import dev.emoritz.grosh.data.remote.entities.currency.CurrencyDto
import dev.emoritz.grosh.data.remote.entities.settings.DiagramSettingsDto
import dev.emoritz.grosh.data.remote.entities.settings.PushSettingsDto
import dev.emoritz.grosh.entities.category.Categories
import dev.emoritz.grosh.entities.currency.Currency
import dev.emoritz.grosh.entities.settings.DiagramSettings
import dev.emoritz.grosh.entities.settings.PushSettings
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

/**
 * Decoder for the published application configuration JSON values.
 */
object RemoteConfigParser {

    private val json = Json {
        ignoreUnknownKeys = true
        explicitNulls = false
    }

    fun parseCurrencies(raw: String): List<Currency>? = decode<List<CurrencyDto>>(raw)?.toCurrencies()

    fun parseDefaultCategories(raw: String): Categories? = decode<CategoriesDto>(raw)?.toCategories()

    fun parseDiagramSettings(raw: String): DiagramSettings? =
        decode<DiagramSettingsDto>(raw)?.toDiagramSettings()

    fun parsePushSettings(raw: String): PushSettings? = decode<PushSettingsDto>(raw)?.toPushSettings()

    private inline fun <reified T> decode(raw: String): T? {
        // A decoding failure leaves the bundled value available as a fallback.
        return try {
            json.decodeFromString<T>(raw)
        } catch (_: SerializationException) {
            null
        }
    }
}
