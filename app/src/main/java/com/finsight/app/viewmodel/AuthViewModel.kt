package com.finsight.app.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class AuthViewModel : ViewModel() {

    private val _authState = MutableLiveData<AuthState>()
    val authState: LiveData<AuthState> = _authState

    // Simple local username stored in SharedPreferences
    var currentUserName: String = "User"

    fun signIn(context: Context, name: String) {
        if (name.isBlank()) {
            _authState.value = AuthState.Error("Please enter your name")
            return
        }
        val prefs = context.getSharedPreferences("finsight_prefs", Context.MODE_PRIVATE)
        prefs.edit().putString("user_name", name).apply()
        currentUserName = name
        _authState.value = AuthState.Authenticated(name)
    }

    fun checkSession(context: Context) {
        val prefs = context.getSharedPreferences("finsight_prefs", Context.MODE_PRIVATE)
        val name = prefs.getString("user_name", null)
        if (name != null) {
            currentUserName = name
            _authState.value = AuthState.Authenticated(name)
        } else {
            _authState.value = AuthState.SignedOut
        }
    }

    fun signOut(context: Context) {
        val prefs = context.getSharedPreferences("finsight_prefs", Context.MODE_PRIVATE)
        prefs.edit().remove("user_name").apply()
        _authState.value = AuthState.SignedOut
    }

    sealed class AuthState {
        object SignedOut : AuthState()
        data class Authenticated(val name: String) : AuthState()
        data class Error(val message: String) : AuthState()
    }
}