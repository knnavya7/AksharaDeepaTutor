package com.navya.aksharadeepaturor.repository

import androidx.lifecycle.LiveData
import com.navya.aksharadeepaturor.database.SubjectDao
import com.navya.aksharadeepaturor.model.*

class AppRepository(private val dao: SubjectDao) {

    val allSubjects: LiveData<List<Subject>> = dao.getAllSubjects()

    suspend fun insertSubject(subject: Subject) = dao.insertSubject(subject)
    suspend fun updateSubject(subject: Subject) = dao.updateSubject(subject)

    suspend fun insertChapter(chapter: Chapter) = dao.insertChapter(chapter)
    suspend fun updateChapter(chapter: Chapter) = dao.updateChapter(chapter)
    fun getChaptersBySubject(subjectId: Int) = dao.getChaptersBySubject(subjectId)

    suspend fun insertQuestion(question: Question) = dao.insertQuestion(question)
    suspend fun getQuestionsByChapter(chapterId: Int) = dao.getQuestionsByChapter(chapterId)

    suspend fun insertQuizResult(result: QuizResult) = dao.insertQuizResult(result)
    fun getResultsBySubject(subjectId: Int) = dao.getResultsBySubject(subjectId)

    suspend fun updateCompletedChapters(subjectId: Int) = dao.updateCompletedChapters(subjectId)
    suspend fun updateSubjectScore(subjectId: Int, score: Float) = dao.updateSubjectScore(subjectId, score)
}