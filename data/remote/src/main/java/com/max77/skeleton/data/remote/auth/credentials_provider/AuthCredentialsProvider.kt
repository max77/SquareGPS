package com.max77.skeleton.data.remote.auth.credentials_provider

interface AuthCredentialsProvider {
    suspend fun getAuthCredentials(): AuthCredentials
}

data class AuthCredentials(
    val login: String,
    val password: String,
)