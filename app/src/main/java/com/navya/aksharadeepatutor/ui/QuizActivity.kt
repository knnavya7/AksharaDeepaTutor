package com.navya.aksharadeepaturor.ui

import android.graphics.Color
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.navya.aksharadeepaturor.R
import com.navya.aksharadeepaturor.model.Question
import com.navya.aksharadeepaturor.model.QuizResult
import com.navya.aksharadeepaturor.viewmodel.MainViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class QuizActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel
    private lateinit var questions: List<Question>
    private var currentIndex = 0
    private var score = 0
    private var timer: CountDownTimer? = null
    private var subjectId = 0
    private val userAnswers = mutableListOf<String>()

    private lateinit var tvTimer: TextView
    private lateinit var tvQuestion: TextView
    private lateinit var tvQuestionNumber: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var rbA: RadioButton
    private lateinit var rbB: RadioButton
    private lateinit var rbC: RadioButton
    private lateinit var rbD: RadioButton
    private lateinit var btnNext: Button
    private lateinit var tvReview: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        subjectId = intent.getIntExtra("SUBJECT_ID", 1)
        val subjectName = intent.getStringExtra("SUBJECT_NAME") ?: "Quiz"
        title = subjectName

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        tvTimer = findViewById(R.id.tvTimer)
        tvQuestion = findViewById(R.id.tvQuestion)
        tvQuestionNumber = findViewById(R.id.tvQuestionNumber)
        radioGroup = findViewById(R.id.radioGroup)
        rbA = findViewById(R.id.rbA)
        rbB = findViewById(R.id.rbB)
        rbC = findViewById(R.id.rbC)
        rbD = findViewById(R.id.rbD)
        btnNext = findViewById(R.id.btnNext)
        tvReview = findViewById(R.id.tvReviewAnswer)

        loadQuestions()

        btnNext.setOnClickListener {
            checkAnswer()
        }
    }

    private fun loadQuestions() {
        CoroutineScope(Dispatchers.Main).launch {
            val chapterId = when (subjectId) {
                1 -> 1   // Science - Chapter 1
                2 -> 6   // Math - Chapter 6
                3 -> 11  // Social - Chapter 11
                4 -> 16  // English - Chapter 16
                else -> 1
            }
            questions = viewModel.getQuestionsByChapter(chapterId)
            if (questions.isNotEmpty()) {
                showQuestion()
            } else {
                tvQuestion.text = "No questions available yet!"
                btnNext.isEnabled = false
            }
        }
    }

    private fun showQuestion() {
        timer?.cancel()
        radioGroup.clearCheck()
        tvReview.visibility = View.GONE
        btnNext.text = "Submit Answer"

        val q = questions[currentIndex]
        tvQuestionNumber.text = "Question ${currentIndex + 1}/${questions.size}"
        tvQuestion.text = q.questionText
        rbA.text = "A. ${q.optionA}"
        rbB.text = "B. ${q.optionB}"
        rbC.text = "C. ${q.optionC}"
        rbD.text = "D. ${q.optionD}"

        timer = object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                tvTimer.text = "⏱ ${millisUntilFinished / 1000}s"
            }
            override fun onFinish() {
                tvTimer.text = "⏱ 0s"
                // Auto move to next if time runs out
                userAnswers.add("")
                moveToNext()
            }
        }.start()
    }

    private fun checkAnswer() {
        timer?.cancel()
        val q = questions[currentIndex]
        val selected = when (radioGroup.checkedRadioButtonId) {
            R.id.rbA -> "A"
            R.id.rbB -> "B"
            R.id.rbC -> "C"
            R.id.rbD -> "D"
            else -> ""
        }

        userAnswers.add(selected)

        if (selected == q.correctAnswer) {
            score++
        }

        // Move to next immediately
        moveToNext()
    }

    private fun moveToNext() {
        currentIndex++
        if (currentIndex < questions.size) {
            showQuestion()
        } else {
            showFinalResults()
        }
    }

    private fun showFinalResults() {
        timer?.cancel()

        // Save result
        val result = QuizResult(
            chapterId = 1,
            subjectId = subjectId,
            score = score,
            totalQuestions = questions.size
        )
        viewModel.insertQuizResult(result)

// Update subject score
        val scorePercent = (score.toFloat() / questions.size.toFloat()) * 100f
        viewModel.updateSubjectScore(subjectId, scorePercent)



        // Hide quiz UI
        radioGroup.visibility = View.GONE
        btnNext.visibility = View.GONE
        tvTimer.visibility = View.GONE
        tvReview.visibility = View.GONE

        // Show score
        tvQuestionNumber.text = "Quiz Complete! 🎉"
        tvQuestion.text = "Your Score: $score / ${questions.size}"
        tvQuestion.textSize = 24f

        // Build review of all answers
        val reviewText = StringBuilder()
        reviewText.append("\n📋 Answer Review:\n\n")

        questions.forEachIndexed { index, q ->
            val userAns = if (index < userAnswers.size) userAnswers[index] else ""
            val isCorrect = userAns == q.correctAnswer
            val emoji = if (isCorrect) "✅" else "❌"

            reviewText.append("$emoji Q${index + 1}: ${q.questionText}\n")
            if (!isCorrect) {
                reviewText.append("   Your answer: ${userAns.ifEmpty { "Not answered" }}\n")
                reviewText.append("   Correct answer: ${q.correctAnswer}\n")
            }
            reviewText.append("\n")
        }

        // Show review in a scrollable text
        tvReview.visibility = View.VISIBLE
        tvReview.text = reviewText.toString()
        tvReview.setTextColor(Color.BLACK)
        tvReview.setBackgroundColor(Color.WHITE)

        // Add a finish button
        btnNext.visibility = View.VISIBLE
        btnNext.text = "Back to Home 🏠"
        btnNext.setOnClickListener { finish() }
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}