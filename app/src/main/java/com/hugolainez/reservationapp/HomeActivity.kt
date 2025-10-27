package com.hugolainez.reservationapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private fun navigateTo(activity: Class<*>) {
        startActivity(Intent(this, activity))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        val reservationsBtn = findViewById<Button>(R.id.reservations_btn)
        val profileBtn = findViewById<Button>(R.id.profile_btn)
        val informationBtn = findViewById<Button>(R.id.information_btn)

        reservationsBtn.setOnClickListener {
            navigateTo(ReservationsActivity::class.java)
        }

        profileBtn.setOnClickListener {
            navigateTo(ProfileActivity::class.java)
        }

        informationBtn.setOnClickListener {
            navigateTo(InformationActivity::class.java)
        }
    }
}