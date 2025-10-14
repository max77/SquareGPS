package com.max77.skeleton.data.remote.base

sealed interface ApiRequest {
    interface WithHash : ApiRequest {
        fun withHash(hash: String): WithHash
    }

    interface Simple : ApiRequest
}