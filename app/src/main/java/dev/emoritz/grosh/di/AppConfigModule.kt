package dev.emoritz.grosh.di

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import dev.emoritz.grosh.BuildConfig
import dev.emoritz.grosh.data.config.FirebaseAppConfig
import dev.emoritz.grosh.domain.config.AppConfig
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

/**
 * Dependency bindings for application settings.
 */
val appConfigModule = module {
    single<AppConfig>(createdAtStart = true) {
        FirebaseAppConfig(
            remoteConfig = FirebaseRemoteConfig.getInstance(),
            assets = androidContext().assets,
            isDebugBuild = BuildConfig.DEBUG,
        )
    }
}
