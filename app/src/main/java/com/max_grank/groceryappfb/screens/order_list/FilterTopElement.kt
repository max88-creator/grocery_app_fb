package com.max_grank.groceryappfb.screens.order_list

import android.text.Layout
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.ui.theme.AppFontFamily

@Composable
@Preview(showBackground = true)
fun FilterTopElement() {
    Row(
        modifier = Modifier
            .width(414.dp)
            .height(118.dp)
            .padding(horizontal = 17.dp)
    ) {
        Box(
            modifier = Modifier
                .padding(top = 68.dp)
                .clickable {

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
                .padding(top = 63.dp)
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Text(
                modifier = Modifier,
                text = "Apply Filters",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 18.sp,
                    fontWeight = FontWeight(500)
                )
            )
        }

        Box(
            modifier = Modifier
                .padding(top = 65.dp)
                .clickable {

                }
        ) {
            Image(
                painter = painterResource(R.drawable.ic_reload),
                contentDescription = "ic_reload",
                modifier = Modifier
                    .size(20.dp)
            )
        }
    }
}