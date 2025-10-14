package com.max77.skeleton.data.remote.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TrackerListResponse(
    @SerialName("success")
    val success: Boolean,
    @SerialName("list")
    val list: List<Tracker>
)
