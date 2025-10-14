package com.max77.skeleton.domain.model

import kotlinx.datetime.LocalDateTime

data class TrackerStates(
    val userTime: LocalDateTime? = null,
    val states: Map<String, TrackerState> = emptyMap(),
    val blocked: List<Int>? = null,
    val notExist: List<Int>? = null,
    val success: Boolean? = null
)

data class TrackerState(
    val sourceId: Int? = null,
    val gps: GpsState? = null,
    val connectionStatus: String? = null,
    val movementStatus: String? = null,
    val movementStatusUpdate: LocalDateTime? = null,
    val ignition: Boolean? = null,
    val ignitionUpdate: LocalDateTime? = null,
    val lastUpdate: LocalDateTime? = null,
    val gsm: GsmState? = null,
    val batteryLevel: Int? = null,
    val batteryUpdate: LocalDateTime? = null,
    val inputs: List<Boolean>? = null,
    val inputsUpdate: LocalDateTime? = null,
    val outputs: List<Boolean>? = null,
    val outputsUpdate: LocalDateTime? = null,
    val additional: Map<String, AdditionalData>? = null,
    val actualTrackUpdate: LocalDateTime? = null
)

data class GpsState(
    val updated: LocalDateTime? = null,
    val signalLevel: Int? = null,
    val location: Location? = null,
    val heading: Int? = null,
    val speed: Int? = null,
    val alt: Int? = null
)

data class Location(
    val lat: Double? = null,
    val lng: Double? = null
)

data class GsmState(
    val updated: LocalDateTime? = null,
    val signalLevel: Int? = null,
    val networkName: String? = null,
    val roaming: String? = null
)

data class AdditionalData(
    val value: String? = null,
    val updated: LocalDateTime? = null
)
