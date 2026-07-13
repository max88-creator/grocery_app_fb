package com.max_grank.groceryappfb.screens.order_list

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.ui.theme.AppFontFamily

@Composable
@Preview(showBackground = true)
fun CartTopElement() {
  Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(118.dp)
    ) {
        Box(
            modifier = Modifier
                .padding(top = 68.dp, start = 17.dp)
                .clickable{

                }
        ) {
            Image(
                painter = painterResource(R.drawable.back_arrow),
                contentDescription = "back_arrow",
                modifier = Modifier
                    .width(23.dp)
                    .height(16.dp)
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 62.dp, start = 138.dp)
        ) {
            Text(
                text = "Shopping Cart",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 18.sp,
                    fontWeight = FontWeight(500)
                )
            )
        }
    }
}