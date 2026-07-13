package com.example.fitnessx.core.ui.component

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitnessx.R
import com.example.fitnessx.feature.onboarding.presentation.data.OnboardingPage
import kotlinx.coroutines.launch

@Composable
fun CircularProgressButton(pagerState: PagerState, onFinish: () -> Unit) {
    val progress = (pagerState.currentPage + 1).toFloat() / pagerState.pageCount
    val animatedProgress by animateFloatAsState(targetValue = progress, label = "Progress")

    val gray = colorResource(R.color.gray_two)
    val primary = listOf(
        colorResource(R.color.primary_start),
        colorResource(R.color.primary_end)
    )

    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .systemBarsPadding()
            .padding(horizontal = 30.dp, vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(60.dp)) {
            val stroke = object {
                val primary = 4.dp.toPx()
                val secondary = 0.5.dp.toPx()

            }

            drawArc(
                color = gray,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = stroke.secondary)
            )

            drawArc(
                brush = Brush.linearGradient(primary),
                startAngle = -90f,
                sweepAngle = animatedProgress * 360f,
                useCenter = false,
                style = Stroke(width = stroke.primary, cap = StrokeCap.Round)
            )
        }
        IconButton(
            modifier = Modifier
                .clip(IconButtonDefaults.standardShape)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            colorResource(R.color.primary_start),
                            colorResource(R.color.primary_end)
                        )
                    ),
                )
                .size(50.dp),
            onClick = {
                coroutineScope.launch {
                    if (pagerState.currentPage < OnboardingPage.allPage.size - 1) {
                        pagerState.animateScrollToPage(
                            page = pagerState.currentPage + 1,
                            animationSpec = tween(
                                durationMillis = 300,
                                easing = FastOutSlowInEasing
                            )
                        )
                    }else{
                        onFinish()
                    }
                }
            },
        ) {
            Icon(painter = painterResource(R.drawable.arrow_right), contentDescription = null)
        }
    }

}

@Preview
@Composable
fun RoundedButtonPreview() {
//    RoundedButton(pagerState = )
}