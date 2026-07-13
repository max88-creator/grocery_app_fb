package com.max_grank.groceryappfb.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.max_grank.groceryappfb.R

@Composable
fun PasswordTextField(
    value: String,
    onValueChange:(String) -> Unit
) {
    TextField(
        modifier = Modifier
            .width(380.dp)
            .height(60.dp)
            .clip(RoundedCornerShape(5.dp)),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            unfocusedTextColor = Color.Black,
            focusedTextColor = Color.Black,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White
        ),
        value = value,
        onValueChange = { onValueChange(it) },
        label = {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .padding(start = 12.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.door_look),
                        contentDescription = "door_look",
                        modifier = Modifier
                            .width(17.dp)
                            .height(23.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .padding(start = 40.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.locked_password),
                        contentDescription = "locked_password",
                        modifier = Modifier
                            .width(128.dp)
                            .height(9.dp)
                    )
                }
            }
            Box(
                modifier = Modifier
                    .padding(start = 309.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_red_eye),
                    contentDescription = "ic_red_eye",
                    modifier = Modifier
                        .width(26.dp)
                        .height(17.dp)
                )
            }
        }
    )
}