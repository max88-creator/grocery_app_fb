package com.max_grank.groceryappfb.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.groceryappfb.ui.theme.AppFontFamily
import com.max_grank.groceryappfb.ui.theme.LightGreen
import com.max_grank.groceryappfb.ui.theme.LoginText

@Composable
@Preview(showBackground = true)
fun Otp() {

    var firstValue by remember { mutableStateOf("") }
    var secondValue by remember { mutableStateOf("") }
    var thirdValue by remember { mutableStateOf("") }
    var fourthValue by remember { mutableStateOf("") }
    var fifthValue by remember { mutableStateOf("") }
    var sixthValue by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopForgotPasswordElement(
                title = "Verify Number"
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 17.dp)
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .padding(top = 114.dp)
            ) {
                Text(
                    text = "Verify your number",
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontFamily = AppFontFamily,
                        fontWeight = FontWeight(500)
                    )
                )
            }
            Spacer(modifier = Modifier.height(13.dp))
            Box() {
                Text(
                    text = "Enter your OTP code below",
                    style = TextStyle(
                        color = LoginText,
                        fontSize = 15.sp,
                        fontFamily = AppFontFamily,
                        fontWeight = FontWeight(500)
                    )
                )
            }

            Spacer(modifier = Modifier.height(67.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                TextField(
                    modifier = Modifier
                        .width(55.dp)
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp)),
                    value = firstValue,
                    onValueChange = { input ->
                        val filtered = input.filter { it.isDigit() }
                        firstValue = filtered
                    },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black
                    ),
                    placeholder = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(shape = CircleShape)
                                    .background(Color.Black)

                            )
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//                onKeyboardAction = TODO(),
                )

                TextField(
                    modifier = Modifier
                        .width(55.dp)
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp)),
                    value = secondValue,
                    onValueChange = { input ->
                        val filtered = input.filter { it.isDigit() }
                        secondValue = filtered
                    },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black
                    ),
                    placeholder = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(shape = CircleShape)
                                    .background(Color.Black)

                            )
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//                onKeyboardAction = TODO(),
                )

                TextField(
                    modifier = Modifier
                        .width(55.dp)
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp)),
                    value = thirdValue,
                    onValueChange = { input ->
                        val filtered = input.filter { it.isDigit() }
                        thirdValue = filtered
                    },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black
                    ),
                    placeholder = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(shape = CircleShape)
                                    .background(Color.Black)

                            )
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//                onKeyboardAction = TODO(),
                )

                TextField(
                    modifier = Modifier
                        .width(55.dp)
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp)),
                    value = fourthValue,
                    onValueChange = { input ->
                        val filtered = input.filter { it.isDigit() }
                        fourthValue = filtered
                    },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black
                    ),
                    placeholder = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(shape = CircleShape)
                                    .background(Color.Black)
                            )
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//                onKeyboardAction = TODO(),
                )

                TextField(
                    modifier = Modifier
                        .width(55.dp)
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp)),
                    value = fifthValue,
                    onValueChange = { input ->
                        val filtered = input.filter { it.isDigit() }
                        fifthValue = filtered
                    },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black
                    ),
                    placeholder = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(shape = CircleShape)
                                    .background(Color.Black)

                            )
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//                onKeyboardAction = TODO(),
                )

                TextField(
                    modifier = Modifier
                        .width(55.dp)
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp)),
                    value = sixthValue,
                    onValueChange = { input ->
                        val filtered = input.filter { it.isDigit() }
                        sixthValue = filtered
                    },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black
                    ),
                    placeholder = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(shape = CircleShape)
                                    .background(Color.Black)

                            )
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//                onKeyboardAction = TODO(),
                )
            }
            Spacer(modifier = Modifier.height(13.dp))
            Box(
                modifier = Modifier
                    .width(380.dp)
                    .height(60.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(LightGreen),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Next",
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 15.sp,
                        fontFamily = AppFontFamily,
                        fontWeight = FontWeight(600)
                    )
                )
            }
            Spacer(modifier = Modifier.height(17.dp))
            Text(
                text = "Did’nt receive the code ?",
                style = TextStyle(
                    color = Color.Black,
                    fontSize = 15.sp,
                    fontFamily = AppFontFamily,
                    fontWeight = FontWeight(300)
                )
            )
            Text(
                text = "Resend a new code",
                style = TextStyle(
                    color = Color.Black,
                    fontSize = 15.sp,
                    fontFamily = AppFontFamily,
                    fontWeight = FontWeight(500)
                )
            )
        }
    }
}