package dev.emoritz.grosh.di

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import dev.emoritz.grosh.BuildConfig
import dev.emoritz.grosh.data.config.FirebaseRemoteConfigService
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

/**
 * Dependency bindings for application services.
 */
val servicesModule = module {

    single(createdAtStart = true) {
        FirebaseRemoteConfigService(
            remoteConfig = FirebaseRemoteConfig.getInstance(),
            assets = androidContext().assets,
            isDebugBuild = BuildConfig.DEBUG,
        )
    }
}
