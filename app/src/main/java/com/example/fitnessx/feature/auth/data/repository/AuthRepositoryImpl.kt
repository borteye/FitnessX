package com.example.fitnessx.feature.auth.data.repository

import com.example.fitnessx.core.domain.model.AuthUser
import com.example.fitnessx.core.domain.repository.AuthRepository
import com.example.fitnessx.feature.auth.data.mapper.AuthMapper.toAuthError
import com.example.fitnessx.feature.auth.data.mapper.AuthMapper.toAuthUser
import com.example.fitnessx.feature.auth.data.model.GoogleAuthResult
import com.example.fitnessx.feature.auth.data.source.remote.AuthFirebaseDataSource
import com.example.fitnessx.feature.auth.domain.model.AuthError
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val dataSource: AuthFirebaseDataSource
) : AuthRepository {

    override suspend fun loginWithEmail(email: String, password: String): Result<AuthUser> {
        return try {
            val firebaseUser = dataSource.loginWithEmail(email, password)

            val authUser = firebaseUser?.toAuthUser()
                ?: return Result.failure(Exception("Login failed: user is null"))

            Result.success(authUser)
        } catch (e: FirebaseAuthInvalidCredentialsException) {
            println("Exception from firebase is $e")
            Result.failure(Exception("Invalid email or password"))

        } catch (e: Exception) {
            Result.failure(Exception(e.message ?: "Unknown error"))
        }
    }

    override suspend fun loginWithGoogle(idToken: String): Result<GoogleAuthResult> {
        return try {
            val firebaseUser = dataSource.loginWithGoogle(idToken)

            val user = firebaseUser.user ?: return Result.failure(Exception("Google login failed"))

            val isNewUser = firebaseUser.isNewUser


            Result.success(
                GoogleAuthResult(
                    user = user, isNewUser = isNewUser
                )
            )
        } catch (e: Exception) {
            Result.failure(Exception(e.message ?: "Google sign-in failed"))
        }
    }

    override suspend fun registerWithEmail(
        firstName: String, lastName: String, email: String, password: String
    ): Result<AuthUser> {
        return try {
            val firebaseUser = dataSource.registerWithEmail(email, password)

            val authUser = firebaseUser?.toAuthUser()
                ?: return Result.failure(AuthError.Unknown("User profile mapping failed."))

            Result.success(authUser)
        } catch (e: Exception) {
            Result.failure(e.toAuthError())
        }
    }

    override fun getCurrentUser(): AuthUser? = dataSource.getCurrentUser()?.toAuthUser()


    override fun logout() = dataSource.logout()


}