package com.max_grank.groceryappfb.screens.splash_screen.splash1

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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.navigation.NavRoutes
import com.max_grank.groceryappfb.navigation.data.Auth1NavData
import com.max_grank.groceryappfb.navigation.data.Auth1_LoginNavData
import com.max_grank.groceryappfb.ui.theme.AppFontFamily
import com.max_grank.groceryappfb.ui.theme.LightBG
import com.max_grank.groceryappfb.ui.theme.LightGreen
import com.max_grank.groceryappfb.utils.NavigationButton
import com.max_grank.groceryappfb.utils.NavigationDot

//Start 21:22
//End 22:42
@Composable
fun Splash1_1(
    onAuth1Click: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LightBG)
    ) {
        Box(

        )
        {
            Image(
                painter = painterResource(
                    R.drawable.maskgroup
                ),
                contentDescription = "mask group",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .offset(x = (0).dp, y = (90).dp)
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 96.dp)
                .align(Alignment.TopCenter)
        ) {
            Text(
                text = "Welcome to",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 30.sp,
                    fontWeight = FontWeight(700),
                    lineHeight = 1.3.em,
                    letterSpacing = 0.03.em,
                )
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 136.dp)
                .align(Alignment.TopCenter)
        ) {
            Image(
                painter = painterResource(
                    R.drawable.big_cart
                ),
                contentDescription = "big_cart",
                modifier = Modifier
                    .width(127.dp)
                    .height(50.dp)
            )
        }
        Column (
            modifier = Modifier
                .padding(top = 203.dp, start = 47.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Lorem ipsum dolor sit amet, consetetur",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500),
                    letterSpacing = 0.03.em,
                )
            )
            Text(
                text = "sadipscing elitr, sed diam nonumy",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500),
                    letterSpacing = 0.03.em,
                )

            )
        }
        Column(
            modifier = Modifier
                .padding(horizontal = 17.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .padding(top = 740.dp)
            ) {
                NavigationDot(
                    isSelected = true
                )
                Spacer(modifier = Modifier.width(4.dp))
                NavigationDot(
                    isSelected = false
                )
                Spacer(modifier = Modifier.width(4.dp))
                NavigationDot(
                    isSelected = false
                )
                Spacer(modifier = Modifier.width(4.dp))
                NavigationDot(
                    isSelected = false
                )
            }
         //   Spacer(modifier = Modifier.height(32.dp))

//            NavigationButton(
//                onNavigationClick = { onAuth1Click(NavRoutes.Auth1.route) },
//                modifier = Modifier,
//                label = "Get started"
//            )
        }
    }
}

