package com.max77.skeleton.di

import com.max77.skeleton.navigation.TrackerDetailsNavigator
import com.max77.skeleton.navigation.TrackerDetailsNavigatorImpl
import com.max77.skeleton.navigation.TrackerListNavigator
import com.max77.skeleton.navigation.TrackerListNavigatorImpl
import com.max77.skeleton.navigation.TrackerMapNavigator
import com.max77.skeleton.navigation.TrackerMapNavigatorImpl
import com.max77.skeleton.navigation.common.NavControllerProvider
import org.koin.dsl.module

val appModule = module {
    single { NavControllerProvider() }
    single<TrackerListNavigator> { TrackerListNavigatorImpl(get()) }
    single<TrackerDetailsNavigator> { TrackerDetailsNavigatorImpl(get()) }
    single<TrackerMapNavigator> { TrackerMapNavigatorImpl(get()) }
}