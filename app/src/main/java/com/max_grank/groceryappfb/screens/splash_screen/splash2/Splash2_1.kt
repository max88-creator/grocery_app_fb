package com.max_grank.groceryappfb.screens.splash_screen.splash2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.navigation.NavRoutes
import com.max_grank.groceryappfb.utils.NavigationButton
import com.max_grank.groceryappfb.utils.NavigationDot


//Start 16:38
//Finish 17:24
@Composable
fun Splash2_1(
    onAuth1Click: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .offset(x = (-3).dp, y = (-98).dp)

        ) {
            Image(
                painter = painterResource(
                    R.drawable.element5
                ),
                contentDescription = "element5",
                modifier = Modifier
                    .width(417.dp)
                    .height(619.dp)
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 412.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.vector21),
                contentDescription = "vector5",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(425.dp)
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 517.dp)
                .align(Alignment.TopCenter)
        ) {
            Image(
                painter = painterResource(R.drawable.premium_food_at_your_doorstep),
                contentDescription = "premium_food_at_your_doorstep",
                modifier = Modifier
                    .width(274.dp)
                    .height(78.dp)
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 623.dp)
                .align(Alignment.TopCenter)
        ) {
            Image(
                painter = painterResource(R.drawable.paragraph5),
                contentDescription = "paragraph5",
                modifier = Modifier
                    .width(320.dp)
                    .height(46.dp)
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
            Spacer(modifier = Modifier.height(32.dp))
            NavigationButton(
                onNavigationClick = { onAuth1Click(NavRoutes.Auth1.route) },
                modifier = Modifier,
                label = "Get started"
            )
        }
    }
}