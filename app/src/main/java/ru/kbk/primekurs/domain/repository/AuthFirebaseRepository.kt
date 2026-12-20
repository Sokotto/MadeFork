package ru.kbk.primekurs.domain.repository

import kotlinx.coroutines.tasks.await
import ru.kbk.primekurs.domain.FirebaseModule
import ru.kbk.primekurs.domain.model.User

class AuthFirebaseRepository : AuthRepository {

    private val auth = FirebaseModule.auth
    private val firestore = FirebaseModule.firestore

    private fun toEmail(login: String): String =
        if ("@" in login) login else "$login@madefork.app"

    override suspend fun register(
        email: String,
        password: String,
        userName: String,
        fullName: String,
        phone: String
    ): Result<User> {
        return try {
            val authEmail = toEmail(email)
            val result = auth.createUserWithEmailAndPassword(authEmail, password).await()
            val uid = result.user?.uid ?: throw Exception("UID null")
            val user = User(
                uid = uid,
                email = authEmail,
                userName = userName,
                fullName = fullName,
                phone = phone
            )
            firestore.collection("persons").document(uid).set(user).await()
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun login(email: String, password: String): Result<User> {
        return try {
            val result = auth.signInWithEmailAndPassword(toEmail(email), password).await()
            val uid = result.user?.uid ?: throw Exception("UID null")
            val snapshot = firestore.collection("persons").document(uid).get().await()
            val user = snapshot.toObject(User::class.java) ?: throw Exception("User not found")
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun logout() {
        auth.signOut()
    }
}
