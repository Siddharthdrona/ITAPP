package com.sahoo.flashquiz

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tilEmail = findViewById<TextInputLayout>(R.id.tilEmail)
        val tilPassword = findViewById<TextInputLayout>(R.id.tilPassword)
        val etUsername = findViewById<TextInputEditText>(R.id.etUsername)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val etBranch = findViewById<AutoCompleteTextView>(R.id.etBranch)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        // Setup Branch Dropdown
        val branches = resources.getStringArray(R.array.branches)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, branches)
        etBranch.setAdapter(adapter)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val branch = etBranch.text.toString().trim()

            // Reset errors
            tilEmail.error = null
            tilPassword.error = null

            if (username.isEmpty() || email.isEmpty() || password.isEmpty() || branch.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Professional Email Validation
            if (!isValidEmail(email)) {
                tilEmail.error = "Invalid email format (example@gmail.com)"
                return@setOnClickListener
            }

            // Professional Password Validation
            if (!isValidPassword(password)) {
                tilPassword.error = "Min 6 chars, 1 uppercase, 1 number"
                return@setOnClickListener
            }

            // If all validations pass
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("USERNAME", username)
            intent.putExtra("BRANCH", branch)
            startActivity(intent)
            finish()
        }
    }

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches() && email.endsWith("@gmail.com")
    }

    private fun isValidPassword(password: String): Boolean {
        if (password.length < 6) return false
        if (!password.any { it.isUpperCase() }) return false
        if (!password.any { it.isDigit() }) return false
        return true
    }
}
