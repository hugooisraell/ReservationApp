package com.hugolainez.reservationapp
data class Reservation(
    val id: String,
    val user: String,
    var room: String,
    var date: String,
    var time: String
)