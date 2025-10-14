package com.max77.skeleton.feature.tracker_map.model

import com.google.android.gms.maps.model.LatLng
import com.max77.skeleton.coreui.utils.orUnknown
import com.max77.skeleton.domain.model.Tracker
import com.max77.skeleton.domain.model.TrackerState

data class TrackerMapViewData(
    val id: String,
    val label: String,
    val latLng: LatLng,
    val speed: Int,
    val headingDegrees: Float,
    val imageUrl: String? = null,
) {
    companion object {
        fun fromOrNull(tracker: Tracker, state: TrackerState) = if (
            tracker.id == null || tracker.label.isNullOrBlank() || state.gps == null
        ) null else TrackerMapViewData(
            id = tracker.id.toString(),
            label = tracker.label.orUnknown(),
            latLng = LatLng(state.gps?.location?.lat ?: 0.0, state.gps?.location?.lng ?: 0.0),
            speed = state.gps?.speed ?: 0,
            headingDegrees = state.gps?.heading?.toFloat() ?: 0f,
            imageUrl = tracker.avatarFileName,
        )
    }
}