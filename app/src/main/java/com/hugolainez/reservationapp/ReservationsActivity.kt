package com.hugolainez.reservationapp

import Reservation
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager

class ReservationsActivity : AppCompatActivity() {

    private val reservations = mutableListOf<Reservation>()

    private fun showReservationDialog(adapter: ReservationAdapter) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("New Reservation")

        val view = layoutInflater.inflate(R.layout.new_reservation_dialog, null)
        builder.setView(view)

        val titleEt = view.findViewById<EditText>(R.id.title_et)
        val dateEt = view.findViewById<EditText>(R.id.date_et)

        builder.setPositiveButton("Save") {_, _->
            val title = titleEt.text.toString()
            val date = dateEt.text.toString()

            reservations.add(Reservation(title, date))
            adapter.notifyItemInserted(reservations.size - 1)
        }

        builder.setNegativeButton("Cancel", null)

        builder.create().show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reservations)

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