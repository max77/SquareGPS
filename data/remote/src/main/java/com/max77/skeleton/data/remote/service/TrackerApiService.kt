package com.max77.skeleton.data.remote.service

import com.max77.skeleton.data.remote.base.ApiResponse
import com.max77.skeleton.data.remote.dto.request.TrackerRequest
import com.max77.skeleton.data.remote.dto.response.TrackerResponse
import com.max77.skeleton.data.remote.dto.request.TrackerListRequest
import com.max77.skeleton.data.remote.dto.response.TrackerListResponse
import com.max77.skeleton.data.remote.dto.request.TrackerStatesRequest
import com.max77.skeleton.data.remote.dto.response.TrackerStatesResponse

interface TrackerApiService {

    suspend fun getTracker(request: TrackerRequest): ApiResponse<TrackerResponse>

    suspend fun getTrackerList(request: TrackerListRequest): ApiResponse<TrackerListResponse>

    suspend fun getTrackerStates(request: TrackerStatesRequest): ApiResponse<TrackerStatesResponse>
}