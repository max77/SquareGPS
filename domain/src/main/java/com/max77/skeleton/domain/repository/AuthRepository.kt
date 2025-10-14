package com.max77.skeleton.domain.repository

interface AuthRepository {
    suspend fun authenticate(username: String, password: String): Result<Unit>
}