package com.max_grank.groceryappfb.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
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
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.ui.theme.AppFontFamily
import com.max_grank.groceryappfb.ui.theme.LightGreen
import com.max_grank.groceryappfb.ui.theme.LoginText

@Composable
@Preview(showBackground = true)
fun ForgotPassword() {
    var password by remember { mutableStateOf("") }
    Scaffold(
        topBar = {
            TopForgotPasswordElement(
                title = "Password Recovery"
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
                    text = "Forgot Password",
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
                    text = "Lorem ipsum dolor sit amet, consetetur",
                    style = TextStyle(
                        color = LoginText,
                        fontSize = 15.sp,
                        fontFamily = AppFontFamily,
                        fontWeight = FontWeight(500)
                    )
                )
            }
            Box() {
                Text(
                    text = "sadipscing elitr, sed diam nonumy",
                    style = TextStyle(
                        color = LoginText,
                        fontSize = 15.sp,
                        fontFamily = AppFontFamily,
                        fontWeight = FontWeight(500)
                    )
                )
            }
            Spacer(modifier = Modifier.height(44.dp))
            TextField(
                modifier = Modifier
                    .width(380.dp)
                    .height(60.dp)
                    .clip(shape = RoundedCornerShape(5.dp)),
                value = password,
                onValueChange = {
                    password = it
                },
                label = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Spacer(modifier = Modifier.width(28.dp))
                        Image(
                            painter = painterResource(R.drawable.ic_envelope),
                            contentDescription = "envelope",
                            modifier = Modifier
                                .width(23.dp)
                                .height(18.dp)

                        )
                        Spacer(modifier = Modifier.width(21.dp))
                        Text(
                            text = "Email Address",
                            style = TextStyle(
                                color = LoginText,
                                fontSize = 15.sp,
                                fontFamily = AppFontFamily,
                                fontWeight = FontWeight(500)
                            )
                        )
                    }
                },
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    unfocusedTextColor = Color.Black,
                    focusedTextColor = Color.Black,
                    focusedLabelColor = Color.Transparent
                )
            )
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
                    text = "Send link",
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 15.sp,
                        fontFamily = AppFontFamily,
                        fontWeight = FontWeight(600)
                    )
                )
            }
        }
    }
}

@Composable
fun TopForgotPasswordElement(
    title: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(118.dp)
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .padding(top = 68.dp, start = 17.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.back_arrow),
                contentDescription = "arrow",
                modifier = Modifier
                    .width(23.dp)
                    .height(16.dp)
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 63.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                style = TextStyle(
                    fontSize = 18.sp,
                    fontFamily = AppFontFamily,
                    fontWeight = FontWeight(500)
                )
            )
        }
    }
}