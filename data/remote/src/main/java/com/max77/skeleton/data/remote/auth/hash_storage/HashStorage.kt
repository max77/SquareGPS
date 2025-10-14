package com.max77.skeleton.data.remote.auth.hash_storage

interface HashStorage {
    suspend fun getHash(): String?
    suspend fun putHash(hash: String?)
}