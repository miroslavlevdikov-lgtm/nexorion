package gbcorp.c133.nexorion.pro

import android.app.Application
import gbcorp.c133.nexorion.pro.di.dataModule
import gbcorp.c133.nexorion.pro.di.dispatcherModule
import gbcorp.c133.nexorion.pro.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class NXORApp : Application() {

    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@NXORApp)
            modules(appModules)
        }
    }
}
