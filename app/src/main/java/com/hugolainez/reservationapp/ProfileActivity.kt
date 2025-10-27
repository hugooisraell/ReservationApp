package com.hugolainez.reservationapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit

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

        val prefs = getSharedPreferences("profile", MODE_PRIVATE)

        prefs.apply {
            firstName.setText(getString("firstname", ""))
            lastName.setText(getString("lastname", ""))
            email.setText(getString("email", ""))
            phone.setText(getString("phone", ""))
        }

        saveBtn.setOnClickListener {
            prefs.edit {
                putString("firstname", firstName.text.toString())
                putString("lastname", lastName.text.toString())
                putString("email", email.text.toString())
                putString("phone", phone.text.toString())
            }

            Toast.makeText(this, "Saved changes", Toast.LENGTH_SHORT).show()
        }
    }
}