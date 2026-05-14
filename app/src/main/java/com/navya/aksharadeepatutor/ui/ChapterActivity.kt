package com.navya.aksharadeepaturor.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.navya.aksharadeepaturor.R
import com.navya.aksharadeepaturor.adapter.ChapterAdapter
import com.navya.aksharadeepaturor.model.Chapter
import com.navya.aksharadeepaturor.viewmodel.MainViewModel

class ChapterActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel
    private lateinit var adapter: ChapterAdapter
    private var subjectId = 0
    private var subjectName = ""
    private var totalChapters = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chapters)

        subjectId = intent.getIntExtra("SUBJECT_ID", 1)
        subjectName = intent.getStringExtra("SUBJECT_NAME") ?: "Chapters"
        totalChapters = intent.getIntExtra("TOTAL_CHAPTERS", 5)

        findViewById<TextView>(R.id.tvSubjectTitle).text = "$subjectName Chapters"
        title = subjectName

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        adapter = ChapterAdapter(emptyList()) { chapter, isChecked ->
            val updated = chapter.copy(isCompleted = isChecked)
            viewModel.updateChapter(updated)
            // Add this line 👇
            viewModel.updateCompletedChapters(subjectId)
        }

        findViewById<RecyclerView>(R.id.recyclerChapters).apply {
            layoutManager = LinearLayoutManager(this@ChapterActivity)
            adapter = this@ChapterActivity.adapter
        }

        viewModel.getChaptersBySubject(subjectId).observe(this) { chapters ->
            adapter.updateList(chapters)
            updateProgress(chapters)
        }

        findViewById<Button>(R.id.btnTakeQuiz).setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("SUBJECT_ID", subjectId)
            intent.putExtra("SUBJECT_NAME", subjectName)
            startActivity(intent)
        }
    }

    private fun updateProgress(chapters: List<Chapter>) {
        val completed = chapters.count { it.isCompleted }
        val total = chapters.size
        val percent = if (total > 0) (completed * 100) / total else 0

        findViewById<TextView>(R.id.tvChapterProgress).text = "$completed/$total chapters completed"
        findViewById<ProgressBar>(R.id.progressBarChapters).progress = percent
    }
}