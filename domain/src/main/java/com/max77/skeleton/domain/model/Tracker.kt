package com.max77.skeleton.domain.model

import kotlinx.datetime.LocalDate

data class Tracker(
    val id: Int? = null,
    val label: String? = null,
    val clone: Boolean? = null,
    val groupId: Int? = null,
    val avatarFileName: String? = null,
    val source: TrackerSource? = null,
    val tagBindings: List<TagBinding>? = null
)

data class TrackerSource(
    val id: Int? = null,
    val deviceId: String? = null,
    val model: String? = null,
    val blocked: Boolean? = null,
    val tariffId: Int? = null,
    val creationDate: LocalDate? = null,
    val tariffEndDate: LocalDate? = null,
    val phone: String? = null
) {
    companion object {
        internal val Empty = TrackerSource(
            id = 0,
            deviceId = "",
            model = "",
            blocked = false,
            tariffId = 0,
            creationDate = LocalDate(1970, 1, 1),
            tariffEndDate = null,
            phone = null
        )
    }
}

data class TagBinding(
    val tagId: Int? = null,
    val ordinal: Int? = null
)
