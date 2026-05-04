package gbcorp.c133.nexorion.pro.di

import gbcorp.c133.nexorion.pro.ui.viewmodel.NXORBookingViewModel
import gbcorp.c133.nexorion.pro.ui.viewmodel.NXORCheckoutViewModel
import gbcorp.c133.nexorion.pro.ui.viewmodel.NXOROnboardingVM
import gbcorp.c133.nexorion.pro.ui.viewmodel.NXORServiceDetailsViewModel
import gbcorp.c133.nexorion.pro.ui.viewmodel.NXORServiceViewModel
import gbcorp.c133.nexorion.pro.ui.viewmodel.NXORSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        NXORSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        NXOROnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        NXORServiceViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        NXORServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        NXORBookingViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        NXORCheckoutViewModel(
            bookingRepository = get(),
        )
    }
}