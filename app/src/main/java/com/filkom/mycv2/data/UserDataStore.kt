package com.filkom.mycv2.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.userDataStore by preferencesDataStore(name = "user_prefs")

class UserDataStore(private val context: Context) {

    companion object {
        val NAMA_KEY = stringPreferencesKey("nama")
        val NIM_KEY = stringPreferencesKey("nim")
        val EMAIL_KEY = stringPreferencesKey("email")
        val ALAMAT_KEY = stringPreferencesKey("alamat")
        val PASSWORD_KEY = stringPreferencesKey("password")
    }

    suspend fun saveUser(nama: String, nim: String, email: String, alamat: String, password: String) {
        context.userDataStore.edit { prefs ->
            prefs[NAMA_KEY] = nama
            prefs[NIM_KEY] = nim
            prefs[EMAIL_KEY] = email
            prefs[ALAMAT_KEY] = alamat
            prefs[PASSWORD_KEY] = password
        }
    }

    fun getUser(): Flow<UserModel?> {
        return context.userDataStore.data.map { prefs: Preferences ->
            val nama = prefs[NAMA_KEY]
            val nim = prefs[NIM_KEY]
            val email = prefs[EMAIL_KEY]
            val alamat = prefs[ALAMAT_KEY]
            val password = prefs[PASSWORD_KEY]

            if (nama != null && nim != null && email != null && password != null) {
                UserModel(nama, nim, email, alamat ?: "-", password)
            } else null
        }
    }

    suspend fun clearUser() {
        context.userDataStore.edit { it.clear() }
    }
}

data class UserModel(
    val nama: String,
    val nim: String,
    val email: String,
    val alamat: String,
    val password: String
)
