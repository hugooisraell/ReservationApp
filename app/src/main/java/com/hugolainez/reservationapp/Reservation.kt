package com.hugolainez.reservationapp
data class Reservation(
    val id: String,
    val user: String,
    val room: String,
    val date: String,
    val time: String
)