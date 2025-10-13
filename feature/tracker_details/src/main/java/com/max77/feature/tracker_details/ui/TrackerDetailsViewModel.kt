package com.max77.feature.tracker_details.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.max77.skeleton.coreui.viewstate.ViewState
import com.max77.skeleton.coreui.viewstate.loading
import com.max77.skeleton.coreui.viewstate.success
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

typealias TrackerDetailsViewState = ViewState<String>

class TrackerDetailsViewModel(trackerId: String) : ViewModel() {

    private val _state = MutableStateFlow<TrackerDetailsViewState>(ViewState.Loading)
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.loading()
            delay(2000)
            _state.success("BOOOOOO from $trackerId")
        }
    }
}