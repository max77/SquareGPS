package com.max77.skeleton.data.remote.base

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

sealed class ApiResponse<out T> {
    @Serializable
    data class Success<T>(val data: T) : ApiResponse<T>()

    @Serializable
    data class Failure(
        @SerialName("status")
        val status: Status
    ) : ApiResponse<Nothing>()
}

@Serializable
data class Status(
    @SerialName("code")
    val code: Int,

    @SerialName("description")
    val description: String
)