package com.hugolainez.reservationapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ReservationAdapter(private val reservations: List<Reservation>) :
    RecyclerView.Adapter<ReservationAdapter.ReservationViewHolder>() {

    class ReservationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val user: TextView = itemView.findViewById(R.id.reservation_user_tv)
        val room: TextView = itemView.findViewById(R.id.reservation_room_tv)
        val date: TextView = itemView.findViewById(R.id.reservation_date_tv)
        val time: TextView = itemView.findViewById(R.id.reservation_time_tv)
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
    }

    override fun getItemCount(): Int = reservations.size
}
