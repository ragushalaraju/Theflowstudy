package com.study.flowstudy.signup

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.study.flowstudy.R

@Composable
fun SignupScreen(navController: NavController) {
    MaterialTheme {
        Surface (
            modifier = Modifier
                .padding(WindowInsets.systemBars.asPaddingValues()),
        ) {
            Box(
                modifier = Modifier,
            ) {
                SignupUI(navController)
            }

        }
    }
}

//@Preview(showSystemUi = true)

@Composable
fun SignupUI(navController: NavController) {

    val context = LocalContext.current
    val iconTint = Color(ContextCompat.getColor(context, R.color.para_color))

    val phoneNumber = remember { mutableStateOf("") }
    val userName = remember { mutableStateOf("") }

    val selectedType = remember { mutableStateOf("Student") }
    var isVisible by remember { mutableStateOf(false) }

    val maxChar = 30
    val regex = Regex("^[a-zA-Z ]*$")

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.background))
            .verticalScroll(rememberScrollState())
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

    ) {

        appLogo()

        Text(
            "Let’s Sign In.!",
            modifier = Modifier.padding(top = 30.dp),
            fontSize = 22.sp,
            color = colorResource(id = R.color.text_color),
            fontFamily = FontFamily(Font(R.font.font_medium))

        )

        Text(
            "Login to Your Account to Continue your Courses",
            modifier = Modifier.padding(top = 5.dp),
            fontSize = 14.sp,
            color = colorResource(id = R.color.para_color),
            fontFamily = FontFamily(Font(R.font.font_regular))
            )

        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, start = 15.dp, end = 15.dp),

        ){

            TextField(
                value = userName.value,
                onValueChange = { newValue ->
                    if (
                        newValue.length <= maxChar &&
                        regex.matches(newValue) &&
                        !(newValue.startsWith(" "))
                    ) {
                        userName.value = newValue
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                shape = RoundedCornerShape(20.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                singleLine = true,
                placeholder = {
                    Text(
                        "Enter your name",
                        fontFamily = FontFamily(Font(R.font.font_regular)),
                        color = colorResource(id = R.color.para_color),
                        fontSize = 18.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_person_24),
                        contentDescription = "Start icon",
                        tint = iconTint
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = colorResource(id = R.color.black),
                    unfocusedTextColor = colorResource(id = R.color.black),
                    cursorColor = colorResource(id = R.color.black),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            TextField(
                value = phoneNumber.value,
                onValueChange = { newValue ->
                    val isDigitsOnly = newValue.all { it.isDigit() }
                    val isValidLength = newValue.length <= 10
                    val startsWithValidDigit = newValue.isEmpty() || newValue.first() in listOf('6', '7', '8', '9')

                    if (isDigitsOnly && isValidLength && startsWithValidDigit) {
                        phoneNumber.value = newValue
                    }
                },
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = colorResource(id = R.color.black),
                    unfocusedTextColor = colorResource(id = R.color.black),
                    cursorColor = colorResource(id = R.color.black),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
                    .padding(top = 10.dp),
                shape = RoundedCornerShape(20.dp),
                placeholder = {
                    Text(
                        "Enter your phone number",
                        fontFamily = FontFamily(Font(R.font.font_regular)),
                        color = colorResource(id = R.color.para_color),
                        fontSize = 18.sp
                    )
                },

                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_call_24),
                        contentDescription = "Start icon",
                        tint = iconTint
                    )
                }
            )

            Text(
                "I am a",
                modifier = Modifier.padding(top = 15.dp),
                fontSize = 18.sp,
                color = colorResource(id = R.color.text_color),
                fontFamily = FontFamily(Font(R.font.font_medium))
            )

            Row(
                modifier = Modifier.padding(top = 20.dp).fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                UserType(
                    isSelected = selectedType.value == "Student",
                    onSelect = {
                        selectedType.value = "Student"
                        isVisible = false
                               },
                    modifier = Modifier.weight(1f).padding(end = 5.dp),
                    painterResource(R.drawable.outline_school_24),
                    "Student",
                    iconTint
                )

                UserType(
                    isSelected = selectedType.value == "Teacher",
                    onSelect = { selectedType.value = "Teacher"
                               isVisible = true
                               },
                    modifier = Modifier.weight(1f).padding(start = 5.dp),
                    painterResource(R.drawable.outline_person_24),
                    "Teacher",
                    iconTint
                )

            }

            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                horizontalArrangement = Arrangement.End)
            {

                if (isVisible) {
                    Text(
                        "Select teaching subjects",
                        fontSize = 18.sp,
                        color = colorResource(id = R.color.para_color),
                        fontFamily = FontFamily(Font(R.font.font_medium))
                    )
                }


            }

            Box(
                modifier = Modifier
                    .padding(top = 40.dp)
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
                        if (userName.value.isNotEmpty() && phoneNumber.value.isNotEmpty()) {
                            //Toast.makeText(context, selectedType.value + phoneNumber.value + userName.value, Toast.LENGTH_SHORT).show()
                            Toast.makeText(context, "Sign Up Successfully", Toast.LENGTH_SHORT).show()
                            navController.navigate("login_screen")
                        }else{
                            Toast.makeText(context, "Please fill all the fields", Toast.LENGTH_SHORT).show()
                        }
                    }
            ) {

                Text(
                    "Sign Up",
                    modifier = Modifier.align(Alignment.Center),
                    fontSize = 20.sp,
                    color = Color.White,
                    fontFamily = FontFamily(Font(R.font.font_medium))
                )

            }
        }
    }
}

@Composable
fun appLogo() {

    Box(
        modifier = Modifier
            .padding(top = 20.dp)
            .clip(RoundedCornerShape(90.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        colorResource(id = R.color.app_color),
                        colorResource(id = R.color.gradiant_color)
                    )
                )
            )
            .height(80.dp)
            .width(80.dp),
    ) {
        Icon(
            painter = painterResource(id = R.drawable.outline_school_24),
            contentDescription = "",
            tint = Color.White,
            modifier = Modifier
                .align(Alignment.Center)
                .height(40.dp)
                .width(40.dp)
        )
    }
}

@Composable
fun UserType(
    isSelected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier,
    painterResource: Painter,
    type: String,
    iconTint: Color
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
            .background(
                color = Color.White,
                shape = RoundedCornerShape(20.dp)
            )
            .clickable { onSelect() },
    ) {
        Row (
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isSelected,
                onClick = { onSelect() },
                colors = RadioButtonDefaults.colors(
                    selectedColor = colorResource(id = R.color.app_color),
                    unselectedColor = colorResource(id = R.color.gradiant_color),

                )
            )

            Icon(
                painter = painterResource,
                contentDescription = "",
                tint = iconTint
            )

            Text(
                type,
                modifier = Modifier.padding(start = 5.dp),
                fontSize = 16.sp,
                color = colorResource(id = R.color.text_color),
                fontFamily = FontFamily(Font(R.font.font_regular))
            )

        }
    }
}
