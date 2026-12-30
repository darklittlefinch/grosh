package dev.emoritz.grosh.di

import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import dev.emoritz.grosh.data.local.database.GroshDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

/**
 * Dependency bindings for the local Room database and its DAOs.
 */
val databaseModule = module {

    single {
        Room.databaseBuilder<GroshDatabase>(androidContext(), "grosh.db")
            .setDriver(AndroidSQLiteDriver())
            .build()
    }

    single { get<GroshDatabase>().accountDao() }
    single { get<GroshDatabase>().accountCurrencyPeriodDao() }
    single { get<GroshDatabase>().operationDao() }

    single { get<GroshDatabase>().categoryDao() }
    single { get<GroshDatabase>().subcategoryDao() }
}
