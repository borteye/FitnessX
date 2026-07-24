package com.example.fitnessx.feature.auth.presentation.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.fitnessx.R
import com.example.fitnessx.core.ui.component.AppButton
import com.example.fitnessx.core.ui.component.ButtonSize
import com.example.fitnessx.core.ui.component.ButtonVariant
import com.example.fitnessx.core.ui.component.ButtonWidth
import com.example.fitnessx.core.ui.theme.PoppinsFontFamily
import com.example.fitnessx.feature.auth.data.source.remote.googleSignInHelper
import com.example.fitnessx.feature.auth.presentation.component.AuthInput
import com.example.fitnessx.feature.auth.presentation.event.AuthEvent
import com.example.fitnessx.feature.auth.presentation.viewmodel.AuthViewModel
import kotlinx.coroutines.launch

@Composable
fun RegisterScreen_1(
    viewModel: AuthViewModel,
    onNavigateToHome: () -> Unit,
    onNavigateToSuccessRegistration: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val credentialManager = remember { CredentialManager.create(context) }

    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            when (event) {
                AuthEvent.NavigateToHome -> onNavigateToHome()
                AuthEvent.NavigateToSuccessRegistration -> onNavigateToSuccessRegistration()
            }
        }
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .systemBarsPadding()
            .padding(24.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Hey there,", style = TextStyle(
                        fontFamily = PoppinsFontFamily,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.Black
                    )
                )
                Spacer(modifier = Modifier.size(5.dp))
                Text(
                    text = "Create an Account", style = TextStyle(
                        fontFamily = PoppinsFontFamily,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                )
            }
            Spacer(modifier = Modifier.size(38.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                AuthInput(
                    value = state.firstName,
                    onValueChange = viewModel::onFirstNameChange,
                    placeholder = "First name",
                    icon = R.drawable.profile,
                    errorMessage = state.firstNameError
                )
                AuthInput(
                    value = state.lastName,
                    onValueChange = viewModel::onLastNameChange,
                    placeholder = "Last name",
                    icon = R.drawable.profile,
                    errorMessage = state.lastNameError
                )
                AuthInput(
                    value = state.email,
                    onValueChange = viewModel::onEmailChange,
                    placeholder = "Email",
                    icon = R.drawable.message,
                    errorMessage = state.emailError
                )
                AuthInput(
                    value = state.password,
                    onValueChange = viewModel::onPasswordChange,
                    onSend = { viewModel.registerWithEmail() },
                    placeholder = "Password",
                    icon = R.drawable.lock,
                    isPassword = true,
                    errorMessage = state.passwordError
                )

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(
                        modifier = Modifier
                            .size(18.dp)
                            .then(
                                if (state.hasAccepted) {
                                    Modifier.background(
                                        color = colorResource(R.color.gray_one),
                                        shape = RoundedCornerShape(3.5.dp)
                                    )

                                } else Modifier.border(
                                    width = 0.8.dp,
                                    color = if (state.hasAcceptedError) Color.Red else colorResource(
                                        R.color.gray_two
                                    ),
                                    shape = RoundedCornerShape(3.dp),
                                )
                            )
                            .clickable {
                                viewModel.onAccept(!state.hasAccepted)
                            }, contentAlignment = Alignment.Center
                    ) {
                        if (state.hasAccepted) Icon(
                            modifier = Modifier
                                .size(12.dp)
                                .padding(top = 2.dp),
                            painter = painterResource(R.drawable.check),
                            contentDescription = null,
                            tint = Color.White
                        )

                    }
                    Text(
                        style = TextStyle(
                            fontFamily = PoppinsFontFamily,
                            fontSize = 13.sp,
                            color = if (state.hasAcceptedError) Color.Red else colorResource(R.color.gray_two)

                        ), text = buildAnnotatedString {
                            append(text = "By continuing you accept our ")
                            withStyle(
                                style = SpanStyle(textDecoration = TextDecoration.Underline)
                            ) {
                                append("Privacy Policy ")
                            }
                            append(text = "and ")
                            withStyle(
                                style = SpanStyle(textDecoration = TextDecoration.Underline)
                            ) {
                                append("Term of Use")
                            }

                        }

                    )
                }

            }
        }


        Box(
            modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(15.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AppButton(
                    variant = ButtonVariant.PRIMARY,
                    size = ButtonSize.LARGE,
                    width = ButtonWidth.FILL,
                    onClick = { viewModel.registerWithEmail() },
                    label = "Register",
                    isLoading = state.isLoading
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HorizontalDivider(
                        modifier = Modifier.weight(1f), color = colorResource(R.color.gray_three)
                    )
                    Text(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        text = "Or",
                        style = TextStyle(
                            fontFamily = PoppinsFontFamily, color = Color.Black
                        )
                    )
                    HorizontalDivider(
                        modifier = Modifier.weight(1f), color = colorResource(R.color.gray_three)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(30.dp)) {
                    Image(
                        modifier = Modifier
                            .border(
                                width = 0.8.dp,
                                color = colorResource(R.color.gray_three),
                                shape = RoundedCornerShape(size = 14.dp)
                            )
                            .padding(15.dp)
                            .size(20.dp)
                            .clickable {
                                scope.launch {
                                    googleSignInHelper(
                                        context = context,
                                        credentialManager = credentialManager,
                                        onSuccess = { idToken ->
                                            viewModel.loginWithGoogle(idToken)
                                        },
                                        onError = { error ->
                                            viewModel.onGoogleSignInFailure(error)
                                        })
                                }
                            },
                        painter = painterResource(R.drawable.google),
                        contentDescription = null,
                        contentScale = ContentScale.Fit
                    )
                    Image(
                        modifier = Modifier
                            .border(
                                width = 0.8.dp,
                                color = colorResource(R.color.gray_three),
                                shape = RoundedCornerShape(size = 14.dp)
                            )
                            .padding(15.dp)
                            .size(20.dp),
                        painter = painterResource(R.drawable.facebook),
                        contentDescription = null,
                        contentScale = ContentScale.Fit
                    )
                }
                Text(
                    style = TextStyle(
                        fontFamily = PoppinsFontFamily,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    ), text = buildAnnotatedString {
                        append("Already have an account? ")
                        withLink(
                            LinkAnnotation.Clickable(
                                styles = TextLinkStyles(
                                    style = SpanStyle(
                                        brush = Brush.linearGradient(
                                            colors = listOf(
                                                colorResource(R.color.secondary_start),
                                                colorResource(R.color.secondary_end),
                                            )
                                        )
                                    )
                                ), tag = "login", linkInteractionListener = { annotation ->
                                    annotation
                                }),

                            ) {
                            append("Login")
                        }
                    })
            }


        }


    }

}


@Preview(showSystemUi = true)
@Composable
fun RegisterScreen_1Preview() {
//    RegisterScreen_1(viewModel = viewModel)
}