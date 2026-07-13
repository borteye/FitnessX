package com.example.fitnessx.feature.onboarding.presentation.data

import androidx.annotation.DrawableRes
import com.example.fitnessx.R

sealed class OnboardingPage(
    val title: String,
    val description: String,
    @param:DrawableRes val image: Int
) {

    data object FirstScreen : OnboardingPage(
        title = "Track Your Goal",
        description = "Don't worry if you have trouble determining\nyour goals, We can help you determine your\ngoals and track your goals",
        image = R.drawable.onboarding_1
    )

    data object SecondScreen : OnboardingPage(
        title = "Get Burn",
        description = "Let’s keep burning, to achieve yours goals, it\nhurts only temporarily, if you give up now\nyou will be in pain forever",
        image = R.drawable.onboarding_2
    )

    data object ThirdScreen : OnboardingPage(
        title = "Eat Well",
        description = "Let's start a healthy lifestyle with us, we can\ndetermine your diet every day. healthy\neating is fun",
        image = R.drawable.onboarding_3
    )

    data object FourthScreen : OnboardingPage(
        title = "Improve Sleep\nQuality",
        description = "Improve the quality of your sleep with us,\ngood quality sleep can bring a good mood\nin the morning",
        image = R.drawable.onboarding_4
    )

    companion object {
        val allPage = listOf(FirstScreen, SecondScreen, ThirdScreen, FourthScreen)
    }

}