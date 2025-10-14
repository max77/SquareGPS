package com.max77.skeleton.data.remote.dto.response

import kotlinx.datetime.LocalDate
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Tracker(
    @SerialName("id")
    val id: Int? = null,
    @SerialName("label")
    val label: String? = null,
    @SerialName("clone")
    val clone: Boolean? = null,
    @SerialName("group_id")
    val groupId: Int? = null,
    @SerialName("avatar_file_name")
    val avatarFileName: String? = null,
    @SerialName("source")
    val source: TrackerSource? = null,
    @SerialName("tag_bindings")
    val tagBindings: List<TagBinding>? = null
)

@Serializable
data class TrackerSource(
    @SerialName("id")
    val id: Int? = null,
    @SerialName("device_id")
    val deviceId: String? = null,
    @SerialName("model")
    val model: String? = null,
    @SerialName("blocked")
    val blocked: Boolean? = null,
    @SerialName("tariff_id")
    val tariffId: Int? = null,
    @SerialName("status_listing_id")
    val statusListingId: Int? = null,
    @SerialName("creation_date")
    val creationDate: LocalDate? = null,
    @SerialName("tariff_end_date")
    val tariffEndDate: LocalDate? = null,
    @SerialName("phone")
    val phone: String? = null
)

@Serializable
data class TagBinding(
    @SerialName("tag_id")
    val tagId: Int? = null,
    @SerialName("ordinal")
    val ordinal: Int? = null
)
