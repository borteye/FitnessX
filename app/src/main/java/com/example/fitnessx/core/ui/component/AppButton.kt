package com.example.fitnessx.core.ui.component


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitnessx.R
import com.example.fitnessx.core.ui.theme.PoppinsFontFamily


enum class ButtonVariant {
    PRIMARY,
    SECONDARY,
    WHITE
}

enum class IconPosition {
    LEFT,
    RIGHT
}

enum class ButtonSize {
    LARGE,
    MEDIUM,
    SMALL
}

sealed interface ButtonWidth {
    data object FILL : ButtonWidth
    data object WRAP_CONTENT : ButtonWidth
    data class FIXED(val width: Dp) : ButtonWidth
}

data class ButtonDimensions(
    val height: Dp,
    val horizontalPadding: Dp,
    val iconSize: Dp,
    val fontSize: TextUnit,
    val fontWeight: FontWeight
)

@Composable
fun AppButton(
    variant: ButtonVariant = ButtonVariant.SECONDARY,
    icon: Int? = null,
    iconPosition: IconPosition? = IconPosition.LEFT,
    size: ButtonSize = ButtonSize.LARGE,
    width: ButtonWidth = ButtonWidth.FILL,
    onClick: () -> Unit,
    label: String,
    isLoading: Boolean = false
) {
    val containerBrush = when (variant) {
        ButtonVariant.PRIMARY -> Brush.linearGradient(
            colors = listOf(
                colorResource(R.color.primary_start),
                colorResource(R.color.primary_end),
            )
        )

        ButtonVariant.SECONDARY -> Brush.linearGradient(
            colors = listOf(
                colorResource(R.color.secondary_start),
                colorResource(R.color.secondary_end),
            )
        )

        ButtonVariant.WHITE -> Brush.linearGradient(
            colors = listOf(
                Color.White,
                Color.White
            )
        )
    }

    val textBrush = when (variant) {
        ButtonVariant.WHITE -> Brush.linearGradient(
            colors = listOf(
                colorResource(R.color.primary_start),
                colorResource(R.color.primary_end),
            )
        )

        else -> Brush.linearGradient(
            colors = listOf(
                Color.White,
                Color.White
            )
        )
    }

    val dimensions: ButtonDimensions = when (size) {
        ButtonSize.LARGE -> ButtonDimensions(
            height = 60.dp,
            horizontalPadding = 20.dp,
            iconSize = 20.dp,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        ButtonSize.MEDIUM -> ButtonDimensions(
            height = 40.dp,
            horizontalPadding = 20.dp,
            iconSize = 20.dp,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )

        ButtonSize.SMALL -> ButtonDimensions(
            height = 35.dp,
            horizontalPadding = 20.dp,
            iconSize = 20.dp,
            fontSize = 10.sp,
            fontWeight = FontWeight.Normal
        )
    }

    val modifier = when (width) {
        ButtonWidth.FILL -> Modifier.fillMaxWidth()
        ButtonWidth.WRAP_CONTENT -> Modifier.wrapContentWidth()
        is ButtonWidth.FIXED -> Modifier.width(width.width)
    }

    Button(
        modifier = modifier
            .navigationBarsPadding()
            .height(dimensions.height),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        contentPadding = PaddingValues(0.dp),

        onClick = { onClick() }
    ) {
        Box(
            modifier = modifier
                .fillMaxHeight()
                .background(
                    brush = containerBrush as Brush,
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(horizontal = dimensions.horizontalPadding),

            contentAlignment = Alignment.Center
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                if (icon != null && iconPosition == IconPosition.LEFT) {
                    Icon(
                        painter = painterResource(icon),
                        contentDescription = null
                    )
                }

                if (isLoading) {
                    LoadingIndicator(bubbleSize = 7.5.dp)

                } else {
                    Text(
                        text = label,
                        style = TextStyle(
                            fontSize = dimensions.fontSize,
                            fontFamily = PoppinsFontFamily,
                            fontWeight = dimensions.fontWeight,
                            brush = textBrush

                        )
                    )
                }

                if (icon != null && iconPosition == IconPosition.RIGHT) {
                    Icon(
                        painter = painterResource(icon),
                        contentDescription = null
                    )
                }
            }

        }


    }
}

@Preview
@Composable
fun AppButtonPreview() {
    AppButton(
        variant = ButtonVariant.PRIMARY,
        size = ButtonSize.LARGE,
        onClick = {},
        width = ButtonWidth.FILL,
        label = "Get Started"
    )
}