package com.example.fitnessx.feature.onboarding.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitnessx.R
import com.example.fitnessx.core.ui.component.AppButton
import com.example.fitnessx.core.ui.component.ButtonSize
import com.example.fitnessx.core.ui.component.ButtonVariant
import com.example.fitnessx.core.ui.component.ButtonWidth
import com.example.fitnessx.core.ui.theme.PoppinsFontFamily

@Composable
fun WelcomeScreen(onGetStarted: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        colorResource(R.color.primary_start),
                        colorResource(R.color.primary_end)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column {
            Text(text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 36.sp,
                        color = Color.Black
                    )
                ) {
                    append(text = "Fitness")

                    withStyle(
                        style = SpanStyle(
                            color = Color.White
                        )
                    ) {
                        append(text = "X")
                    }

                }


            })
            Text(
                text = "Everybody Can Train", style = TextStyle(
                    fontFamily = PoppinsFontFamily,
                    fontSize = 18.sp,
                    color = colorResource(R.color.gray_one)
                )
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(24.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            AppButton(
                variant = ButtonVariant.WHITE,
                size = ButtonSize.LARGE,
                width = ButtonWidth.FILL,
                onClick = { onGetStarted() },
                label = "Get Started"
            )
        }

    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen(onGetStarted = {})
}