package com.navya.aksharadeepaturor.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_results")
data class QuizResult(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val chapterId: Int,
    val subjectId: Int,
    val score: Int,
    val totalQuestions: Int,
    val dateTaken: Long = System.currentTimeMillis()
)