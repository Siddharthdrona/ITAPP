package com.sahoo.flashquiz

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MarksSheetActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_marks_sheet)
        
        val mainView = findViewById<View>(R.id.tvMarksSheetTitle).parent as View
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val llMarksContainer = findViewById<LinearLayout>(R.id.llMarksContainer)
        val btnBackToHome = findViewById<Button>(R.id.btnBackToHome)

        val branch = intent.getStringExtra("BRANCH") ?: "CSE"
        val subjectsArrayId = if (branch == "CSE") R.array.cse_topics else R.array.ece_topics
        val branchSubjects = resources.getStringArray(subjectsArrayId).toSet()

        val sharedPref = getSharedPreferences("FlashQuizScores", Context.MODE_PRIVATE)
        val allScores = sharedPref.all

        // Filter scores based on branch subjects
        val filteredScores = allScores.filter { branchSubjects.contains(it.key) }

        if (filteredScores.isEmpty()) {
            val tvEmpty = TextView(this).apply {
                text = "No tests attempted yet for $branch."
                setTextColor(Color.GRAY)
                textSize = 16f
                gravity = Gravity.CENTER
                setPadding(0, 40, 0, 40)
            }
            llMarksContainer.addView(tvEmpty)
        } else {
            filteredScores.forEach { (subject, score) ->
                addScoreRow(llMarksContainer, subject, score.toString())
            }
        }

        btnBackToHome.setOnClickListener {
            finish()
        }
    }

    private fun addScoreRow(container: LinearLayout, subject: String, score: String) {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            setPadding(0, 32, 0, 32)
        }

        val tvSubject = TextView(this).apply {
            text = subject
            setTextColor(Color.WHITE)
            textSize = 18f
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        }

        val tvScoreText = TextView(this).apply {
            text = "$score Marks"
            setTextColor(getColor(R.color.brand_maroon))
            textSize = 18f
            typeface = Typeface.DEFAULT_BOLD
        }

        row.addView(tvSubject)
        row.addView(tvScoreText)
        
        // Add divider
        val divider = View(this).apply {
            layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 2)
            setBackgroundColor(Color.parseColor("#333333"))
        }

        container.addView(row)
        container.addView(divider)
    }
}
