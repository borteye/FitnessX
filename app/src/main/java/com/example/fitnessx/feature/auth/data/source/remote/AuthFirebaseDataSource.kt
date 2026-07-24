package com.example.fitnessx.feature.auth.data.source.remote

import com.example.fitnessx.feature.auth.data.model.GoogleAuthResult
import com.google.firebase.auth.FirebaseUser

interface AuthFirebaseDataSource {
    suspend fun loginWithEmail(email: String, password: String): FirebaseUser?
    suspend fun registerWithEmail(email: String, password: String): FirebaseUser?
    suspend fun loginWithGoogle(idToken: String): GoogleAuthResult
    fun logout()
    fun getCurrentUser(): FirebaseUser?
}