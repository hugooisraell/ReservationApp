package com.hugolainez.reservationapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ReservationAdapter(
    private val reservations: MutableList<Reservation>,
    private val onEdit: (Reservation) -> Unit,
    private val onDelete: (Reservation) -> Unit
) : RecyclerView.Adapter<ReservationAdapter.ReservationViewHolder>() {

    class ReservationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val user: TextView = itemView.findViewById(R.id.reservation_user_tv)
        val room: TextView = itemView.findViewById(R.id.reservation_room_tv)
        val date: TextView = itemView.findViewById(R.id.reservation_date_tv)
        val time: TextView = itemView.findViewById(R.id.reservation_time_tv)
        val editBtn: Button = itemView.findViewById(R.id.edit_reservation_btn)
        val deleteBtn: Button = itemView.findViewById(R.id.delete_reservation_btn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReservationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.reservation_item, parent, false)
        return ReservationViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReservationViewHolder, position: Int) {
        val reservation = reservations[position]
        holder.user.text = reservation.user
        holder.room.text = reservation.room
        holder.date.text = reservation.date
        holder.time.text = reservation.time

        holder.editBtn.setOnClickListener { onEdit(reservation) }
        holder.deleteBtn.setOnClickListener { onDelete(reservation) }
    }

    override fun getItemCount(): Int = reservations.size
}
