package com.max77.skeleton.data.repository

import com.max77.skeleton.data.remote.base.ApiResponse
import com.max77.skeleton.data.remote.dto.request.TrackerStatesRequest
import com.max77.skeleton.data.remote.mapper.toDomain
import com.max77.skeleton.data.remote.service.TrackerApiService
import com.max77.skeleton.domain.model.TrackerStates
import com.max77.skeleton.domain.repository.RepositoryException
import com.max77.skeleton.domain.repository.TrackerStatesRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class TrackerStatesRepositoryImpl(
    private val trackerApiService: TrackerApiService,
    private val pollingIntervalMs: Long         // TODO: should be implemented in a more sophisticated way
) : TrackerStatesRepository {

    private fun pollingTickerFlow() = flow {
        while (true) {
            emit(Unit)
            delay(pollingIntervalMs)
        }
    }

    override fun getTrackerStatesFlow(trackerIds: List<Int>?): Flow<Result<TrackerStates>> =
        pollingTickerFlow().map {
            when (val response =
                trackerApiService.getTrackerStates(
                    TrackerStatesRequest(
                        trackers = trackerIds,
                        allowNotExist = false,
                        listBlocked = false
                    )
                )
            ) {
                is ApiResponse.Success ->
                    Result.success(response.data.toDomain())

                is ApiResponse.Failure ->
                    Result.failure(RepositoryException("Error receiving tracker states: ${response.status}"))
            }
        }
}