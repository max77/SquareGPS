package com.max77.skeleton.feature.tracker_list.ui

import androidx.lifecycle.ViewModel
import com.max77.skeleton.navigation.TrackerDetailsNavigator

class TrackerListViewModel(private val trackerDetailsNavigator: TrackerDetailsNavigator) :
    ViewModel() {

    fun onTrackerClicked(trackerId: String) {
        trackerDetailsNavigator.navigateToTrackerDetails(trackerId)
    }
}