package com.nutritrack.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

object AuthManager {
    private val _userID: MutableState<String?> = mutableStateOf(null)
    private lateinit var sharedPref: SharedPreferences

    fun getLastLoginUser(context: Context) {

        sharedPref = context.getSharedPreferences("auth_manager", Context.MODE_PRIVATE)
        _userID.value = sharedPref.getString("id", null)
    }

    fun login(userID: String){
        _userID.value = userID
        updateID()
    }

    fun logout() {
        _userID.value = null
        updateID()
    }

    private fun updateID() {
        val editor = sharedPref.edit()
        editor.putString("id", _userID.value)
        editor.apply()
    }

    fun getPatientID(): String? {
        return _userID.value
    }
}