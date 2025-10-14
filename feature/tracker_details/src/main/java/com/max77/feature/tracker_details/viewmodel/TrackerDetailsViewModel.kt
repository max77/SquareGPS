package com.max77.feature.tracker_details.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.max77.feature.tracker_details.model.TrackerDetailsViewData
import com.max77.skeleton.coreui.viewstate.ViewState
import com.max77.skeleton.domain.repository.TrackerRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TrackerDetailsViewModel(
    private val trackerId: String,
    private val trackerRepository: TrackerRepository,
) : ViewModel() {
    private val _viewState = MutableStateFlow<ViewState<TrackerDetailsViewData>>(ViewState.Loading)
    val viewState = _viewState.asStateFlow()

    init {
        viewModelScope.launch {
            _viewState.value = ViewState.Loading
            delay(2000)
            _viewState.value =
                ViewState.fromResult(trackerRepository.getTrackerDetails(trackerId.toInt())) {
                    TrackerDetailsViewData.from(it)
                }
        }
    }
}
