package com.max77.feature.tracker_details.di

import com.max77.feature.tracker_details.ui.TrackerDetailsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val trackerDetailsModule = module {
    viewModel { (trackerId: String) -> TrackerDetailsViewModel(trackerId) }
}