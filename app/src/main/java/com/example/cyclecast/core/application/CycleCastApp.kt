package com.example.cyclecast.core.application

import android.app.Application
import com.example.cyclecast.di.module
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class CycleCastApp : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@CycleCastApp)
            modules(module)
        }
    }
}