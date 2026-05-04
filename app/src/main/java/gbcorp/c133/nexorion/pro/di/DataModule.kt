package gbcorp.c133.nexorion.pro.di

import gbcorp.c133.nexorion.pro.data.repository.NXORBookingRepository
import gbcorp.c133.nexorion.pro.data.repository.NXOROnboardingRepo
import gbcorp.c133.nexorion.pro.data.repository.NXORServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        NXOROnboardingRepo(
            nxorOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { NXORServiceRepository() }

    single{
        NXORBookingRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}