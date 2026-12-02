package dev.emoritz.grosh.di

import dev.emoritz.grosh.data.config.FirebaseAppConfig
import dev.emoritz.grosh.domain.config.AppConfig
import org.koin.dsl.module

/**
 * Dependency bindings for application settings.
 */
val appConfigModule = module {
    single<AppConfig> { FirebaseAppConfig() }
}
