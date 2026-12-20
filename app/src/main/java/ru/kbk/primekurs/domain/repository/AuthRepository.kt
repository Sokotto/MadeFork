package ru.kbk.primekurs.domain.repository

import ru.kbk.primekurs.domain.model.User

interface AuthRepository {
    suspend fun register(
        email: String,
        password: String,
        userName: String,
        fullName: String,
        phone: String
    ): Result<User>

    suspend fun login(email: String, password: String): Result<User>

    fun logout()
}
