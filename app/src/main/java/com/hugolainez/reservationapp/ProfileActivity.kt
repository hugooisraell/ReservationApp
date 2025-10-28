package com.hugolainez.reservationapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    lateinit var firstName : EditText
    lateinit var lastName : EditText
    lateinit var email : EditText
    lateinit var phone : EditText
    lateinit var saveBtn : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)

        firstName = findViewById(R.id.firstname_edit)
        lastName = findViewById(R.id.lastname_edit)
        email = findViewById(R.id.email_edit)
        phone = findViewById(R.id.phone_edit)
        saveBtn = findViewById(R.id.save_btn)

        val prefs = getSharedPreferences("session", MODE_PRIVATE)
        val currentUser = prefs.getString("currentUser", null)

        if (currentUser == null) {
            finish() // If there is no user logged in, we exit
            return
        }

        val users = UserStore.getAllUsers(this)
        val user = users.find { it.username == currentUser } ?: return

        prefs.apply {
            firstName.setText(getString("firstname", user.firstName))
            lastName.setText(getString("lastname", user.lastName))
            email.setText(getString("email", user.email))
            phone.setText(getString("phone", user.phone))
        }

        saveBtn.setOnClickListener {
            val newFirstName = firstName.text.toString().trim()
            val newLastName = lastName.text.toString().trim()
            val newEmail = email.text.toString().trim()
            val newPhone = phone.text.toString().trim()

            val users = UserStore.getAllUsers(this)
            val index = users.indexOfFirst { it.username == currentUser }

            if (index != -1) {
                val updatedUser = users[index].copy(
                    firstName = newFirstName,
                    lastName = newLastName,
                    email = newEmail,
                    phone = newPhone
                )

                users[index] = updatedUser
                UserStore.saveUsers(this, users)

                Toast.makeText(this, "Saved changes", Toast.LENGTH_SHORT).show()
            }
        }
    }
}