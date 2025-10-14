package com.max77.skeleton.data.remote.dto.response

import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TrackerStatesResponse(
    @SerialName("user_time")
    @Contextual
    val userTime: LocalDateTime? = null,
    @SerialName("states")
    val states: Map<String, TrackerState> = emptyMap(),
    @SerialName("blocked")
    val blocked: List<Int>? = null,
    @SerialName("not_exist")
    val notExist: List<Int>? = null,
    @SerialName("success")
    val success: Boolean? = null
)

@Serializable
data class TrackerState(
    @SerialName("source_id")
    val sourceId: Int? = null,
    @SerialName("gps")
    val gps: GpsState? = null,
    @SerialName("connection_status")
    val connectionStatus: String? = null,
    @SerialName("movement_status")
    val movementStatus: String? = null,
    @SerialName("movement_status_update")
    @Contextual
    val movementStatusUpdate: LocalDateTime? = null,
    @SerialName("ignition")
    val ignition: Boolean? = null,
    @SerialName("ignition_update")
    @Contextual
    val ignitionUpdate: LocalDateTime? = null,
    @SerialName("last_update")
    @Contextual
    val lastUpdate: LocalDateTime? = null,
    @SerialName("gsm")
    val gsm: GsmState? = null,
    @SerialName("battery_level")
    val batteryLevel: Int? = null,
    @SerialName("battery_update")
    @Contextual
    val batteryUpdate: LocalDateTime? = null,
    @SerialName("inputs")
    val inputs: List<Boolean>? = null,
    @SerialName("inputs_update")
    @Contextual
    val inputsUpdate: LocalDateTime? = null,
    @SerialName("outputs")
    val outputs: List<Boolean>? = null,
    @SerialName("outputs_update")
    @Contextual
    val outputsUpdate: LocalDateTime? = null,
    @SerialName("additional")
    val additional: Map<String, AdditionalData>? = null,
    @SerialName("actual_track_update")
    @Contextual
    val actualTrackUpdate: LocalDateTime? = null,
)

@Serializable
data class GpsState(
    @SerialName("updated")
    @Contextual
    val updated: LocalDateTime? = null,
    @SerialName("signal_level")
    val signalLevel: Int? = null,
    @SerialName("location")
    val location: Location? = null,
    @SerialName("heading")
    val heading: Int? = null,
    @SerialName("speed")
    val speed: Int? = null,
    @SerialName("alt")
    val alt: Int? = null
)

@Serializable
data class Location(
    @SerialName("lat")
    val lat: Double? = null,
    @SerialName("lng")
    val lng: Double? = null
)

@Serializable
data class GsmState(
    @SerialName("updated")
    @Contextual
    val updated: LocalDateTime? = null,
    @SerialName("signal_level")
    val signalLevel: Int? = null,
    @SerialName("network_name")
    val networkName: String? = null,
    @SerialName("roaming")
    val roaming: String? = null
)

@Serializable
data class AdditionalData(
    @SerialName("value")
    val value: String? = null,
    @SerialName("updated")
    @Contextual
    val updated: LocalDateTime? = null
)
