package com.max_grank.groceryappfb.screens.delivery

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
fun ShippingMethod() {
    Scaffold(
        topBar = {
            TopForgotPasswordElement(
                title = "Shipping Method"
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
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
                    painter = painterResource(R.drawable.shipping_wizard),
                    contentDescription = "wizard",
                    modifier = Modifier
                        .width(297.dp)
                        .height(61.dp)
                )
            }
            Spacer(modifier = Modifier.height(52.dp))
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 17.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(116.dp)
                        //  .padding(horizontal = 17.dp, vertical = 23.dp)
                        .background(Color.White)
                ) {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 17.dp, vertical = 23.dp)
                    ) {
                        Text(
                            text = "Standard Delivery",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight(600)
                            )
                        )
                    }
                    Box(
                        modifier = Modifier
                            .padding(start = 17.dp, top = 58.dp)
                    ) {
                        Text(
                            text = "Order will be delivered between 3 - 4 business\n" +
                                    "days straights to your doorstep.",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 12.sp,
                                fontWeight = FontWeight(400)
                            )
                        )
                    }
                    Box(
                        modifier = Modifier
                            .padding(start = 322.dp, end = 17.dp, top = 46.dp)
                    ) {
                        Text(
                            color = LightGreen,
                            text = "$3",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight(500)
                            )
                        )
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(116.dp)
                        //  .padding(horizontal = 17.dp, vertical = 23.dp)
                        .background(Color.White)
                ) {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 17.dp, vertical = 23.dp)
                    ) {
                        Text(
                            text = "Next Day Delivery",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight(600)
                            )
                        )
                    }
                    Box(
                        modifier = Modifier
                            .padding(start = 17.dp, top = 58.dp)
                    ) {
                        Text(
                            text = "Order will be delivered between 3 - 4 business\n" +
                                    "days straights to your doorstep.",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 12.sp,
                                fontWeight = FontWeight(400)
                            )
                        )
                    }
                    Box(
                        modifier = Modifier
                            .padding(start = 322.dp, end = 17.dp, top = 46.dp)
                    ) {
                        Text(
                            color = LightGreen,
                            text = "$5",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight(500)
                            )
                        )
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(116.dp)
                        .background(Color.White)
                ) {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 17.dp, vertical = 23.dp)
                    ) {
                        Text(
                            text = "Nominated Delivery",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight(600)
                            )
                        )
                    }
                    Box(
                        modifier = Modifier
                            .padding(start = 17.dp, top = 58.dp)
                    ) {
                        Text(
                            text = "Order will be delivered between 3 - 4 business\n" +
                                    "days straights to your doorstep.",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 12.sp,
                                fontWeight = FontWeight(400)
                            )
                        )
                    }
                    Box(
                        modifier = Modifier
                            .padding(start = 322.dp, end = 17.dp, top = 46.dp)
                    ) {
                        Text(
                            color = LightGreen,
                            text = "$3",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight(500)
                            )
                        )
                    }
                }
                Spacer(modifier = Modifier.height(96.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp))
                        .background(LightGreen)
                        .clickable{

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Next",
                        style = TextStyle(
                            color = Color.White,
                            fontFamily = AppFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight(600)
                        )
                    )
                }
            }

        }
    }
}