package dev.emoritz.grosh.di

import dev.emoritz.grosh.data.repositories.RemoteConfigRepositoryImpl
import dev.emoritz.grosh.domain.repositories.RemoteConfigRepository
import org.koin.dsl.module

/**
 * Declares repository dependencies.
 */
val repositoriesModule = module {
    single<RemoteConfigRepository> { RemoteConfigRepositoryImpl(get()) }
}
