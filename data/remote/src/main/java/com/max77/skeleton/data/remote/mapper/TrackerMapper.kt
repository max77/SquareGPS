package com.max77.skeleton.data.remote.mapper

import com.max77.skeleton.domain.model.TagBinding
import com.max77.skeleton.domain.model.Tracker
import com.max77.skeleton.domain.model.TrackerSource
import com.max77.skeleton.data.remote.dto.response.TagBinding as TagBindingDto
import com.max77.skeleton.data.remote.dto.response.Tracker as TrackerDto
import com.max77.skeleton.data.remote.dto.response.TrackerSource as TrackerSourceDto

fun TrackerDto.toDomain(): Tracker = Tracker(
    id = id,
    label = label,
    clone = clone,
    groupId = groupId,
    avatarFileName = avatarFileName,
    source = source?.toDomain(),
    tagBindings = tagBindings?.map { it.toDomain() }
)

fun TrackerSourceDto.toDomain(): TrackerSource = TrackerSource(
    id = id,
    deviceId = deviceId,
    model = model,
    blocked = blocked,
    tariffId = tariffId,
    creationDate = creationDate,
    tariffEndDate = tariffEndDate,
    phone = phone
)

fun TagBindingDto.toDomain(): TagBinding = TagBinding(
    tagId = tagId,
    ordinal = ordinal
)
