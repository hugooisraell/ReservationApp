package com.hugolainez.reservationapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import androidx.core.content.edit

class MainActivity : AppCompatActivity() {

    lateinit var usernameInput : EditText
    lateinit var passwordInput : EditText
    lateinit var loginBtn : Button
    lateinit var signupBtn : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val prefs = getSharedPreferences("session", MODE_PRIVATE)
        val currentUser = prefs.getString("currentUser", null)

        if (currentUser != null) {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
            return
        }

        usernameInput = findViewById(R.id.username_input)
        passwordInput = findViewById(R.id.password_input)
        loginBtn = findViewById(R.id.login_btn)
        signupBtn = findViewById(R.id.signup_btn)

        loginBtn.setOnClickListener {
            val username = usernameInput.text.trim().toString()
            val password = passwordInput.text.trim().toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Enter your username and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val users = UserStore.getAllUsers(this)
            val userFound = users.find { it.username == username && it.password == password }

            if (userFound != null) {
                Toast.makeText(this, "Welcome ${userFound.firstName}", Toast.LENGTH_SHORT).show()

                // Save user in session
                val prefs = getSharedPreferences("session", MODE_PRIVATE)
                prefs.edit { putString("currentUser", userFound.username) }

                // Open Home
                startActivity(Intent(this, HomeActivity::class.java))
                finish() // So that you cannot return to the login page with “back”
            } else {
                Toast.makeText(this, "Incorrect credentials", Toast.LENGTH_SHORT).show()
            }
        }

        signupBtn.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }
    }
}