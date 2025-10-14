package com.max77.skeleton.data.remote.dto.request

import com.max77.skeleton.data.remote.base.ApiRequest
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TrackerStatesRequest(
    @SerialName("hash")
    val hashPlaceholder: String = "",
    @SerialName("trackers")
    val trackers: List<Int>?,
    @SerialName("allow_not_exist")
    val allowNotExist: Boolean,
    @SerialName("list_blocked")
    val listBlocked: Boolean
) : ApiRequest.WithHash {
    override fun withHash(hash: String) = copy(hashPlaceholder = hash)
}