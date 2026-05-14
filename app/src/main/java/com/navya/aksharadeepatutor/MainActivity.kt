package com.navya.aksharadeepaturor

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.navya.aksharadeepaturor.adapter.SubjectAdapter
import com.navya.aksharadeepaturor.model.Chapter
import com.navya.aksharadeepaturor.model.Question
import com.navya.aksharadeepaturor.model.Subject
import com.navya.aksharadeepaturor.ui.ChapterActivity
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
        findViewById<TextView>(R.id.tvWelcome).text = "Hello, $name! 👋"

        setupRecyclerView()
        observeSubjects()
        seedDataIfNeeded()
        setupDoubtAssistant()

        findViewById<Button>(R.id.btnStrengthMap).setOnClickListener {
            startActivity(Intent(this, StrengthMapActivity::class.java))
        }
    }

    private fun setupDoubtAssistant() {
        val etDoubt = findViewById<EditText>(R.id.etDoubt)
        val tvAnswer = findViewById<TextView>(R.id.tvDoubtAnswer)

        findViewById<Button>(R.id.btnAskDoubt).setOnClickListener {
            val question = etDoubt.text.toString().trim().lowercase()
            val answer = getDoubtAnswer(question)
            tvAnswer.text = "🤖 $answer"
            tvAnswer.visibility = View.VISIBLE
        }
    }

    private fun getDoubtAnswer(question: String): String {
        return when {
            question.contains("photosynthesis") ->
                "Photosynthesis is the process by which green plants make food using sunlight, water, and CO2. Formula: 6CO2 + 6H2O → C6H12O6 + 6O2"
            question.contains("newton") ->
                "Newton's Laws: 1st - Law of Inertia. 2nd - F=ma. 3rd - Every action has equal and opposite reaction."
            question.contains("hcf") || question.contains("highest common factor") ->
                "HCF is the largest number that divides two or more numbers exactly. E.g. HCF of 12 and 18 = 6"
            question.contains("lcm") || question.contains("lowest common multiple") ->
                "LCM is the smallest number divisible by two or more numbers. E.g. LCM of 4 and 6 = 12"
            question.contains("acid") ->
                "Acids are substances that release H+ ions in water. They turn blue litmus red. Examples: HCl, H2SO4, vinegar."
            question.contains("base") || question.contains("alkali") ->
                "Bases are substances that release OH- ions in water. They turn red litmus blue. Examples: NaOH, Ca(OH)2."
            question.contains("osmosis") ->
                "Osmosis is the movement of water molecules through a semi-permeable membrane from a region of low solute concentration to high solute concentration."
            question.contains("mitosis") ->
                "Mitosis is a type of cell division that results in two daughter cells with the same number of chromosomes as the parent cell."
            question.contains("democracy") ->
                "Democracy is a system of government where citizens elect their representatives. India is the world's largest democracy."
            question.contains("federalism") ->
                "Federalism is a system where power is divided between a central government and state governments."
            question.contains("gdp") ->
                "GDP (Gross Domestic Product) is the total value of goods and services produced in a country in one year."
            question.contains("inflation") ->
                "Inflation is the rate at which the general level of prices for goods and services rises over time."
            question.contains("carbon") ->
                "Carbon is a non-metal element with atomic number 6. It forms the basis of all organic compounds."
            question.contains("ohm") ->
                "Ohm's Law: V = IR, where V is voltage, I is current, and R is resistance."
            question.contains("pythagoras") ->
                "Pythagoras theorem: In a right triangle, the square of the hypotenuse equals the sum of squares of the other two sides. a² + b² = c²"
            question.contains("quadratic") ->
                "A quadratic equation is of the form ax² + bx + c = 0. Solutions: x = (-b ± √(b²-4ac)) / 2a"
            question.contains("nationalism") ->
                "Nationalism is a sense of pride and loyalty towards one's nation. In India, it grew during the freedom struggle against British rule."
            question.contains("water") ->
                "Water (H2O) is a compound of hydrogen and oxygen. It is essential for all life processes. It boils at 100°C and freezes at 0°C."
            else ->
                "I don't have a predefined answer for that yet! Try asking about: photosynthesis, Newton's laws, acids & bases, HCF, LCM, democracy, carbon, Ohm's law, or Pythagoras theorem."
        }
    }

    private fun setupRecyclerView() {
        adapter = SubjectAdapter(
            emptyList(),
            onQuizClick = { subject ->
                val intent = Intent(this, QuizActivity::class.java)
                intent.putExtra("SUBJECT_ID", subject.id)
                intent.putExtra("SUBJECT_NAME", subject.name)
                startActivity(intent)
            },
            onChaptersClick = { subject ->
                val intent = Intent(this, ChapterActivity::class.java)
                intent.putExtra("SUBJECT_ID", subject.id)
                intent.putExtra("SUBJECT_NAME", subject.name)
                intent.putExtra("TOTAL_CHAPTERS", subject.totalChapters)
                startActivity(intent)
            }
        )
        findViewById<RecyclerView>(R.id.recyclerSubjects).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
    }

    private fun observeSubjects() {
        viewModel.allSubjects.observe(this) { subjects ->
            adapter.updateList(subjects)
            updateDailyGoal(subjects)
        }
    }

    private fun updateDailyGoal(subjects: List<Subject>) {
        val tvGoalSubject = findViewById<TextView>(R.id.tvGoalSubject)
        // Find first subject with incomplete chapters
        val incomplete = subjects.firstOrNull { it.completedChapters < it.totalChapters }
        if (incomplete != null) {
            tvGoalSubject.text = "Suggested: ${incomplete.name} → Keep going! 📖"
        } else {
            tvGoalSubject.text = "🎉 Amazing! All chapters completed!"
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
        val science = Subject(name = "Science", totalChapters = 5)
        val math = Subject(name = "Mathematics", totalChapters = 5)
        val social = Subject(name = "Social Studies", totalChapters = 5)
        val english = Subject(name = "English", totalChapters = 5)

        viewModel.insertSubject(science)
        viewModel.insertSubject(math)
        viewModel.insertSubject(social)
        viewModel.insertSubject(english)

        listOf("Chemical Reactions", "Acids & Bases", "Metals & Non-Metals",
            "Carbon Compounds", "Life Processes").forEach { name ->
            viewModel.insertChapter(Chapter(subjectId = 1, name = name))
        }
        listOf("Real Numbers", "Polynomials", "Linear Equations",
            "Quadratic Equations", "Arithmetic Progressions").forEach { name ->
            viewModel.insertChapter(Chapter(subjectId = 2, name = name))
        }
        listOf("Nationalism in India", "Power Sharing", "Federalism",
            "Money & Credit", "Globalization").forEach { name ->
            viewModel.insertChapter(Chapter(subjectId = 3, name = name))
        }
        listOf("A Letter to God", "Nelson Mandela", "Two Stories about Flying",
            "From the Diary of Anne Frank", "Glimpses of India").forEach { name ->
            viewModel.insertChapter(Chapter(subjectId = 4, name = name))
        }

        listOf(
            Question(chapterId = 1, questionText = "What is the chemical formula of water?",
                optionA = "H2O", optionB = "CO2", optionC = "O2", optionD = "H2", correctAnswer = "A"),
            Question(chapterId = 1, questionText = "Which gas is released during photosynthesis?",
                optionA = "CO2", optionB = "N2", optionC = "O2", optionD = "H2", correctAnswer = "C"),
            Question(chapterId = 1, questionText = "What is the atomic number of Carbon?",
                optionA = "6", optionB = "8", optionC = "12", optionD = "14", correctAnswer = "A"),
            Question(chapterId = 1, questionText = "Which is the hardest natural substance?",
                optionA = "Gold", optionB = "Iron", optionC = "Diamond", optionD = "Platinum", correctAnswer = "C"),
            Question(chapterId = 1, questionText = "Newton's first law is also called?",
                optionA = "Law of Motion", optionB = "Law of Inertia", optionC = "Law of Gravity", optionD = "Law of Energy", correctAnswer = "B")
        ).forEach { viewModel.insertQuestion(it) }

        listOf(
            Question(chapterId = 6, questionText = "What is the HCF of 12 and 18?",
                optionA = "2", optionB = "4", optionC = "6", optionD = "9", correctAnswer = "C"),
            Question(chapterId = 6, questionText = "Is 2 a rational number?",
                optionA = "Yes", optionB = "No", optionC = "Sometimes", optionD = "Cannot say", correctAnswer = "A"),
            Question(chapterId = 6, questionText = "What is the LCM of 4 and 6?",
                optionA = "8", optionB = "10", optionC = "12", optionD = "24", correctAnswer = "C"),
            Question(chapterId = 6, questionText = "Which of these is an irrational number?",
                optionA = "1/3", optionB = "√2", optionC = "0.5", optionD = "4/2", correctAnswer = "B"),
            Question(chapterId = 6, questionText = "Euclid's division lemma: a = bq + ?",
                optionA = "p", optionB = "r", optionC = "q", optionD = "a", correctAnswer = "B")
        ).forEach { viewModel.insertQuestion(it) }

        listOf(
            Question(chapterId = 11, questionText = "When did the Non-Cooperation Movement begin?",
                optionA = "1919", optionB = "1920", optionC = "1922", optionD = "1930", correctAnswer = "B"),
            Question(chapterId = 11, questionText = "Who wrote 'Hind Swaraj'?",
                optionA = "Nehru", optionB = "Ambedkar", optionC = "Gandhi", optionD = "Bose", correctAnswer = "C"),
            Question(chapterId = 11, questionText = "The Simon Commission was boycotted because?",
                optionA = "It had no Indians", optionB = "It was too expensive", optionC = "It had no British", optionD = "None", correctAnswer = "A"),
            Question(chapterId = 11, questionText = "Salt March was in which year?",
                optionA = "1928", optionB = "1929", optionC = "1930", optionD = "1931", correctAnswer = "C"),
            Question(chapterId = 11, questionText = "Rowlatt Act was passed in?",
                optionA = "1917", optionB = "1918", optionC = "1919", optionD = "1920", correctAnswer = "C")
        ).forEach { viewModel.insertQuestion(it) }

        listOf(
            Question(chapterId = 16, questionText = "Who is the author of 'A Letter to God'?",
                optionA = "G.L. Fuentes", optionB = "Lencho", optionC = "Mark Twain", optionD = "Anton Chekov", correctAnswer = "A"),
            Question(chapterId = 16, questionText = "Nelson Mandela became president in which year?",
                optionA = "1990", optionB = "1992", optionC = "1994", optionD = "1996", correctAnswer = "C"),
            Question(chapterId = 16, questionText = "What does 'Coorg' refer to?",
                optionA = "A river", optionB = "A district in Karnataka", optionC = "A mountain", optionD = "A city", correctAnswer = "B"),
            Question(chapterId = 16, questionText = "Anne Frank's diary is set during which war?",
                optionA = "World War I", optionB = "Cold War", optionC = "World War II", optionD = "Vietnam War", correctAnswer = "C"),
            Question(chapterId = 16, questionText = "What is the theme of 'Two Stories about Flying'?",
                optionA = "Fear and courage", optionB = "Love and war", optionC = "Science and nature", optionD = "Money and power", correctAnswer = "A")
        ).forEach { viewModel.insertQuestion(it) }
    }
}