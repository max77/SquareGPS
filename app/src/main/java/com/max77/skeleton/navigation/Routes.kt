package com.max77.skeleton.navigation

import kotlinx.serialization.Serializable

sealed interface Routes {
    @Serializable
    object TrackerList : Routes

    @Serializable
    data class TrackerDetails(val trackerId: String) : Routes
}