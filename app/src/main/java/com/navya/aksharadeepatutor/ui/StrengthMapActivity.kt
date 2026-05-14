package com.navya.aksharadeepaturor.ui

import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.github.mikephil.charting.charts.RadarChart
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.navya.aksharadeepaturor.R
import com.navya.aksharadeepaturor.viewmodel.MainViewModel

class StrengthMapActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_strength_map)

        title = "Strength Map 🕸️"
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        viewModel.allSubjects.observe(this) { subjects ->
            if (subjects.isEmpty()) {
                Toast.makeText(this,
                    "Complete some quizzes first!",
                    Toast.LENGTH_SHORT).show()
                return@observe
            }

            // Radar Chart
            val chart = findViewById<RadarChart>(R.id.radarChart)
            val entries = subjects.map { RadarEntry(it.score) }
            val labels = subjects.map { it.name }

            val dataSet = RadarDataSet(entries, "Subject Strength").apply {
                color = 0xFF6200EE.toInt()
                fillColor = 0xFF6200EE.toInt()
                setDrawFilled(true)
                fillAlpha = 100
                lineWidth = 2f
            }

            chart.data = RadarData(dataSet)
            chart.xAxis.valueFormatter = IndexAxisValueFormatter(labels)
            chart.description.isEnabled = false
            chart.animateXY(1000, 1000)
            chart.invalidate()

            // Strength/Weakness Analysis
            val tvAnalysis = findViewById<TextView>(R.id.tvStrengthAnalysis)
            val analysis = StringBuilder()
            analysis.append("📊 Your Performance:\n\n")

            subjects.forEach { subject ->
                val (emoji, status) = when {
                    subject.score >= 70f -> Pair("✅", "Strong")
                    subject.score >= 40f -> Pair("⚠️", "Average")
                    else -> Pair("❌", "Needs Work")
                }
                val percent = subject.score.toInt()
                analysis.append("$emoji ${subject.name} → $status ($percent% score)\n")
            }

            tvAnalysis.text = analysis.toString()
        }
    }
}