package com.max77.skeleton.data.remote.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TrackerResponse(
    @SerialName("success")
    val success: Boolean,
    @SerialName("value")
    val value: Tracker
)