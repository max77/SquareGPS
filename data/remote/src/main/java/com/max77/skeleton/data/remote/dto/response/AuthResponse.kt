package com.max77.skeleton.data.remote.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse(
    @SerialName("type")
    val type: String,

    @SerialName("hash")
    val hash: String,
)