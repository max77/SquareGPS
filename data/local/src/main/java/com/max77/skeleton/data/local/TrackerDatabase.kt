package com.max77.skeleton.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.max77.skeleton.data.local.dao.TrackerDao
import com.max77.skeleton.data.local.dao.TrackerStateDao
import com.max77.skeleton.data.local.entities.Converters
import com.max77.skeleton.data.local.entities.Tracker
import com.max77.skeleton.data.local.entities.TrackerState

@Database(entities = [Tracker::class, TrackerState::class], version = 1)
@TypeConverters(Converters::class)
abstract class TrackerDatabase : RoomDatabase() {
    abstract fun trackerDao(): TrackerDao
    abstract fun trackerStateDao(): TrackerStateDao
}