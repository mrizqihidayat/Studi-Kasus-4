package com.filkom.mycv2.screen.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class User(
    val nama: String = "",
    val nim: String = "",
    val email: String = "",
    val password: String = "",
    val alamat: String = ""
)

class AuthViewModel : ViewModel() {

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users

    fun registerUser(nama: String, nim: String, email: String, password: String, alamat: String) {
        viewModelScope.launch {
            val newUser = User(nama, nim, email, password, alamat)
            _users.value = _users.value + newUser
        }
    }

    fun loginUser(email: String, password: String): User? {
        return _users.value.find { it.email == email && it.password == password }
    }
}
