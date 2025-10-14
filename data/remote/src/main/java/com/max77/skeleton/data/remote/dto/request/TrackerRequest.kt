package com.max77.skeleton.data.remote.dto.request

import com.max77.skeleton.data.remote.base.ApiRequest
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TrackerRequest(
    @SerialName("hash")
    val hashPlaceholder: String = "",
    @SerialName("tracker_id")
    val trackerId: Int
) : ApiRequest.WithHash {
    override fun withHash(hash: String) = copy(hashPlaceholder = hash)
}