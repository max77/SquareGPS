package com.max77.skeleton.feature.tracker_list.di

import com.max77.skeleton.feature.tracker_list.viewmodel.TrackerListViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val trackerListModule = module {
    viewModel { TrackerListViewModel(get(), get(), get()) }
}