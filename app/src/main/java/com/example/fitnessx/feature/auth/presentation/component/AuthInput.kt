package com.example.fitnessx.feature.auth.presentation.component

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitnessx.R
import com.example.fitnessx.core.ui.theme.PoppinsFontFamily

@Composable
fun AuthInput(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    errorMessage: String? = null,
    isPassword: Boolean? = false,
    onSend: () -> Unit = {},
    icon: Int
) {
    var isFocused by remember { mutableStateOf(false) }
    var isPasswordVisible by remember { mutableStateOf(false) }

    val gradientBorder = Brush.horizontalGradient(
        colors = listOf(
            colorResource(R.color.primary_start), colorResource(R.color.primary_end)
        )
    )

    Column {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .onFocusChanged { focusState ->
                    isFocused = focusState.isFocused
                }
                .then(
                    when {

                        errorMessage != null -> Modifier.border(
                            width = 1.5.dp,
                            shape = RoundedCornerShape(size = 14.dp),
                            color = Color.Red
                        )

                        isFocused -> Modifier.border(
                            width = 2.dp,
                            brush = gradientBorder,
                            shape = RoundedCornerShape(size = 14.dp)
                        )

                        else -> Modifier
                    }
                ),
            textStyle = TextStyle(
                fontSize = 16.sp, color = colorResource(R.color.gray_two)
            ),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color.Gray.copy(alpha = 0.1f),
                focusedContainerColor = Color.Gray.copy(alpha = 0.1f),
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                disabledBorderColor = Color.Transparent,
                errorBorderColor = Color.Transparent
            ),
            shape = RoundedCornerShape(size = 14.dp),
            leadingIcon = {
                Icon(
                    modifier = Modifier.size(22.dp),
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = colorResource(R.color.gray_one)
                )
            },
            trailingIcon = {
                if (isPassword == true) Icon(
                    modifier = Modifier
                        .size(22.dp)
                        .clickable {
                            isPasswordVisible = !isPasswordVisible
                        },
                    painter = painterResource(id = if (isPasswordVisible) R.drawable.hide else R.drawable.show),
                    contentDescription = null,
                    tint = colorResource(R.color.gray_one),

                    )
            },
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    text = placeholder, style = TextStyle(
                        fontSize = 15.sp,
                        fontFamily = PoppinsFontFamily,
                        color = colorResource(R.color.gray_two)
                    )
                )
            },
            isError = errorMessage != null,
            visualTransformation = if (isPassword == true && isPasswordVisible) PasswordVisualTransformation() else VisualTransformation.None,
            singleLine = true,
            keyboardActions = KeyboardActions(
                onSend = { onSend() })

        )
        Spacer(modifier = Modifier.size(5.dp))
        if (errorMessage != null) {
            Text(
                text = errorMessage, style = TextStyle(
                    fontFamily = PoppinsFontFamily, color = Color.Red, fontSize = 13.sp
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AuthInputPreview() {
    AuthInput(
        value = "",
        onValueChange = {},
        onSend = {},
        placeholder = "First Name",
        icon = R.drawable.lock,
        isPassword = true
    )
}