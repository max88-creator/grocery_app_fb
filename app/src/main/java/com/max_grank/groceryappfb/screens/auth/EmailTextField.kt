package com.max_grank.groceryappfb.screens.auth


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.ui.theme.AppFontFamily

@Composable
fun EmailTextField(
    value: String,
    labelText: String,
    labelIcon: Int,
    modifier: Modifier = Modifier,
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
                        painter = painterResource(labelIcon),
                        contentDescription = "envelope icon",
                        modifier = modifier
                    )
                }
                Box(
                    modifier = Modifier
                        .padding(start = 40.dp)
                ) {
                    Text(
                        text = labelText,
                        style = TextStyle(
                            color = colorResource(R.color.login_text),
                            fontSize = 15.sp,
                            fontFamily = AppFontFamily,
                            lineHeight = 15.sp,
                            fontWeight = FontWeight.Normal
                        )
                    )
                }
            }
        }
    )
}

