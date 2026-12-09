package dev.emoritz.grosh.data.repositories

import dev.emoritz.grosh.data.config.FirebaseRemoteConfigService
import dev.emoritz.grosh.data.config.RemoteConfigKeys
import dev.emoritz.grosh.data.config.RemoteConfigParser
import dev.emoritz.grosh.domain.repositories.RemoteConfigRepository
import dev.emoritz.grosh.entities.category.Categories
import dev.emoritz.grosh.entities.currency.Currency
import dev.emoritz.grosh.entities.settings.DiagramSettings
import dev.emoritz.grosh.entities.settings.PushSettings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repository for validated application settings and their bundled fallback values.
 */
class RemoteConfigRepositoryImpl(
    private val remoteConfigService: FirebaseRemoteConfigService,
) : RemoteConfigRepository {

    override suspend fun getCurrencies(): List<Currency> {
        return readValue(
            key = RemoteConfigKeys.CURRENCIES,
            decode = RemoteConfigParser::parseCurrencies
        ).orEmpty()
    }

    override suspend fun getDefaultCategories(): Categories {
        return readValue(
            key = RemoteConfigKeys.DEFAULT_CATEGORIES,
            decode = RemoteConfigParser::parseDefaultCategories,
        ) ?: Categories(
            expenses = emptyList(),
            incomes = emptyList()
        )
    }

    override suspend fun getMaxCategoriesBeforeOther(): DiagramSettings {
        return readValue(
            key = RemoteConfigKeys.DIAGRAM,
            decode = RemoteConfigParser::parseDiagramSettings
        ) ?: DiagramSettings(maxCategoriesBeforeOther = 0)
    }

    override suspend fun getPushSettings(): PushSettings {
        return readValue(
            key = RemoteConfigKeys.PUSH,
            decode = RemoteConfigParser::parsePushSettings
        ) ?: PushSettings(isPushRemindersEnabled = false)
    }

    private suspend fun <T : Any> readValue(
        key: String,
        decode: (String) -> T?,
    ): T? {
        return withContext(Dispatchers.IO) {
            val value = remoteConfigService.getValue(key)
            value?.let(decode)
                ?: remoteConfigService.getDefaultValue(key)?.takeUnless { it == value }?.let(decode)
        }
    }
}
