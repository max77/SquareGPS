package com.max77.skeleton.data.repository

import com.max77.skeleton.data.remote.base.ApiResponse
import com.max77.skeleton.data.remote.dto.request.TrackerListRequest
import com.max77.skeleton.data.remote.dto.request.TrackerRequest
import com.max77.skeleton.data.remote.mapper.toDomain
import com.max77.skeleton.data.remote.service.TrackerApiService
import com.max77.skeleton.domain.model.Tracker
import com.max77.skeleton.domain.repository.RepositoryException
import com.max77.skeleton.domain.repository.TrackerRepository

class TrackerRepositoryImpl(private val trackerApiService: TrackerApiService) :
    TrackerRepository {

    override suspend fun getTrackerDetails(trackerId: Int): Result<Tracker> =
        when (val response =
            trackerApiService.getTracker(TrackerRequest(trackerId = trackerId))) {
            is ApiResponse.Success ->
                Result.success(response.data.value.toDomain())

            is ApiResponse.Failure ->
                Result.failure(RepositoryException("Tracker not found: ${response.status}"))
        }

    override suspend fun getTrackers(filterLabels: List<String>?): Result<List<Tracker>> =
        when (val response = trackerApiService.getTrackerList(TrackerListRequest())) {
            is ApiResponse.Success ->
                Result.success(response.data.list.map { it.toDomain() })

            is ApiResponse.Failure ->
                Result.failure(RepositoryException("Error reading tracker list: ${response.status}"))
        }
}