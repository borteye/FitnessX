package com.example.fitnessx.feature.onboarding.presentation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.fitnessx.core.ui.component.CircularProgressButton
import com.example.fitnessx.feature.onboarding.presentation.component.OnboardingGraphUI
import com.example.fitnessx.feature.onboarding.presentation.data.OnboardingPage

@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomEnd) {
        val pagerState = rememberPagerState(pageCount = { OnboardingPage.allPage.size })

        HorizontalPager(state = pagerState, beyondViewportPageCount = 1) { page ->
            OnboardingGraphUI(onboardingPage = OnboardingPage.allPage[page])
        }
        CircularProgressButton(pagerState = pagerState, onFinish = onFinish)

    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OnboardingScreenPreview() {
    OnboardingScreen(onFinish = {})
}