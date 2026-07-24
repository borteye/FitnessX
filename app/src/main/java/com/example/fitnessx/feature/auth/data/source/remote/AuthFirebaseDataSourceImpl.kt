package com.example.fitnessx.feature.auth.data.source.remote

import com.example.fitnessx.feature.auth.data.mapper.AuthMapper.toAuthUser
import com.example.fitnessx.feature.auth.data.model.GoogleAuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class AuthFirebaseDataSourceImpl @Inject constructor(private val firebaseAuth: FirebaseAuth) :
    AuthFirebaseDataSource {

    override suspend fun loginWithEmail(email: String, password: String): FirebaseUser? {
        val result = firebaseAuth
            .signInWithEmailAndPassword(email, password)
            .await()

        return result.user
    }

    override suspend fun loginWithGoogle(idToken: String): GoogleAuthResult {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        val result = firebaseAuth.signInWithCredential(credential).await()

        return GoogleAuthResult(
            user = result.user?.toAuthUser(),
            isNewUser = result.additionalUserInfo?.isNewUser == true
        )
    }

    override suspend fun registerWithEmail(
        email: String,
        password: String
    ): FirebaseUser? {
        val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()

        return result.user
    }

    override fun getCurrentUser(): FirebaseUser? {
        return firebaseAuth.currentUser
    }

    override fun logout() {
        firebaseAuth.signOut()
    }
}