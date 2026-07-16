package com.max_grank.groceryappfb.screens.splash_screen.splash3

import androidx.compose.foundation.Image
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.navigation.data.Auth1NavData
import com.max_grank.groceryappfb.navigation.data.Splash3_2NavData
import com.max_grank.groceryappfb.navigation.data.Splash3_3NavData
import com.max_grank.groceryappfb.ui.theme.AlphaGray
import com.max_grank.groceryappfb.ui.theme.AppFontFamily
import com.max_grank.groceryappfb.ui.theme.LightGreen
import com.max_grank.groceryappfb.ui.theme.LoginText
import com.max_grank.groceryappfb.utils.NavigationDot

//Start 19:42
//Finish 19:59
@Composable
fun Splash3_2(
    onAuth1Click: (String) -> Unit,
    onNextClick: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(175.dp))
        Box(
            modifier = Modifier
                .padding(horizontal = 19.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.cuate3_2),
                contentDescription = "cuate3_2",
                modifier = Modifier
                    .width(376.dp)
                    .height(376.dp)
            )
        }
        Spacer(modifier = Modifier.height(104.dp))
        Text(
            text = "Fast Delivery",
            style = TextStyle(
                color = Color.Black,
                fontFamily = AppFontFamily,
                fontSize = 25.sp,
                fontWeight = FontWeight(700)
            )
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Lorem ipsum dolor sit amet, consetetur",
            style = TextStyle(
                color = LoginText,
                fontFamily = AppFontFamily,
                fontSize = 15.sp,
                fontWeight = FontWeight(500)
            )
        )
        Text(
            text = "sadipscing elitr, sed diam nonumy",
            style = TextStyle(
                color = LoginText,
                fontFamily = AppFontFamily,
                fontSize = 15.sp,
                fontWeight = FontWeight(500)
            )
        )
        Spacer(modifier = Modifier.height(47.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 36.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Skip",
                style = TextStyle(
                    color = AlphaGray,
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500)
                ),
                modifier = Modifier
                    .clickable{
                        onAuth1Click(Auth1NavData.toString())
                    }
            )
            Row() {
                NavigationDot(isSelected = false)
                Spacer(modifier = Modifier.width(5.dp))
                NavigationDot(isSelected = true)
                Spacer(modifier = Modifier.width(5.dp))
                NavigationDot(isSelected = false)
            }
            Text(
                text = "Next",
                style = TextStyle(
                    color = LightGreen,
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500)
                ),
                modifier = Modifier
                    .clickable {
                        onNextClick(Splash3_3NavData.toString())
                    }
            )
        }
    }
}