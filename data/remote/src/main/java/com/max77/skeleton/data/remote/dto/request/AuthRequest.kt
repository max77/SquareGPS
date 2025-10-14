package com.max77.skeleton.data.remote.dto.request

import com.max77.skeleton.data.remote.base.ApiRequest
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AuthRequest(
    @SerialName("login")
    val login: String,

    @SerialName("password")
    val password: String
) : ApiRequest.Simple