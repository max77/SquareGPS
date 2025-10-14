package com.max77.skeleton.domain.repository

import com.max77.skeleton.domain.model.Tracker

interface TrackerRepository {
    suspend fun getTrackers(filterLabels: List<String>? = null): Result<List<Tracker>>

    suspend fun getTrackerDetails(trackerId: Int): Result<Tracker>
}
