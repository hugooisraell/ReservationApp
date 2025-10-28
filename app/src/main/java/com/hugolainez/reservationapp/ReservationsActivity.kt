package com.hugolainez.reservationapp

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.icu.util.Calendar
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

    @SuppressLint("DefaultLocale")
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

        dateEt.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val date = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    dateEt.setText(date)
                }, year, month, day
            )

            datePicker.show()
        }

        timeEt.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            val timePicker = TimePickerDialog(
                this,
                { _, selectedHour, selectedMinute ->
                    val time = String.format("%02d:%02d", selectedHour, selectedMinute)
                    timeEt.setText(time)
                }, hour, minute, true
            )

            timePicker.show()
        }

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

    @SuppressLint("NotifyDataSetChanged", "DefaultLocale")
    private fun editReservation(reservation: Reservation) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Edit Reservation")

        val view = layoutInflater.inflate(R.layout.new_reservation_dialog, null)
        builder.setView(view)

        val roomEt = view.findViewById<EditText>(R.id.room_et)
        val dateEt = view.findViewById<EditText>(R.id.date_et)
        val timeEt = view.findViewById<EditText>(R.id.time_et)

        // Load data
        roomEt.setText(reservation.room)
        dateEt.setText(reservation.date)
        timeEt.setText(reservation.time)

        dateEt.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val date = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    dateEt.setText(date)
                }, year, month, day
            )

            datePicker.show()
        }

        timeEt.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            val timePicker = TimePickerDialog(
                this,
                { _, selectedHour, selectedMinute ->
                    val time = String.format("%02d:%02d", selectedHour, selectedMinute)
                    timeEt.setText(time)
                }, hour, minute, true
            )

            timePicker.show()
        }

        builder.setPositiveButton("Save") { _, _ ->
            reservation.room = roomEt.text.toString()
            reservation.date = dateEt.text.toString()
            reservation.time = timeEt.text.toString()

            if(reservation.room.isBlank() || reservation.date.isBlank() || reservation.time.isBlank()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setPositiveButton
            }

            ReservationStore.edit(this, reservation)
            reservations[reservations.indexOf(reservation)] = reservation
            findViewById<RecyclerView>(R.id.reservations_rv).adapter?.notifyDataSetChanged()
        }

        builder.setNegativeButton("Cancel", null)
        builder.create().show()
    }

    private fun deleteReservation(reservation: Reservation) {
        AlertDialog.Builder(this)
            .setTitle("Delete")
            .setMessage("Are you sure you want to delete this reservation?")
            .setPositiveButton("Yes") { _, _ ->
                ReservationStore.delete(this, reservation.id)

                val index = reservations.indexOf(reservation)
                reservations.removeAt(index)

                findViewById<RecyclerView>(R.id.reservations_rv).adapter?.notifyItemRemoved(index)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reservations)

        reservations.clear()
        reservations.addAll(ReservationStore.getAll(this))

        val recyclerView = findViewById<RecyclerView>(R.id.reservations_rv)
        val adapter = ReservationAdapter(
            reservations,
            onEdit = { reservation -> editReservation(reservation) },
            onDelete = { reservation -> deleteReservation(reservation) }
        )

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        val addReservationBtn = findViewById<Button>(R.id.add_reservation_btn)

        addReservationBtn.setOnClickListener {
            showReservationDialog(adapter)
        }
    }
}