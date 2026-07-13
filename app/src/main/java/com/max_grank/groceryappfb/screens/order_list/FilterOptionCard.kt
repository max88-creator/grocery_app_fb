package com.max_grank.groceryappfb.screens.order_list

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.max_grank.groceryappfb.ui.theme.AppFontFamily
import com.max_grank.groceryappfb.ui.theme.FilledStar
import com.max_grank.groceryappfb.ui.theme.LightGreen
import com.max_grank.groceryappfb.ui.theme.LoginText
import com.max_grank.groceryappfb.ui.theme.RectangleBg
import com.max_grank.groceryappfb.ui.theme.ThinBorder

@Composable
@Preview(showBackground = true)
fun FilterOptionCard() {

    var min by remember { mutableStateOf("") }
    var max by remember { mutableStateOf("") }

    var starsCounter by remember { mutableIntStateOf(0) }

    var firstStar by remember { mutableStateOf(false) }
    var secondStar by remember { mutableStateOf(false) }
    var thirdStar by remember { mutableStateOf(false) }
    var fourthStar by remember { mutableStateOf(false) }
    var fifthStar by remember { mutableStateOf(false) }

    var discountState by remember { mutableStateOf(false) }
    var shippingState by remember { mutableStateOf(false) }
    var sameDayDeliveryState by remember { mutableStateOf(false) }

    var isClicked by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier
            .width(380.dp)
            .height(449.dp)
            .background(Color.White)
    ) {
        Spacer(modifier = Modifier.height(14.dp))
        Column(
            modifier = Modifier
                .padding(horizontal = 17.dp)
        ) {
            Box(
                modifier = Modifier
            ) {
                Text(
                    text = "Price Range",
                    style = TextStyle(
                        fontFamily = AppFontFamily,
                        fontSize = 15.sp,
                        fontWeight = FontWeight(600)
                    )
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                TextField(
                    value = min,
                    onValueChange = {
                        min = it
                    },
                    label = {
                        Text(
                            text = "Min",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 12.sp,
                                fontWeight = FontWeight(500)
                            ),
                            color = LoginText,


                            )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black,
                        focusedLabelColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .width(171.dp)
                        .height(45.dp)
                        .clip(shape = RoundedCornerShape(5.dp))
                )
                Spacer(modifier = Modifier.width(7.dp))
                TextField(
                    value = max,
                    onValueChange = {
                        max = it
                    },
                    label = {
                        Text(
                            text = "Max",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 12.sp,
                                fontWeight = FontWeight(500)
                            ),
                            color = LoginText
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black,
                        focusedLabelColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .width(171.dp)
                        .height(45.dp)
                        .clip(shape = RoundedCornerShape(5.dp))
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(ThinBorder)
        )
        Spacer(modifier = Modifier.height(18.dp))
        Column(
            modifier = Modifier
                .padding(horizontal = 17.dp)
        ) {
            Text(
                text = "Star Rating",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(600)
                )
            )
            Spacer(modifier = Modifier.height(15.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(45.dp)
                    .clip(shape = RoundedCornerShape(5.dp))
                    .background(color = RectangleBg)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            start = 18.dp,
                            end = 18.dp,
                            top = 15.dp
                        ),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_star),
                        contentDescription = "star",
                        modifier = Modifier
                            .size(15.dp)
                            .clickable {
                                firstStar = true
                                secondStar = false
                                thirdStar = false
                                fourthStar = false
                                fifthStar = false
                                starsCounter = 1
                            },
                        tint = if (firstStar) {
                            FilledStar
                        } else {
                            Color.Gray
                        }
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Icon(
                        painter = painterResource(R.drawable.ic_star),
                        contentDescription = "star",
                        modifier = Modifier
                            .size(15.dp)
                            .clickable {
                                firstStar = true
                                secondStar = true
                                thirdStar = false
                                fourthStar = false
                                fifthStar = false
                                starsCounter = 2
                            },
                        tint = if (secondStar) {
                            FilledStar
                        } else {
                            Color.Gray
                        }
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Icon(
                        painter = painterResource(R.drawable.ic_star),
                        contentDescription = "star",
                        modifier = Modifier
                            .size(15.dp)
                            .clickable {
                                firstStar = true
                                secondStar = true
                                thirdStar = true
                                fourthStar = false
                                fifthStar = false
                                starsCounter = 3
                            },
                        tint = if (thirdStar) {
                            FilledStar
                        } else {
                            Color.Gray
                        }
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Icon(
                        painter = painterResource(R.drawable.ic_star),
                        contentDescription = "star",
                        modifier = Modifier
                            .size(15.dp)
                            .clickable {
                                firstStar = true
                                secondStar = true
                                thirdStar = true
                                fourthStar = true
                                fifthStar = false
                                starsCounter = 4
                            },
                        tint = if (fourthStar) {
                            FilledStar
                        } else {
                            Color.Gray
                        }
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Icon(
                        painter = painterResource(R.drawable.ic_star),
                        contentDescription = "star",
                        modifier = Modifier
                            .size(15.dp)
                            .clickable {
                                firstStar = true
                                secondStar = true
                                thirdStar = true
                                fourthStar = true
                                fifthStar = true
                                starsCounter = 5
                            },
                        tint = if (fifthStar) {
                            FilledStar
                        } else {
                            Color.Gray
                        }
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = "$starsCounter stars",
                        style = TextStyle(
                            fontFamily = AppFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight(500)
                        ),
                        color = LoginText
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(28.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(ThinBorder)
        )
        Box(
            modifier = Modifier
                .padding(start = 17.dp, top = 18.dp)
        ) {
            Text(
                text = "Others",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(600)
                )
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = 17.dp, end = 17.dp, top = 19.dp
                )
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_discount),
                contentDescription = "discount",
                modifier = Modifier
                    .size(14.dp)
            )
            Spacer(modifier = Modifier.width(32.dp))
            Text(
                modifier = Modifier
                    .weight(1f),
                text = "Discount",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 12.sp,
                    fontWeight = FontWeight(500)
                ),
                color = LoginText
            )
            Icon(
                painter = painterResource(R.drawable.rounded_check),
                contentDescription = "rounded_check",
                modifier = Modifier
                    .size(16.dp)
                    .clickable {
                        discountState = !discountState
                    },
                tint = if (discountState) {
                    LightGreen
                } else {
                    LoginText
                }
            )
        }
        Spacer(modifier = Modifier.height(13.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(ThinBorder)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 17.dp, end = 17.dp, top = 12.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.truck_icon),
                contentDescription = "truck_icon",
                modifier = Modifier
                    .size(20.dp)
            )
            Spacer(modifier = Modifier.width(26.dp))
            Text(
                modifier = Modifier
                    .weight(1f),
                text = "Free shipping",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 12.sp,
                    fontWeight = FontWeight(500)
                ),
                color = LoginText
            )
            Icon(
                painter = painterResource(R.drawable.rounded_check),
                contentDescription = "rounded_check",
                modifier = Modifier
                    .size(16.dp)
                    .clickable {
                        shippingState = !shippingState
                    },
                tint = if (shippingState) {
                    LightGreen
                } else {
                    LoginText
                }
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(ThinBorder)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(ThinBorder)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 17.dp, end = 17.dp, top = 14.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_paper_box),
                contentDescription = "ic_paper_box",
                modifier = Modifier
                    .width(17.dp)
                    .height(13.dp)
            )
            Spacer(modifier = Modifier.width(26.dp))
            Text(
                modifier = Modifier
                    .weight(1f),
                text = "Same day delivery",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 12.sp,
                    fontWeight = FontWeight(500)
                ),
                color = LoginText
            )
            Icon(
                painter = painterResource(R.drawable.rounded_check),
                contentDescription = "rounded_check",
                modifier = Modifier
                    .size(16.dp)
                    .clickable {
                        sameDayDeliveryState = !sameDayDeliveryState
                    },
                tint = if (sameDayDeliveryState) {
                    LightGreen
                } else {
                    LoginText
                }
            )
        }
    }
}

private fun stars(
    star: Int
) {

}
