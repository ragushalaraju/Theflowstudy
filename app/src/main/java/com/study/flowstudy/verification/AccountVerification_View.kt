package com.study.flowstudy.verification

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.study.flowstudy.R
import com.study.flowstudy.signup.appLogo

@Composable
fun AccountVerificationScreen () {

    MaterialTheme {

        Surface (
            modifier = Modifier.fillMaxSize().padding(WindowInsets.systemBars.asPaddingValues())
        ) {
            Box(
                modifier = Modifier
            ) {
                verify()
            }
        }
    }

}
@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun verify() {

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.background))
            .verticalScroll(rememberScrollState())
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        appLogo()

        Text(
            "Verify your phone",
            modifier = Modifier.padding(top = 20.dp),
            fontSize = 24.sp,
            color = colorResource(R.color.text_color),
            fontFamily = FontFamily(Font(R.font.font_medium))
        )

        Text(
            "Enter the 4-digit code sent to your phone number",
            modifier = Modifier.padding(top = 20.dp),
            color = colorResource(R.color.para_color),
            fontSize = 18.sp,
            fontFamily = FontFamily(Font(R.font.font_regular))
        )

        Row (
            modifier = Modifier.padding(top = 30.dp)
        ) {
            OTP_Box()

            OTP_Box()

            OTP_Box()

            OTP_Box()
        }

        Box(
            modifier = Modifier
                .padding(top = 40.dp, start = 40.dp, end = 40.dp)
                .fillMaxWidth()
                .height(50.dp)
                .clip(RoundedCornerShape(90.dp))
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            colorResource(id = R.color.app_color),
                            colorResource(id = R.color.gradiant_color)
                        )
                    )
                )
                .clickable {

                }
        ) {

            Text(
                "Verify OTP",
                modifier = Modifier.align(Alignment.Center),
                fontSize = 20.sp,
                color = Color.White,
                fontFamily = FontFamily(Font(R.font.font_medium))
            )

        }

        Text(
            "Didn't receive the code?",
            modifier = Modifier.padding(top = 20.dp),
            color = colorResource(R.color.para_color),
            fontSize = 18.sp,
            fontFamily = FontFamily(Font(R.font.font_regular))
        )

        Text(
            "Resend OTP",
            modifier = Modifier.padding(top = 15.dp),
            color = colorResource(R.color.app_color),
            fontSize = 18.sp,
            fontFamily = FontFamily(Font(R.font.font_medium))
        )

        Row(
            modifier = Modifier
                .padding(top = 20.dp)
                .clickable { /* handle back action */ },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = colorResource(R.color.para_color),
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Back to Sign Up",
                color = colorResource(R.color.para_color),
                fontSize = 18.sp,
                fontFamily = FontFamily(Font(R.font.font_regular))
            )
        }

    }

}

@Composable
fun OTP_Box() {

    TextField(
        value = "",
        onValueChange = {

        },
        modifier = Modifier
            .padding(start = 15.dp)
            .height(40.dp)
            .width(40.dp),
        colors = TextFieldDefaults.colors(
            disabledContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            cursorColor = colorResource(id = R.color.black),
        ),
        shape = RoundedCornerShape(8.dp),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
    )
}
