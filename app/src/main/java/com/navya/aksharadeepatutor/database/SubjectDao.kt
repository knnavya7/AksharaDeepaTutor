package com.navya.aksharadeepaturor.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.navya.aksharadeepaturor.model.*

@Dao
interface SubjectDao {

    // Subject queries
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSubject(subject: Subject)

    @Query("SELECT * FROM subjects")
    fun getAllSubjects(): LiveData<List<Subject>>

    @Update
    suspend fun updateSubject(subject: Subject)

    // Chapter queries
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertChapter(chapter: Chapter)

    @Query("SELECT * FROM chapters WHERE subjectId = :subjectId")
    fun getChaptersBySubject(subjectId: Int): LiveData<List<Chapter>>

    @Update
    suspend fun updateChapter(chapter: Chapter)

    // Question queries
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertQuestion(question: Question)

    @Query("SELECT * FROM questions WHERE chapterId = :chapterId")
    suspend fun getQuestionsByChapter(chapterId: Int): List<Question>

    // Quiz Result queries
    @Insert
    suspend fun insertQuizResult(result: QuizResult)

    @Query("SELECT * FROM quiz_results WHERE subjectId = :subjectId")
    fun getResultsBySubject(subjectId: Int): LiveData<List<QuizResult>>

    @Query("UPDATE subjects SET completedChapters = (SELECT COUNT(*) FROM chapters WHERE subjectId = :subjectId AND isCompleted = 1) WHERE id = :subjectId")
    suspend fun updateCompletedChapters(subjectId: Int)

    @Query("UPDATE subjects SET score = :score WHERE id = :subjectId")
    suspend fun updateSubjectScore(subjectId: Int, score: Float)
}