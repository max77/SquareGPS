package com.max77.skeleton.feature.tracker_list.model

import com.max77.skeleton.coreui.utils.orUnknown
import com.max77.skeleton.domain.model.Tracker

data class TrackerViewData(
    val id: String,
    val label: String,
    val imageUrl: String? = null,
) {
    companion object {
        fun from(tracker: Tracker) = TrackerViewData(
            id = tracker.id.toString(),
            label = tracker.label.orUnknown(),
            imageUrl = tracker.avatarFileName,
        )
    }
}