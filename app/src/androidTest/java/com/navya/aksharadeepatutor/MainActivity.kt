package com.navya.aksharadeepaturor

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import com.navya.aksharadeepaturor.adapter.SubjectAdapter
import com.navya.aksharadeepaturor.model.Chapter
import com.navya.aksharadeepaturor.model.Question
import com.navya.aksharadeepaturor.model.Subject
import com.navya.aksharadeepaturor.ui.QuizActivity
import com.navya.aksharadeepaturor.ui.StrengthMapActivity
import com.navya.aksharadeepaturor.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: SubjectAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val prefs = getSharedPreferences("AksharaPrefs", MODE_PRIVATE)
        val name = prefs.getString("user_name", "Student")
        supportActionBar?.title = "Hello, $name! 👋"

        setupRecyclerView()
        observeSubjects()
        seedDataIfNeeded()

        findViewById<Button>(R.id.btnStrengthMap).setOnClickListener {
            startActivity(Intent(this, StrengthMapActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        adapter = SubjectAdapter(emptyList()) { subject ->
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("SUBJECT_ID", subject.id)
            intent.putExtra("SUBJECT_NAME", subject.name)
            startActivity(intent)
        }
        findViewById<RecyclerView>(R.id.recyclerSubjects).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
    }

    private fun observeSubjects() {
        viewModel.allSubjects.observe(this) { subjects ->
            adapter.updateList(subjects)
        }
    }

    private fun seedDataIfNeeded() {
        viewModel.allSubjects.observe(this) { subjects ->
            if (subjects.isEmpty()) {
                insertSampleData()
            }
        }
    }

    private fun insertSampleData() {
        // Insert Subjects
        val science = Subject(name = "Science", totalChapters = 5)
        val math = Subject(name = "Mathematics", totalChapters = 5)
        val social = Subject(name = "Social Studies", totalChapters = 5)

        viewModel.insertSubject(science)
        viewModel.insertSubject(math)
        viewModel.insertSubject(social)

        // Insert sample chapters for Science (subjectId=1)
        listOf("Chemical Reactions", "Acids & Bases", "Metals & Non-Metals",
            "Carbon Compounds", "Life Processes").forEachIndexed { i, name ->
            viewModel.insertChapter(Chapter(subjectId = 1, name = name))
        }

        // Insert sample questions for Chapter 1
        val questions = listOf(
            Question(chapterId = 1, questionText = "What is the chemical formula of water?",
                optionA = "H2O", optionB = "CO2", optionC = "O2", optionD = "H2",
                correctAnswer = "A"),
            Question(chapterId = 1, questionText = "Which gas is released during photosynthesis?",
                optionA = "CO2", optionB = "N2", optionC = "O2", optionD = "H2",
                correctAnswer = "C"),
            Question(chapterId = 1, questionText = "What is the atomic number of Carbon?",
                optionA = "6", optionB = "8", optionC = "12", optionD = "14",
                correctAnswer = "A"),
            Question(chapterId = 1, questionText = "Which is the hardest natural substance?",
                optionA = "Gold", optionB = "Iron", optionC = "Diamond", optionD = "Platinum",
                correctAnswer = "C"),
            Question(chapterId = 1, questionText = "What is Newton's first law also called?",
                optionA = "Law of Motion", optionB = "Law of Inertia",
                optionC = "Law of Gravity", optionD = "Law of Energy",
                correctAnswer = "B")
        )
        questions.forEach { viewModel.insertQuestion(it) }
    }
}