package com.example.fitnessx.feature.auth.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnessx.feature.auth.domain.model.AuthError
import com.example.fitnessx.feature.auth.domain.model.ValidationResult
import com.example.fitnessx.feature.auth.domain.usecase.LoginWithEmailUseCase
import com.example.fitnessx.feature.auth.domain.usecase.LoginWithGoogleUseCase
import com.example.fitnessx.feature.auth.domain.usecase.RegisterWithEmailUseCase
import com.example.fitnessx.feature.auth.domain.usecase.ValidateAuthInputUseCase
import com.example.fitnessx.feature.auth.presentation.event.AuthEvent
import com.example.fitnessx.feature.auth.presentation.state.AuthUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginWithEmailUseCase: LoginWithEmailUseCase,
    private val loginWithGoogleUseCase: LoginWithGoogleUseCase,
    private val registerWithEmailUseCase: RegisterWithEmailUseCase,
    private val validateAuthInputUseCase: ValidateAuthInputUseCase

) : ViewModel() {
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState

    private val _event = Channel<AuthEvent>()
    val event = _event.receiveAsFlow()


    fun onFirstNameChange(firstName: String) {
        _uiState.update { it.copy(firstName = firstName, firstNameError = null) }
    }

    fun onLastNameChange(lastName: String) {
        _uiState.update { it.copy(lastName = lastName, lastNameError = null) }
    }

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email, emailError = null) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password, passwordError = null) }
    }

    fun onAccept(hasAccepted: Boolean) {
        _uiState.update { it.copy(hasAccepted = hasAccepted, hasAcceptedError = !hasAccepted) }
    }

    fun onGoogleSignInFailure(error: AuthError) {
        _uiState.update {
            when (error) {
                is AuthError.GoogleSignInCanceled -> it.copy(isLoading = false)
                is AuthError.GoogleSignInConfigurationError -> it.copy(isLoading = false)
                is AuthError.Unknown -> it.copy(
                    isLoading = false, errorMessage = error.originalMessage
                )

                else -> it.copy(
                    isLoading = false, errorMessage = "An unexpected error occurred"
                )
            }
        }
    }

    fun loginWithEmail() {
        val current = _uiState.value

        val emailResult = validateAuthInputUseCase.validateEmail(current.email)
        val passwordResult = validateAuthInputUseCase.validatePassword(current.password)

        if (emailResult is ValidationResult.Error) {
            _uiState.update {
                it.copy(emailError = emailResult.message)
            }
            return
        }

        if (passwordResult is ValidationResult.Error) {
            _uiState.update {
                it.copy(passwordError = passwordResult.message)
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val result = loginWithEmailUseCase(email = current.email, password = current.password)

            result.fold(
                onSuccess = { user ->
                    _uiState.update {
                        it.copy(isLoading = false, isLoggedIn = true, user = user)
                    }

                    _event.send(AuthEvent.NavigateToHome)
                },

                onFailure = { error ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = error.message)
                    }

                })
        }

    }

    fun loginWithGoogle(idToken: String) {

        val idTokenResult = validateAuthInputUseCase.validateIdToken(idToken)

        if (idTokenResult is ValidationResult.Error) {
            _uiState.update {
                it.copy(idTokenError = idTokenResult.message)
            }
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val result = loginWithGoogleUseCase(idToken = idToken)
            result.fold(onSuccess = { result ->
                _uiState.update {
                    it.copy(
                        isLoading = false, user = result.user, isLoggedIn = true
                    )
                }

                when (result.isNewUser) {
                    true -> _event.send(AuthEvent.NavigateToHome)
                    false -> _event.send(AuthEvent.NavigateToSuccessRegistration)
                }


            }, onFailure = { error ->
                _uiState.update { it.copy(isLoading = false, errorMessage = error.message) }
            })
        }

    }

    fun registerWithEmail() {
        val current = _uiState.value

        val firstNameResult = validateAuthInputUseCase.validateFirstName(current.firstName)
        val lastNameResult = validateAuthInputUseCase.validateLastName(current.lastName)
        val emailResult = validateAuthInputUseCase.validateEmail(current.email)
        val passwordResult = validateAuthInputUseCase.validatePassword(current.password)

        val hasFirstNameError = firstNameResult is ValidationResult.Error
        val hasLastNameError = lastNameResult is ValidationResult.Error
        val hasEmailError = emailResult is ValidationResult.Error
        val hasPasswordError = passwordResult is ValidationResult.Error
        val hasAcceptedError = !current.hasAccepted

        if (hasFirstNameError || hasLastNameError || hasEmailError || hasPasswordError || hasAcceptedError) {
            _uiState.update {
                it.copy(
                    firstNameError = (firstNameResult as? ValidationResult.Error)?.message,
                    lastNameError = (lastNameResult as? ValidationResult.Error)?.message,
                    emailError = (emailResult as? ValidationResult.Error)?.message,
                    passwordError = (passwordResult as? ValidationResult.Error)?.message,
                    hasAcceptedError = hasAcceptedError,
                )
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val result = registerWithEmailUseCase(
                firstName = current.firstName,
                lastName = current.lastName,
                email = current.email,
                password = current.password
            )

            result.fold(onSuccess = { user ->
                _uiState.update {
                    it.copy(isLoading = false, isLoggedIn = true, user = user)
                }

                _event.send(AuthEvent.NavigateToSuccessRegistration)


            }, onFailure = { error ->
                if (error is AuthError) {
                    _uiState.update {
                        when (error) {
                            is AuthError.EmailAlreadyInUse -> it.copy(
                                isLoading = false, emailError = "Email is already taken"
                            )

                            is AuthError.WeakPassword -> it.copy(
                                isLoading = false, passwordError = "Password is too weak"
                            )

                            is AuthError.InvalidCredentials -> it.copy(
                                isLoading = false, errorMessage = "Invalid Email or Password"
                            )

                            is AuthError.NetworkUnavailable -> it.copy(
                                isLoading = false, errorMessage = "No connection. Try again later"
                            )

                            is AuthError.Unknown -> it.copy(
                                isLoading = false, errorMessage = error.originalMessage
                            )

                            else -> it.copy(
                                isLoading = false, errorMessage = "An unexpected error occurred"
                            )
                        }
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            isLoading = false, errorMessage = "An unexpected error occurred"
                        )
                    }
                }
            })
        }
    }

}