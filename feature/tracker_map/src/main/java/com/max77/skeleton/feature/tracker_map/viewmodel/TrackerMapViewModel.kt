package com.max77.skeleton.feature.tracker_map.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.maps.model.LatLngBounds
import com.max77.skeleton.coreui.viewstate.ViewState
import com.max77.skeleton.domain.model.Tracker
import com.max77.skeleton.domain.repository.TrackerRepository
import com.max77.skeleton.domain.repository.TrackerStatesRepository
import com.max77.skeleton.feature.tracker_map.model.TrackerMapViewData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap

class TrackerMapViewModel(
    private val trackerStatesRepository: TrackerStatesRepository,
    private val trackerRepository: TrackerRepository,
) : ViewModel() {

    private val trackerIdToTrackerMap = ConcurrentHashMap<String, Tracker>()

    private val _viewState =
        MutableStateFlow<ViewState<List<TrackerMapViewData>>>(ViewState.Loading)
    val viewState = _viewState.asStateFlow()
    val viewBounds = MutableStateFlow<LatLngBounds?>(null)

    init {
        viewModelScope.launch {
            loadTrackers()

            trackerStatesRepository.getTrackerStatesFlow().collectLatest {
                _viewState.value = it.fold(
                    onSuccess = { states ->
                        states.states.mapNotNull { (id, state) ->
                            trackerIdToTrackerMap[id]?.let { tracker ->
                                TrackerMapViewData.fromOrNull(
                                    tracker,
                                    state
                                )
                            }
                        }.let { data -> ViewState.Success(data) }
                    },
                    onFailure = {
                        ViewState.Error(it)
                    }
                )

                (_viewState.value as? ViewState.Success)?.let {
                    viewBounds.value = calculateViewSpan(it.data)
                }
            }
        }
    }

    private suspend fun loadTrackers() {
        trackerRepository.getTrackers().onSuccess { trackers ->
            trackerIdToTrackerMap.apply {
                clear()
                putAll(trackers.associateBy { it.id.toString() })
            }
        }
    }

    private fun calculateViewSpan(trackersList: List<TrackerMapViewData>): LatLngBounds {
        val boundsBuilder = LatLngBounds.Builder()

        trackersList.forEach {
            boundsBuilder.include(it.latLng)
        }

        return boundsBuilder.build()
    }
}
