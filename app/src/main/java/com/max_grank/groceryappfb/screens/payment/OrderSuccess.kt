package com.max_grank.groceryappfb.screens.payment

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
fun OrderSuccess() {
    Scaffold(
        topBar = {
            TopForgotPasswordElement(
                title = "Order Success"
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(LoginText.copy(alpha = 0.2f)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(205.dp))
            Box(
                modifier = Modifier

            ) {
                Image(
                    painter = painterResource(R.drawable.green_bascet),
                    contentDescription = null,
                    modifier = Modifier
                        .width(99.dp)
                        .height(115.dp)
                )
            }
            Spacer(modifier = Modifier.height(36.dp))
            Text(
                text = "Your order was",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 20.sp,
                    fontWeight = FontWeight(600),
                    lineHeight = 26.sp
                )
            )
            Text(
                text = "succesfull !",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 20.sp,
                    fontWeight = FontWeight(600),
                    lineHeight = 26.sp
                )
            )
            Spacer(modifier = Modifier.height(15.dp))
            Text(
                color = LoginText,
                text = "You will get a response within"
                        ,
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500),
                    lineHeight = 26.sp
                )
            )
            Text(
                color = LoginText,
                text = "a few minutes.",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500)
                )
            )
            Spacer(modifier = Modifier.height(143.dp))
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
        }
    }
}