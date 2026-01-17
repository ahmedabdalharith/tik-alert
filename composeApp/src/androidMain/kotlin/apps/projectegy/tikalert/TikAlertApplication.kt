package apps.projectegy.tikalert

import android.app.Application
import apps.projectegy.tikalert.data.settings.initializeAppContext
import apps.projectegy.tikalert.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class TikAlertApplication : Application(){
    override fun onCreate() {
        super.onCreate()
        initializeAppContext(this)
        startKoin {
            androidContext(this@TikAlertApplication)
            modules(appModules)
        }
    }
}