package com.max77.skeleton.feature.tracker_map.di

import com.max77.skeleton.feature.tracker_map.viewmodel.TrackerMapViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val trackerMapModule = module {
    viewModel { TrackerMapViewModel(get(), get()) }
}