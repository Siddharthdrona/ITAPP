package com.sahoo.flashquiz

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val topicSpinner = findViewById<AutoCompleteTextView>(R.id.topicSpinner)
        val btnStartLearning = findViewById<Button>(R.id.btnStartLearning)
        val btnTakeQuiz = findViewById<Button>(R.id.btnTakeQuiz)
        val btnViewMarks = findViewById<Button>(R.id.btnViewMarks)
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val tvBranch = findViewById<TextView>(R.id.tvBranch)

        val username = intent.getStringExtra("USERNAME") ?: "Guest"
        val branch = intent.getStringExtra("BRANCH") ?: "CSE"
        
        tvWelcome.text = "Hello, $username!"
        tvBranch.text = "Branch: $branch"

        // Set subjects based on branch
        val subjectsArrayId = if (branch == "CSE") R.array.cse_topics else R.array.ece_topics
        val subjects = resources.getStringArray(subjectsArrayId)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, subjects)
        topicSpinner.setAdapter(adapter)

        btnStartLearning.setOnClickListener {
            val selectedTopic = topicSpinner.text.toString()
            if (selectedTopic.isEmpty() || selectedTopic == "Select Topic") {
                topicSpinner.error = "Please select a topic"
                return@setOnClickListener
            }
            val intent = Intent(this, FlashcardActivity::class.java)
            intent.putExtra("TOPIC", selectedTopic)
            startActivity(intent)
        }

        btnTakeQuiz.setOnClickListener {
            val selectedTopic = topicSpinner.text.toString()
            if (selectedTopic.isEmpty() || selectedTopic == "Select Topic") {
                topicSpinner.error = "Please select a topic"
                return@setOnClickListener
            }
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("TOPIC", selectedTopic)
            startActivity(intent)
        }

        btnViewMarks.setOnClickListener {
            val intent = Intent(this, MarksSheetActivity::class.java)
            intent.putExtra("BRANCH", branch)
            startActivity(intent)
        }
    }
}
