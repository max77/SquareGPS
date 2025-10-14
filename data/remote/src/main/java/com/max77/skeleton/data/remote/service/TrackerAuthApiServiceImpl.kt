package com.max77.skeleton.data.remote.service

import com.max77.skeleton.data.remote.base.ApiResponse
import com.max77.skeleton.data.remote.dto.request.TrackerListRequest
import com.max77.skeleton.data.remote.dto.request.TrackerRequest
import com.max77.skeleton.data.remote.dto.request.TrackerStatesRequest
import com.max77.skeleton.data.remote.dto.response.TrackerListResponse
import com.max77.skeleton.data.remote.dto.response.TrackerResponse
import com.max77.skeleton.data.remote.dto.response.TrackerStatesResponse

class TrackerAuthApiServiceImpl(private val baseAuthApiService: BaseAuthApiService) :
    TrackerApiService {

    override suspend fun getTracker(request: TrackerRequest): ApiResponse<TrackerResponse> {
        return baseAuthApiService.apiPost("tracker/read", request)
    }

    override suspend fun getTrackerList(request: TrackerListRequest): ApiResponse<TrackerListResponse> {
        return baseAuthApiService.apiPost("tracker/list", request)
    }

    override suspend fun getTrackerStates(request: TrackerStatesRequest): ApiResponse<TrackerStatesResponse> {
        return baseAuthApiService.apiPost("tracker/get_states", request)
    }
}