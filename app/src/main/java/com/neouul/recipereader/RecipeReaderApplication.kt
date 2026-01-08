package com.neouul.recipereader

import android.app.Application
import com.neouul.recipereader.core.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class RecipeReaderApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@RecipeReaderApplication)
            modules(appModule)
        }
    }
}
