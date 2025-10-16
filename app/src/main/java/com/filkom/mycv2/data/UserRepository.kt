package com.filkom.mycv2.screen.viewmodel

import com.filkom.mycv2.data.UserDataStore
import kotlinx.coroutines.flow.Flow
import com.filkom.mycv2.data.UserModel

class UserRepository(private val userDataStore: UserDataStore) {
    fun getUser(): Flow<UserModel?> = userDataStore.getUser()
    suspend fun saveUser(nama: String, nim: String, email: String, alamat: String, password: String) {
        userDataStore.saveUser(nama, nim, email, alamat, password)
    }
    suspend fun clearUser() = userDataStore.clearUser()
}
