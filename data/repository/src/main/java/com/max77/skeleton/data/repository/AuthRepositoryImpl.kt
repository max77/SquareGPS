package com.max77.skeleton.data.repository

import com.max77.skeleton.data.remote.base.ApiResponse
import com.max77.skeleton.data.remote.dto.request.AuthRequest
import com.max77.skeleton.data.remote.service.BaseAuthApiService
import com.max77.skeleton.domain.repository.AuthRepository
import com.max77.skeleton.domain.repository.RepositoryException

class AuthRepositoryImpl(private val baseAuthApiService: BaseAuthApiService) : AuthRepository {
    override suspend fun authenticate(username: String, password: String): Result<Unit> =
        when (val response = baseAuthApiService.authenticate(AuthRequest(username, password))) {
            is ApiResponse.Success ->
                Result.success(Unit)

            is ApiResponse.Failure ->
                Result.failure(RepositoryException("Authentication failed: ${response.status}"))
        }
}

