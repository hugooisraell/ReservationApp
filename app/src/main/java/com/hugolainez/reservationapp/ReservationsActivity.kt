package com.hugolainez.reservationapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
import java.util.UUID

class ReservationsActivity : AppCompatActivity() {

    private val reservations = mutableListOf<Reservation>()

    private fun showReservationDialog(adapter: ReservationAdapter) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("New Reservation")

        val view = layoutInflater.inflate(R.layout.new_reservation_dialog, null)
        builder.setView(view)


        val prefs = getSharedPreferences("session", MODE_PRIVATE)
        val user = prefs.getString("currentUser", "")!!

        val roomEt = view.findViewById<EditText>(R.id.room_et)
        val dateEt = view.findViewById<EditText>(R.id.date_et)
        val timeEt = view.findViewById<EditText>(R.id.time_et)

        builder.setPositiveButton("Save") {_, _->
            val newReservation = Reservation(
                id = UUID.randomUUID().toString(),
                user = user,
                room = roomEt.text.toString(),
                date = dateEt.text.toString(),
                time = timeEt.text.toString()
            )

            // Validate empty fields
            if(newReservation.room.isBlank() || newReservation.date.isBlank() || newReservation.time.isBlank()) {
                Toast.makeText(this, "Fill in all fields", Toast.LENGTH_SHORT).show()
                return@setPositiveButton
            }

            ReservationStore.add(this, newReservation)
            reservations.add(newReservation)
            adapter.notifyItemInserted(reservations.size - 1)
        }

        builder.setNegativeButton("Cancel", null)

        builder.create().show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reservations)

        reservations.clear()
        reservations.addAll(ReservationStore.getAll(this))

        val recyclerView = findViewById<RecyclerView>(R.id.reservations_rv)
        val adapter = ReservationAdapter(reservations)

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        val addReservationBtn = findViewById<Button>(R.id.add_reservation_btn)

        addReservationBtn.setOnClickListener {
            showReservationDialog(adapter)
        }
    }
}