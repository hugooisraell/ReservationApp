package com.hugolainez.reservationapp

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import androidx.core.content.edit

object ReservationStore {
    private const val PREFS_NAME = "reservations_app"
    private const val KEY_RESERVATIONS = "reservation_list"
    private val gson = Gson()

    private fun getPrefs(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getAll(context: Context): MutableList<Reservation> {
        val prefs = getPrefs(context)
        val json = prefs.getString(KEY_RESERVATIONS, null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<Reservation>>() {}.type
        return gson.fromJson(json, type)
    }

    fun saveAll(context: Context, reservations: MutableList<Reservation>) {
        val prefs = getPrefs(context)
        val json = gson.toJson(reservations)
        prefs.edit { putString(KEY_RESERVATIONS, json) }
    }

    fun add(context: Context, reservation: Reservation) {
        val reservations = getAll(context)
        reservations.add(reservation)
        saveAll(context, reservations)
    }

    fun delete(context: Context, id: String) {
        val reservations = getAll(context)
        reservations.removeAll { it.id == id }
        saveAll(context, reservations)
    }

    fun edit(context: Context, editedReservation: Reservation) {
        val reservations = getAll(context)
        val index = reservations.indexOfFirst { it.id == editedReservation.id }
        if (index != -1) {
            reservations[index] = editedReservation
            saveAll(context, reservations)
        }
    }
}