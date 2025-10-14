package com.max77.skeleton.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.max77.skeleton.data.local.entities.Tracker

@Dao
interface TrackerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(tracker: Tracker)

    @Query("SELECT * FROM trackers")
    suspend fun getAll(): List<Tracker>
}