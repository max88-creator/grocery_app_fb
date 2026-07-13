package com.max_grank.groceryappfb.screens.payment

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.screens.auth.TopForgotPasswordElement
import com.max_grank.groceryappfb.ui.theme.AppFontFamily
import com.max_grank.groceryappfb.ui.theme.LightGreen
import com.max_grank.groceryappfb.ui.theme.LoginText

@Composable
@Preview(showBackground = true)
fun PaymentMethod() {

    val scrolState = rememberScrollState()
    var nameOfCard by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var monthYear by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }
    var isChecked by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopForgotPasswordElement(
                title = "Payment Method"
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    state = scrolState
                )
                .padding(paddingValues)
                .background(LoginText.copy(alpha = 0.2f))
        ) {
            Spacer(modifier = Modifier.height(22.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.wizard),
                    contentDescription = "wizard",
                    modifier = Modifier
                        .width(297.dp)
                        .height(61.dp)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .padding(start = 17.dp)
                        .width(112.dp)
                        .height(102.dp)
                        .clip(shape = RoundedCornerShape(5.dp))
                        .background(Color.White)
                        .clickable {

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.paypal_group),
                        contentDescription = "paypal group",
                        modifier = Modifier
                            .width(36.dp)
                            .height(54.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .padding(start = 140.dp)
                        .width(112.dp)
                        .height(102.dp)
                        .clip(shape = RoundedCornerShape(5.dp))
                        .background(Color.White)
                        .clickable {

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.credit_cart_icon),
                        contentDescription = "paypal group",
                        modifier = Modifier
                            .width(62.dp)
                            .height(55.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .padding(start = 263.dp)
                        .width(112.dp)
                        .height(102.dp)
                        .clip(shape = RoundedCornerShape(5.dp))
                        .background(Color.White)
                        .clickable {

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.apple_group),
                        contentDescription = "apple group",
                        modifier = Modifier
                            .width(54.dp)
                            .height(58.dp)
                    )
                }
            }
            Column(
                modifier = Modifier
                    .padding(horizontal = 17.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(18.dp))
                Image(
                    painter = painterResource(R.drawable.master_card_im),
                    contentDescription = "master_card_im",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(189.dp)
                )
                Spacer(modifier = Modifier.height(18.dp))
                TextField(
                    value = nameOfCard,
                    onValueChange = {
                        nameOfCard = it
                    },
                    label = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_card),
                                contentDescription = "card",
                                modifier = Modifier
                                    .size(24.dp),
                                tint = LoginText
                            )
                            Spacer(modifier = Modifier.width(21.dp))
                            Text(
                                text = "Name on the card",
                                style = TextStyle(
                                    color = LoginText,
                                    fontFamily = AppFontFamily,
                                    fontSize = 15.sp,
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
                        focusedLabelColor = Color.Transparent,
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp)),

                    )
                Spacer(modifier = Modifier.height(5.dp))
                TextField(
                    value = cardNumber,
                    onValueChange = {
                        cardNumber = it
                    },
                    label = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.person_ic),
                                contentDescription = "persson",
                                modifier = Modifier
                                    .size(24.dp),
                                tint = LoginText
                            )
                            Spacer(modifier = Modifier.width(21.dp))
                            Text(
                                text = "Card number",
                                style = TextStyle(
                                    color = LoginText,
                                    fontFamily = AppFontFamily,
                                    fontSize = 15.sp,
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
                        focusedLabelColor = Color.Transparent,
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp)),

                    )
                Spacer(modifier = Modifier.height(5.dp))
            }
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .padding(start = 17.dp)
                ) {
                    TextField(
                        value = monthYear,
                        onValueChange = {
                            monthYear = it
                        },
                        label = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_calendar),
                                    contentDescription = "calendar",
                                    modifier = Modifier
                                        .size(24.dp),
                                    tint = LoginText
                                )
                                Spacer(modifier = Modifier.width(22.dp))
                                Text(
                                    text = "Month / Year",
                                    style = TextStyle(
                                        color = LoginText,
                                        fontFamily = AppFontFamily,
                                        fontSize = 15.sp,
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
                            focusedLabelColor = Color.Transparent,
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White
                        ),
                        modifier = Modifier
                            .width(175.dp)
                            .height(60.dp)
                            .clip(shape = RoundedCornerShape(5.dp)),

                        )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                    modifier = Modifier

                ) {
                    TextField(
                        value = cvv,
                        onValueChange = {
                            cvv = it
                        },
                        label = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.door_look),
                                    contentDescription = "door lock",
                                    modifier = Modifier
                                        .width(17.dp)
                                        .height(23.dp),
                                    tint = LoginText
                                )
                                Spacer(modifier = Modifier.width(22.dp))
                                Text(
                                    text = "CVV",
                                    style = TextStyle(
                                        color = LoginText,
                                        fontFamily = AppFontFamily,
                                        fontSize = 15.sp,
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
                            focusedLabelColor = Color.Transparent,
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White
                        ),
                        modifier = Modifier
                            .width(175.dp)
                            .height(60.dp)
                            .clip(shape = RoundedCornerShape(5.dp)),
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 34.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Switch(
                    checked = isChecked,
                    onCheckedChange = {
                        isChecked = !isChecked
                    },
                    modifier = Modifier
                        .graphicsLayer(scaleX = 0.7f, scaleY = 0.7f),
                    thumbContent = {
                        Box(
                            modifier = Modifier
                                .size(25.dp)
                                .clip(shape = CircleShape)
                                .background(Color.White)
                        )

                    },
                    enabled = nameOfCard.isNotBlank() &&
                            cardNumber.isNotBlank() &&
                            monthYear.isNotBlank() &&
                            cvv.isNotBlank(),
                    colors = SwitchDefaults.colors(
                        checkedTrackColor = LightGreen,
                        uncheckedTrackColor = Color.Red
                    ),
//                interactionSource = TODO()
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    color = if (
                        nameOfCard.isNotBlank() &&
                        cardNumber.isNotBlank() &&
                        monthYear.isNotBlank() &&
                        cvv.isNotBlank()
                    ) {
                        Color.Black
                    } else {
                        LoginText.copy(alpha = 0.1f)
                    },
                    text = "Save this card",
                    style = TextStyle(
                        fontFamily = AppFontFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight(500)
                    )
                )
            }
            Spacer(modifier = Modifier.height(17.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .padding(horizontal = 17.dp)
                    .clip(shape = RoundedCornerShape(5.dp))
                    .background(LightGreen)
                    .clickable{

                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Make a  payment",
                    style = TextStyle(
                        color = Color.White,
                        fontFamily = AppFontFamily,
                        fontSize = 15.sp,
                        fontWeight = FontWeight(600)
                    )
                )
            }
            Spacer(modifier = Modifier.height(36.dp))
        }
    }
}