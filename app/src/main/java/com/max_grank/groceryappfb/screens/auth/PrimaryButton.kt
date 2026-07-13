package com.max_grank.groceryappfb.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.max_grank.groceryappfb.R

@Composable
@Preview(showBackground = true)
fun PrimaryButton() {
    Image(
        painter = painterResource(R.drawable.primary_button_icon),
        contentDescription = "primary_button_icon",
        modifier = Modifier
            .width(380.dp)
            .height(60.dp)
    )
}