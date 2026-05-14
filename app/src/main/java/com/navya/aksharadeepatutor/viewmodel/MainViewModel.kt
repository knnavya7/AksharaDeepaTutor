package com.navya.aksharadeepaturor.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.navya.aksharadeepaturor.database.AppDatabase
import com.navya.aksharadeepaturor.model.*
import com.navya.aksharadeepaturor.repository.AppRepository
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AppRepository
    val allSubjects: LiveData<List<Subject>>

    init {
        val dao = AppDatabase.getDatabase(application).subjectDao()
        repository = AppRepository(dao)
        allSubjects = repository.allSubjects
    }

    fun insertSubject(subject: Subject) = viewModelScope.launch {
        repository.insertSubject(subject)
    }

    fun updateSubject(subject: Subject) = viewModelScope.launch {
        repository.updateSubject(subject)
    }

    fun insertChapter(chapter: Chapter) = viewModelScope.launch {
        repository.insertChapter(chapter)
    }

    fun updateChapter(chapter: Chapter) = viewModelScope.launch {
        repository.updateChapter(chapter)
    }

    fun getChaptersBySubject(subjectId: Int) = repository.getChaptersBySubject(subjectId)

    fun insertQuestion(question: Question) = viewModelScope.launch {
        repository.insertQuestion(question)
    }

    suspend fun getQuestionsByChapter(chapterId: Int) =
        repository.getQuestionsByChapter(chapterId)

    fun insertQuizResult(result: QuizResult) = viewModelScope.launch {
        repository.insertQuizResult(result)
    }

    fun updateCompletedChapters(subjectId: Int) = viewModelScope.launch {
        repository.updateCompletedChapters(subjectId)
    }

    fun updateSubjectScore(subjectId: Int, score: Float) = viewModelScope.launch {
        repository.updateSubjectScore(subjectId, score)
    }
}