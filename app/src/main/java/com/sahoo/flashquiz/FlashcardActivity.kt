package com.sahoo.flashquiz

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.progressindicator.LinearProgressIndicator

class FlashcardActivity : AppCompatActivity() {

    private lateinit var questions: List<Question>
    private var currentIndex = 0
    private var isShowingFront = true

    private lateinit var progressBar: LinearProgressIndicator
    private lateinit var tvProgress: TextView
    private lateinit var tvCardSide: TextView
    private lateinit var tvCardContent: TextView
    private lateinit var cardView: View
    private lateinit var btnNext: Button
    private lateinit var btnPrevious: Button
    private lateinit var btnFinish: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_flashcard)
        
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val topic = intent.getStringExtra("TOPIC") ?: "Java"
        title = topic
        questions = QuestionRepository.getQuestions(topic)

        progressBar = findViewById(R.id.progressBar)
        tvProgress = findViewById(R.id.tvProgress)
        tvCardSide = findViewById(R.id.tvCardSide)
        tvCardContent = findViewById(R.id.tvCardContent)
        cardView = findViewById(R.id.cardView)
        btnNext = findViewById(R.id.btnNext)
        btnPrevious = findViewById(R.id.btnPrevious)
        btnFinish = findViewById(R.id.btnFinish)

        progressBar.max = questions.size
        updateCard()

        cardView.setOnClickListener {
            flipCard()
        }

        btnNext.setOnClickListener {
            if (currentIndex < questions.size - 1) {
                currentIndex++
                isShowingFront = true
                updateCard()
            }
        }

        btnPrevious.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                isShowingFront = true
                updateCard()
            }
        }

        btnFinish.setOnClickListener {
            finish()
        }
    }

    private fun updateCard() {
        if (questions.isEmpty()) return
        
        val question = questions[currentIndex]
        tvProgress.text = "${currentIndex + 1} / ${questions.size}"
        progressBar.setProgress(currentIndex + 1, true)
        
        if (isShowingFront) {
            tvCardSide.text = "QUESTION"
            tvCardSide.setTextColor(getColor(R.color.accent))
            tvCardContent.text = question.question
            tvCardContent.textSize = 24f
        } else {
            tvCardSide.text = "ANSWER"
            tvCardSide.setTextColor(getColor(R.color.primary))
            tvCardContent.text = question.answer
            tvCardContent.textSize = 18f
        }

        btnPrevious.isEnabled = currentIndex > 0
        
        if (currentIndex == questions.size - 1) {
            btnNext.visibility = View.GONE
            btnFinish.visibility = View.VISIBLE
        } else {
            btnNext.visibility = View.VISIBLE
            btnFinish.visibility = View.GONE
        }
    }

    private fun flipCard() {
        cardView.animate()
            .rotationY(90f)
            .setDuration(150)
            .withEndAction {
                isShowingFront = !isShowingFront
                updateCard()
                cardView.rotationY = -90f
                cardView.animate()
                    .rotationY(0f)
                    .setDuration(150)
                    .start()
            }.start()
    }
}
