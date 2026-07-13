package com.max_grank.groceryappfb.utils.create_account_customs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.max_grank.groceryappfb.ui.theme.LoginText

@Composable
fun RoundedPasswordTextField(
    value: String,
    onValueChange: (String) -> Unit,
    trailngIcon: Int,
    leadingIcon: Int,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    modifier: Modifier = Modifier
) {
    TextField(
        value = value,
        onValueChange = {
            onValueChange(it)
        },
        leadingIcon = {
            Box(
                modifier = Modifier
                    .padding(start = 28.dp)
            ) {
                Icon(
                    painter = painterResource(leadingIcon),
                    contentDescription = "search",
                    modifier = Modifier
                        .width(17.dp)
                        .height(23.dp)
                )
            }
        },
        label = {
            Row(
                modifier = Modifier
                    .padding(start = 24.dp)
            ) {
                repeat(8) {
                    Box(
                        modifier = Modifier
                            .size(9.dp)
                            .clip(shape = CircleShape)
                            .background(LoginText)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }
        },
        trailingIcon = {
            Icon(
                painter = painterResource(trailngIcon),
                contentDescription = "eye",
                modifier = Modifier
                    .width(26.dp)
                    .height(17.dp)
            )
        },
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            unfocusedTextColor = Color.Black,
            focusedTextColor = Color.Black,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White
        ),
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .clip(shape = RoundedCornerShape(5.dp))
    )
}