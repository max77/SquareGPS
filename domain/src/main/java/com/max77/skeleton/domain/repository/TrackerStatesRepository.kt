package com.max77.skeleton.domain.repository

import com.max77.skeleton.domain.model.TrackerStates
import kotlinx.coroutines.flow.Flow

interface TrackerStatesRepository {
    fun getTrackerStatesFlow(trackerIds: List<Int>? = null): Flow<Result<TrackerStates>>
}