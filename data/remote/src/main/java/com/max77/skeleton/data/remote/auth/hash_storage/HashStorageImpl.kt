package com.max77.skeleton.data.remote.auth.hash_storage

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "hash_storage")

class HashStorageImpl(private val context: Context) : HashStorage {

    private val hashKey = stringPreferencesKey("hash")

    override suspend fun getHash(): String? {
        return context.dataStore.data.map { preferences ->
            preferences[hashKey]
        }.first()
    }

    override suspend fun putHash(hash: String?) {
        context.dataStore.edit { preferences ->
            if (hash == null) {
                preferences.remove(hashKey)
            } else {
                preferences[hashKey] = hash
            }
        }
    }
}