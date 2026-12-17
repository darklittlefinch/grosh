package dev.emoritz.grosh.data.config

import dev.emoritz.grosh.data.remote.entities.category.CategoriesDto
import dev.emoritz.grosh.data.remote.entities.category.CategoryDto
import dev.emoritz.grosh.data.remote.entities.category.SubcategoryDto
import dev.emoritz.grosh.data.remote.entities.currency.CurrencyDto
import dev.emoritz.grosh.data.remote.entities.settings.DiagramSettingsDto
import dev.emoritz.grosh.data.remote.entities.settings.PushSettingsDto
import dev.emoritz.grosh.entities.category.Categories
import dev.emoritz.grosh.entities.category.Category
import dev.emoritz.grosh.entities.category.Subcategory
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

    fun parseCurrencies(raw: String): List<Currency>? {
        val currencies = decode<List<CurrencyDto>>(raw) ?: return null
        return currencies.map { currency ->
            val code = currency.code?.takeIf { it.isNotBlank() } ?: return null
            val isSelectable = currency.isSelectable ?: return null
            Currency(code = code, isSelectable = isSelectable)
        }
    }

    fun parseDefaultCategories(raw: String): Categories? {
        val categories = decode<CategoriesDto>(raw) ?: return null
        val expenses = categories.expenses?.mapValid(::parseCategory) ?: return null
        val incomes = categories.incomes?.mapValid(::parseCategory) ?: return null

        return Categories(expenses = expenses, incomes = incomes)
    }

    fun parseDiagramSettings(raw: String): DiagramSettings? {
        val settings = decode<DiagramSettingsDto>(raw) ?: return null
        val maxCategoriesBeforeOther = settings.maxCategoriesBeforeOther?.takeIf { it > 0 }
            ?: return null

        return DiagramSettings(maxCategoriesBeforeOther = maxCategoriesBeforeOther)
    }

    fun parsePushSettings(raw: String): PushSettings? {
        val settings = decode<PushSettingsDto>(raw) ?: return null
        val isPushRemindersEnabled = settings.pushRemindersEnabled ?: return null

        return PushSettings(isPushRemindersEnabled = isPushRemindersEnabled)
    }

    private fun parseCategory(category: CategoryDto): Category? {
        val id = category.id?.takeIf { it.isNotBlank() } ?: return null
        val nameKey = category.nameKey?.takeIf { it.isNotBlank() } ?: return null
        val subcategories = category.subcategories.orEmpty().mapValid(::parseSubcategory)
            ?: return null

        return Category(id = id, nameKey = nameKey, subcategories = subcategories)
    }

    private fun parseSubcategory(subcategory: SubcategoryDto): Subcategory? {
        val id = subcategory.id?.takeIf { it.isNotBlank() } ?: return null
        val nameKey = subcategory.nameKey?.takeIf { it.isNotBlank() } ?: return null

        return Subcategory(id = id, nameKey = nameKey)
    }

    private inline fun <T, R : Any> List<T>.mapValid(transform: (T) -> R?): List<R>? {
        return map { transform(it) ?: return null }
    }

    private inline fun <reified T> decode(raw: String): T? {
        // A decoding failure leaves the bundled value available as a fallback.
        return try {
            json.decodeFromString<T>(raw)
        } catch (_: SerializationException) {
            null
        }
    }
}
