package com.example.fitnessx.feature.auth.domain.usecase

import android.util.Patterns
import com.example.fitnessx.feature.auth.domain.model.ValidationResult
import javax.inject.Inject

class ValidateAuthInputUseCase @Inject constructor() {

    fun validateFirstName(firstName: String): ValidationResult {
        if (firstName.isBlank()) return ValidationResult.Error("First name cannot be empty")
        return ValidationResult.Success
    }

    fun validateLastName(lastName: String): ValidationResult {
        if (lastName.isBlank()) return ValidationResult.Error("Last name cannot be empty")
        return ValidationResult.Success
    }

    fun validateEmail(email: String): ValidationResult {
        if (email.isBlank()) return ValidationResult.Error("Email cannot be empty")
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches())
            return ValidationResult.Error("Invalid email format")
        return ValidationResult.Success
    }

    fun validatePassword(password: String): ValidationResult {
        if (password.isBlank()) return ValidationResult.Error("Password cannot be empty")
        if (password.length < 8) return ValidationResult.Error("Password too short")
        return ValidationResult.Success
    }


    fun validateIdToken(idToken: String): ValidationResult {
        if (idToken.isBlank()) return ValidationResult.Error("Invalid Google Token")
        return ValidationResult.Success
    }


}