package com.hugolainez.reservationapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SignupActivity : AppCompatActivity() {

    lateinit var usernameInput: EditText
    lateinit var passwordInput : EditText
    lateinit var firstNameInput : EditText
    lateinit var lastNameInput : EditText
    lateinit var emailInput : EditText
    lateinit var phoneInput : EditText
    lateinit var registerBtn : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)

        usernameInput = findViewById(R.id.sg_username)
        passwordInput = findViewById(R.id.sg_password)
        firstNameInput = findViewById(R.id.sg_firstname)
        lastNameInput = findViewById(R.id.sg_lastname)
        emailInput = findViewById(R.id.sg_email)
        phoneInput = findViewById(R.id.sg_phone)
        registerBtn = findViewById(R.id.register_btn)

        registerBtn.setOnClickListener {
            val username = usernameInput.text.toString().trim()
            val password = passwordInput.text.toString()
            val firstname = firstNameInput.text.toString().trim()
            val lastname = lastNameInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val phone = phoneInput.text.toString().trim()

            if (username.isEmpty() || password.isEmpty() || firstname.isEmpty() ||
                lastname.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = User(username, password, firstname, lastname, email, phone)

            val registered = UserStore.register(this, user)

            if (registered) {
                Toast.makeText(this, "Account created", Toast.LENGTH_SHORT).show()
                finish() // back to login
            } else {
                Toast.makeText(this, "User or email already exists", Toast.LENGTH_SHORT).show()
            }
        }
    }
}