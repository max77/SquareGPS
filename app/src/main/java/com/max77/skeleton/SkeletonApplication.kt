package com.max77.skeleton

import android.app.Application
import com.max77.skeleton.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class SkeletonApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@SkeletonApplication)
            modules(appModule)
        }
    }
}