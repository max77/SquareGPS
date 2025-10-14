package com.max77.skeleton.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trackers")
data class Tracker(
    @PrimaryKey
    val sourceId: Int,
    val label: String
)