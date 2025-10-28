package com.hugolainez.reservationapp

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import androidx.core.content.edit

object UserStore {
    private const val PREFS_NAME = "users_app"
    private const val KEY_USERS = "user_list"
    private val gson = Gson()

    private fun getPrefs(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getAllUsers(context: Context): MutableList<User> {
        val prefs = getPrefs(context)
        val json = prefs.getString(KEY_USERS, null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<User>>() {}.type
        return gson.fromJson(json, type)
    }

    fun saveUsers(context: Context, users: MutableList<User>) {
        val prefs = getPrefs(context)
        val json = gson.toJson(users)
        prefs.edit { putString(KEY_USERS, json) }
    }

    fun register(context: Context, newUser: User): Boolean {
        val users = getAllUsers(context)

        // verify that there are NO duplicate usernames or emails
        if (users.any { it.username == newUser.username || it.email == newUser.email }) {
            return false
        }

        users.add(newUser)
        saveUsers(context, users)
        return true
    }
}