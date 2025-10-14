package com.max77.skeleton.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import java.time.LocalDateTime

@Entity(tableName = "tracker_states")
data class TrackerState(
    @PrimaryKey
    val sourceId: Int,
    val timestamp: LocalDateTime,
    val latitude: Double,
    val longitude: Double,
    val heading: Double
)

class Converters {
    @TypeConverter
    fun fromTimestamp(value: String?): LocalDateTime? {
        return value?.let { LocalDateTime.parse(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: LocalDateTime?): String? {
        return date?.toString()
    }
}