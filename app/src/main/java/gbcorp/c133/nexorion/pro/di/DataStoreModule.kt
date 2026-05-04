package gbcorp.c133.nexorion.pro.di

import gbcorp.c133.nexorion.pro.data.datastore.NXOROnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { NXOROnboardingPrefs(androidContext()) }
}