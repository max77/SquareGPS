package com.max77.feature.tracker_details.model

import com.max77.skeleton.coreui.utils.orUnknown
import com.max77.skeleton.domain.model.Tracker

data class TrackerDetailsViewData(
    val id: String,
    val label: String,
    val model: String,
    val deviceId: String,
    val phone: String?,
    val blocked: Boolean,
    val imageUrl: String? = null,
) {
    companion object {
        fun from(tracker: Tracker) = TrackerDetailsViewData(
            id = tracker.id.toString(),
            label = tracker.label.orUnknown(),
            model = tracker.source?.model.orUnknown(),
            deviceId = tracker.source?.deviceId.orUnknown(),
            phone = tracker.source?.phone.orUnknown(),
            blocked = tracker.source?.blocked ?: false,
            imageUrl = tracker.avatarFileName,
        )
    }
}