package com.max77.skeleton.feature.tracker_list.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.max77.skeleton.coreui.viewstate.ViewState
import com.max77.skeleton.domain.repository.TrackerRepository
import com.max77.skeleton.feature.tracker_list.model.TrackerViewData
import com.max77.skeleton.navigation.TrackerDetailsNavigator
import com.max77.skeleton.navigation.TrackerMapNavigator
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TrackerListViewModel(
    private val trackerDetailsNavigator: TrackerDetailsNavigator,
    private val trackerMapNavigator: TrackerMapNavigator,
    private val trackerRepository: TrackerRepository,
) : ViewModel() {

    private var loadingJob: Job? = null

    private val _viewState = MutableStateFlow<ViewState<List<TrackerViewData>>>(ViewState.Loading)
    val viewState = _viewState.asStateFlow()

    init {
        onRefresh()
    }

    fun onRefresh() {
        loadingJob?.cancel()
        loadingJob = viewModelScope.launch {
            _viewState.value = ViewState.Loading
            _viewState.value = ViewState.fromResult(trackerRepository.getTrackers()) {
                it.map { tracker -> TrackerViewData.from(tracker) }
            }
        }
    }

    fun onTrackerClicked(trackerId: String) {
        trackerDetailsNavigator.navigateToTrackerDetails(trackerId)
    }

    fun onGoToMap() {
        trackerMapNavigator.navigateToTrackerMap()
    }
}
