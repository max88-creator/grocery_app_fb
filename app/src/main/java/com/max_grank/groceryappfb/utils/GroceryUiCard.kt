package com.max_grank.groceryappfb.utils

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
fun GroceryUiCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .padding(top = 14.dp, start = 15.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.grocery_broccoly),
                contentDescription = "grocery_broccoli",
                modifier = Modifier
                    .width(64.dp)
                    .height(72.dp)
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 22.dp, start = 101.dp)
        ) {
            Text(
                text = "$2.22 x 4",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 12.sp,
                    lineHeight = 12.sp,
                    fontWeight = FontWeight(500)
                ),
                color = LightGreen
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 39.dp, start = 101.dp)
        ) {
            Text(
                text = "Fresh Broccoli",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    lineHeight = 15.sp,
                    fontWeight = FontWeight(600)
                ),
                color = Color.Black
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 61.dp, start = 101.dp)
        ) {
            Text(
                text = "1.50 lbs",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    lineHeight = 15.sp,
                    fontWeight = FontWeight(600)
                ),
                color = LoginText
            )
        }

            Box(
                modifier = Modifier
                    .padding(top = 16.dp, start = 348.dp)
                    .clickable{

                    }
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_plus),
                    contentDescription = "ic_plus",
                    modifier = Modifier
                        .width(13.dp)
                        .height(12.dp)
                )
            }
        Box(
            modifier = Modifier
                .padding(top = 44.dp, start = 349.dp)
                .clickable{

                }
        ) {
            Text(
                text = "5",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500)
                ),
                color = LoginText
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 84.dp, start = 348.dp)
                .clickable{

                }
        ) {
            Image(
                painter = painterResource(R.drawable.ic_minus),
                contentDescription = "ic_minus",
                modifier = Modifier
                    .width(13.dp)
            )
        }
//            Box(
//                modifier = Modifier
//                    .padding(top = 64.dp, start = 350.dp)
//            ) {
//                Text(
//                    text = "-",
//                    fontSize = 19.sp,
//                    color = LightGreen
//                )
//            }
        }
    }

