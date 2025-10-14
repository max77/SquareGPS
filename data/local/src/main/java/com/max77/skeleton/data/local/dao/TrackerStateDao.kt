package com.max77.skeleton.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.max77.skeleton.data.local.entities.TrackerState

@Dao
interface TrackerStateDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(trackerState: TrackerState)

    @Query("SELECT * FROM tracker_states WHERE sourceId = :sourceId ORDER BY timestamp DESC")
    suspend fun getBySourceId(sourceId: Int): List<TrackerState>
}