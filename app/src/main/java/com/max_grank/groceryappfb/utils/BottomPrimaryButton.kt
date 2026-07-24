package com.max_grank.groceryappfb.utils

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.groceryappfb.navigation.NavRoutes
import com.max_grank.groceryappfb.ui.theme.AppFontFamily
import com.max_grank.groceryappfb.ui.theme.LightGreen

@Composable
fun BottomPrimaryButton(
    label: String,
    onNavClick: (String) -> Unit
) {

    val bottomPadding = WindowInsets
        .systemBars
        .asPaddingValues()
        .calculateBottomPadding()
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                bottom = bottomPadding + 36.dp,
                start = 17.dp, end = 17.dp
            )
            .clip(shape = RoundedCornerShape(5.dp))
            .background(LightGreen)

            .clickable {
                onNavClick(NavRoutes.Auth1.route)
            }
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(
                topStart = 5.dp,
                topEnd = 5.dp,
                bottomStart = 5.dp,
                bottomEnd = 5.dp
            ),
            color = LightGreen
        ) {
            Box(
                modifier = Modifier
                    .height(60.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    style = TextStyle(
                        fontFamily = AppFontFamily,
                        fontSize = 15.sp,
                        fontWeight = FontWeight(600)
                    ),
                    color = Color.White
                )
            }
        }
    }
}
