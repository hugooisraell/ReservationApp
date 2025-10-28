package com.hugolainez.reservationapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit

class HomeActivity : AppCompatActivity() {

    private fun navigateTo(activity: Class<*>) {
        startActivity(Intent(this, activity))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        val prefs = getSharedPreferences("session", MODE_PRIVATE)
        val currentUser = prefs.getString("currentUser", null)

        if (currentUser == null) {
            navigateTo(MainActivity::class.java)
            finish()
            return
        }

        val reservationsBtn = findViewById<Button>(R.id.reservations_btn)
        val profileBtn = findViewById<Button>(R.id.profile_btn)
        val informationBtn = findViewById<Button>(R.id.information_btn)
        val logoutBtn = findViewById<Button>(R.id.logout_btn)

        reservationsBtn.setOnClickListener {
            navigateTo(ReservationsActivity::class.java)
        }

        profileBtn.setOnClickListener {
            navigateTo(ProfileActivity::class.java)
        }

        informationBtn.setOnClickListener {
            navigateTo(InformationActivity::class.java)
        }

        logoutBtn.setOnClickListener {
            prefs.edit { clear() } // clear session

            Toast.makeText(this, "Closed session", Toast.LENGTH_SHORT).show()

            navigateTo(MainActivity::class.java)
            finish()
        }
    }
}