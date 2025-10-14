package com.max77.skeleton.data.remote.dto.request

import com.max77.skeleton.data.remote.base.ApiRequest
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TrackerListRequest(
    @SerialName("hash")
    val hashPlaceholder: String = "",
    @SerialName("labels")
    val filterLabels: List<String>? = null
) : ApiRequest.WithHash {
    override fun withHash(hash: String) = copy(hashPlaceholder = hash)
}