package com.navya.aksharadeepaturor.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "subjects")
data class Subject(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val totalChapters: Int,
    val completedChapters: Int = 0,
    val score: Float = 0f
)