package com.max77.skeleton.data.remote.mapper

import com.max77.skeleton.domain.model.AdditionalData
import com.max77.skeleton.domain.model.GpsState
import com.max77.skeleton.domain.model.GsmState
import com.max77.skeleton.domain.model.Location
import com.max77.skeleton.domain.model.TrackerState
import com.max77.skeleton.domain.model.TrackerStates
import com.max77.skeleton.data.remote.dto.response.AdditionalData as AdditionalDataDto
import com.max77.skeleton.data.remote.dto.response.GpsState as GpsStateDto
import com.max77.skeleton.data.remote.dto.response.GsmState as GsmStateDto
import com.max77.skeleton.data.remote.dto.response.Location as LocationDto
import com.max77.skeleton.data.remote.dto.response.TrackerState as TrackerStateDto
import com.max77.skeleton.data.remote.dto.response.TrackerStatesResponse as TrackerStatesDto

fun TrackerStatesDto.toDomain(): TrackerStates = TrackerStates(
    userTime = userTime,
    states = states.mapValues { it.value.toDomain() },
    blocked = blocked,
    notExist = notExist,
)

fun TrackerStateDto.toDomain(): TrackerState = TrackerState(
    sourceId = sourceId,
    gps = gps?.toDomain(),
    connectionStatus = connectionStatus,
    movementStatus = movementStatus,
    movementStatusUpdate = movementStatusUpdate,
    ignition = ignition,
    ignitionUpdate = ignitionUpdate,
    lastUpdate = lastUpdate,
    gsm = gsm?.toDomain(),
    batteryLevel = batteryLevel,
    batteryUpdate = batteryUpdate,
    inputs = inputs,
    inputsUpdate = inputsUpdate,
    outputs = outputs,
    outputsUpdate = outputsUpdate,
    additional = additional?.mapValues { it.value.toDomain() },
    actualTrackUpdate = actualTrackUpdate
)

fun GpsStateDto.toDomain(): GpsState = GpsState(
    updated = updated,
    signalLevel = signalLevel,
    location = location?.toDomain(),
    heading = heading,
    speed = speed,
    alt = alt
)

fun LocationDto.toDomain(): Location = Location(
    lat = lat,
    lng = lng
)

fun GsmStateDto.toDomain(): GsmState = GsmState(
    updated = updated,
    signalLevel = signalLevel,
    networkName = networkName,
    roaming = roaming
)

fun AdditionalDataDto.toDomain(): AdditionalData = AdditionalData(
    value = value,
    updated = updated
)
