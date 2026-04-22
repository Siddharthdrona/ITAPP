package com.sahoo.flashquiz

import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.progressindicator.LinearProgressIndicator

class QuizActivity : AppCompatActivity() {

    private lateinit var questions: List<Question>
    private var currentIndex = 0
    private var score = 0

    private lateinit var tvQuizProgress: TextView
    private lateinit var tvScore: TextView
    private lateinit var quizProgressBar: LinearProgressIndicator
    private lateinit var tvQuestion: TextView
    private lateinit var rgOptions: RadioGroup
    private lateinit var rbOptions: List<RadioButton>
    private lateinit var btnSubmit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)
        
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val topic = intent.getStringExtra("TOPIC") ?: "Java"
        title = topic
        questions = QuestionRepository.getQuestions(topic)

        tvQuizProgress = findViewById(R.id.tvQuizProgress)
        tvScore = findViewById(R.id.tvScore)
        quizProgressBar = findViewById(R.id.quizProgressBar)
        tvQuestion = findViewById(R.id.tvQuestion)
        rgOptions = findViewById(R.id.rgOptions)
        rbOptions = listOf(
            findViewById(R.id.rbOption1),
            findViewById(R.id.rbOption2),
            findViewById(R.id.rbOption3),
            findViewById(R.id.rbOption4)
        )
        btnSubmit = findViewById(R.id.btnSubmit)

        quizProgressBar.max = questions.size
        updateQuestion()

        btnSubmit.setOnClickListener {
            val selectedId = rgOptions.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedRadioButton = findViewById<RadioButton>(selectedId)
            val selectedIndex = rbOptions.indexOf(selectedRadioButton)

            if (selectedIndex == questions[currentIndex].correctOptionIndex) {
                score++
                Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Wrong! Correct answer: ${questions[currentIndex].answer}", Toast.LENGTH_SHORT).show()
            }

            currentIndex++
            if (currentIndex < questions.size) {
                updateQuestion()
            } else {
                showResult()
            }
        }
    }

    private fun updateQuestion() {
        val question = questions[currentIndex]
        tvQuizProgress.text = "Question ${currentIndex + 1} / ${questions.size}"
        tvScore.text = "Score: $score"
        quizProgressBar.setProgress(currentIndex + 1, true)
        tvQuestion.text = question.question

        rgOptions.clearCheck()
        for (i in rbOptions.indices) {
            rbOptions[i].text = question.options[i]
        }
    }

    private fun showResult() {
        val topic = intent.getStringExtra("TOPIC") ?: "Unknown"
        val sharedPref = getSharedPreferences("FlashQuizScores", android.content.Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putInt(topic, score)
            apply()
        }

        AlertDialog.Builder(this)
            .setTitle("Quiz Completed")
            .setMessage("Your final score is $score out of ${questions.size}")
            .setPositiveButton("Finish") { _, _ ->
                finish()
            }
            .setCancelable(false)
            .show()
    }
}
