package com.example.mynotes.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

class AuthRepository(private val auth:FirebaseAuth = FirebaseAuth.getInstance()) {

    val currentUser: FirebaseUser?
        get() = auth.currentUser


    suspend fun signUp(email: String, password: String):Result<FirebaseUser> {

        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val user = result.user?: throw Exception("User is null")
            Result.success(result.user!!)

        } catch (e: Exception) {
            Result.failure(e)
        }


    }


    suspend fun signIn(email: String, password: String):Result<FirebaseUser> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val user = result.user?: throw Exception("User is null")
            Result.success(result.user!!)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }


    fun logout() {
        auth.signOut()
    }
}