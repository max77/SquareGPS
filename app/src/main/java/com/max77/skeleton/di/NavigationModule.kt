package com.max77.skeleton.di

import com.max77.skeleton.navigation.NavControllerProvider
import com.max77.skeleton.navigation.TrackerDetailsNavigator
import com.max77.skeleton.navigation.TrackerDetailsNavigatorImpl
import com.max77.skeleton.navigation.TrackerListNavigator
import com.max77.skeleton.navigation.TrackerListNavigatorImpl
import org.koin.dsl.module

val navigationModule = module {
    single { NavControllerProvider() }
    single<TrackerListNavigator> { TrackerListNavigatorImpl(get()) }
    single<TrackerDetailsNavigator> { TrackerDetailsNavigatorImpl(get()) }
}