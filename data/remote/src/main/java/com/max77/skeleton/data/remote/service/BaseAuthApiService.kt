package com.max77.skeleton.data.remote.service

import android.util.Log
import com.max77.skeleton.data.remote.auth.credentials_provider.AuthCredentialsProvider
import com.max77.skeleton.data.remote.auth.hash_storage.HashStorage
import com.max77.skeleton.data.remote.base.ApiRequest
import com.max77.skeleton.data.remote.base.ApiResponse
import com.max77.skeleton.data.remote.base.Status
import com.max77.skeleton.data.remote.dto.request.AuthRequest
import com.max77.skeleton.data.remote.dto.response.AuthResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class BaseAuthApiService(
    val httpClient: HttpClient,
    val hashStorage: HashStorage,
    val credentialsProvider: AuthCredentialsProvider
) {
    suspend fun getHashFromAuth(): String {
        Log.d(TAG, "Hash expired or not found in storage, trying to authenticate...")
        val credentials = credentialsProvider.getAuthCredentials()
        val authInfo = authenticate(AuthRequest(credentials.login, credentials.password))
        if (authInfo is ApiResponse.Success) {
            return authInfo.data.hash.apply { hashStorage.putHash(this) }
        } else {
            throw Exception("Authentication failed")
        }
    }

    suspend inline fun <reified T : ApiRequest, reified R> apiPost(
        url: String,
        request: T,
    ): ApiResponse<R> {
        return try {
            val newRequest = when (request) {
                is ApiRequest.Simple -> request
                is ApiRequest.WithHash -> request.withHash(
                    hashStorage.getHash() ?: getHashFromAuth()
                )
            }

            ApiResponse.Success(
                httpClient
                    .post(url) { setBody(newRequest) }
                    .body<R>()
            )
        } catch (e: ClientRequestException) {
            val failure = e.response.body<ApiResponse.Failure>()

            if (request is ApiRequest.WithHash && failure.status.code == CODE_HASH_EXPIRED) {
                Log.d(TAG, "Hash expired")

                getHashFromAuth()

                return ApiResponse.Success(
                    httpClient
                        .post(url) { setBody(request.withHash(hashStorage.getHash()!!)) }
                        .body<R>()
                )
            }

            return failure
        } catch (e: Exception) {
            ApiResponse.Failure(Status(-1, e.message ?: "Unknown error"))
        }
    }

    suspend fun authenticate(request: AuthRequest): ApiResponse<AuthResponse> {
        return apiPost("user/auth", request)
    }

    companion object {
        const val TAG = "BaseAuthApiService"
        const val CODE_HASH_EXPIRED = 3
    }
}