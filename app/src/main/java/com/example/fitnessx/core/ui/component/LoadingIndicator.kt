package com.example.fitnessx.core.ui.component

import androidx.compose.animation.core.StartOffset
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun LoadingIndicator(
    modifier: Modifier = Modifier,
    bubbleSize: Dp = 10.dp,
    spacing: Dp = 6.dp,
    brush: Brush = Brush.horizontalGradient(
        listOf(
            Color.White,
            Color.White
        )
    )
) {

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(spacing),
        verticalAlignment = Alignment.CenterVertically
    ) {

        repeat(3) { index ->

            val transition = rememberInfiniteTransition(
                label = "Bubble$index"
            )

            val scale by transition.animateFloat(
                initialValue = 0.8f, targetValue = 1.2f, animationSpec = infiniteRepeatable(
                    animation = keyframes {
                        durationMillis = 900

                        0.8f at 0
                        1.2f at 250
                        0.8f at 500
                        0.8f at 900
                    }, initialStartOffset = StartOffset(index * 150)
                ), label = "Scale"
            )

            val offsetY by transition.animateFloat(
                initialValue = 4f, targetValue = -4f, animationSpec = infiniteRepeatable(
                    animation = keyframes {
                        durationMillis = 900

                        4f at 0
                        -4f at 250
                        4f at 500
                        4f at 900
                    }, initialStartOffset = StartOffset(index * 150)
                ), label = "Offset"
            )

            val alpha by transition.animateFloat(
                initialValue = 0.5f, targetValue = 1f, animationSpec = infiniteRepeatable(
                    animation = keyframes {
                        durationMillis = 900

                        0.5f at 0
                        1f at 250
                        0.5f at 500
                        0.5f at 900
                    }, initialStartOffset = StartOffset(index * 150)
                ), label = "Alpha"
            )

            Box(
                modifier = Modifier
                    .offset(y = offsetY.dp)
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        this.alpha = alpha
                    }
                    .size(bubbleSize)
                    .background(
                        brush = brush, shape = CircleShape
                    ))
        }
    }
}