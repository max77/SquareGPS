package com.max77.skeleton

import android.app.Application
import com.max77.feature.tracker_details.di.trackerDetailsModule
import com.max77.skeleton.data.remote.di.remoteDataModule
import com.max77.skeleton.data.repository.di.repositoryModule
import com.max77.skeleton.di.appModule
import com.max77.skeleton.feature.tracker_list.di.trackerListModule
import com.max77.skeleton.feature.tracker_map.di.trackerMapModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class SkeletonApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@SkeletonApplication)
            modules(
                appModule,
                remoteDataModule,
                repositoryModule,
                trackerListModule,
                trackerDetailsModule,
                trackerMapModule
            )

        }
    }
}