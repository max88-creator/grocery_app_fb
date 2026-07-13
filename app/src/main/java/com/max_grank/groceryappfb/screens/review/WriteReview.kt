package com.max_grank.groceryappfb.screens.review

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.screens.auth.TopForgotPasswordElement
import com.max_grank.groceryappfb.ui.theme.AppFontFamily
import com.max_grank.groceryappfb.ui.theme.FilledStar
import com.max_grank.groceryappfb.ui.theme.LightGreen
import com.max_grank.groceryappfb.ui.theme.LoginText

@Composable
@Preview(showBackground = true)
fun WriteReview() {

    var starCounter by remember { mutableIntStateOf(0) }
    var firstStar by remember { mutableStateOf(false) }
    var secondStar by remember { mutableStateOf(false) }
    var thirdStar by remember { mutableStateOf(false) }
    var fourthStar by remember { mutableStateOf(false) }
    var fifthStar by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopForgotPasswordElement(
                title = "Write Reviews"
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(LoginText.copy(alpha = 0.2f)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(45.dp))
            Text(
                text = "What do you think ?",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 20.sp,
                    fontWeight = FontWeight(600)
                )
            )
            Spacer(modifier = Modifier.height(11.dp))
            Text(
                text = "please give your rating by clicking on",
                style = TextStyle(
                    color = LoginText,
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500)
                )
            )
            Text(
                text = "the stars below",
                style = TextStyle(
                    color = LoginText,
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500)
                )
            )
            Spacer(modifier = Modifier.height(26.dp))
            Row(
                modifier = Modifier

            ) {
                Image(
                    painter = painterResource(R.drawable.filled_star),
                    contentDescription = "filled star",
                    modifier = Modifier
                        .size(35.dp)
                        .clickable {
                            firstStar = true
                            secondStar = false
                            thirdStar = false
                            fourthStar = false
                            fifthStar = false
                        },
                    colorFilter = ColorFilter.tint(
                        if (firstStar) {
                            FilledStar
                        }else {
                            Color.White
                        }
                    )
                )
                Spacer(modifier = Modifier.width(12.dp))
                Image(
                    painter = painterResource(R.drawable.filled_star),
                    contentDescription = "filled star",
                    modifier = Modifier
                        .size(35.dp)
                        .clickable {
                            firstStar = true
                            secondStar = true
                            thirdStar = false
                            fourthStar = false
                            fifthStar = false
                        },
                    colorFilter = ColorFilter.tint(
                        if (secondStar) {
                            FilledStar
                        }else {
                            Color.White
                        }
                    )
                )
                Spacer(modifier = Modifier.width(12.dp))
                Image(
                    painter = painterResource(R.drawable.filled_star),
                    contentDescription = "filled star",
                    modifier = Modifier
                        .size(35.dp)
                        .clickable {
                            firstStar = true
                            secondStar = true
                            thirdStar = true
                            fourthStar = false
                            fifthStar = false
                        },
                    colorFilter = ColorFilter.tint(
                        if (thirdStar) {
                            FilledStar
                        }else {
                            Color.White
                        }
                    )
                )
                Spacer(modifier = Modifier.width(12.dp))
                Image(
                    painter = painterResource(R.drawable.filled_star),
                    contentDescription = "filled star",
                    modifier = Modifier
                        .size(35.dp)
                        .clickable {
                            firstStar = true
                            secondStar = true
                            thirdStar = true
                            fourthStar = true
                            fifthStar = false
                        },
                    colorFilter = ColorFilter.tint(
                        if (fourthStar) {
                            FilledStar
                        }else {
                            Color.White
                        }
                    )
                )
                Spacer(modifier = Modifier.width(12.dp))
                Image(
                    painter = painterResource(R.drawable.filled_star),
                    contentDescription = "filled star",
                    modifier = Modifier
                        .size(35.dp)
                        .clickable {
                            firstStar = true
                            secondStar = true
                            thirdStar = true
                            fourthStar = true
                            fifthStar = true
                        },
                    colorFilter = ColorFilter.tint(
                        if (fifthStar) {
                            FilledStar
                        }else {
                            Color.White
                        }
                    )
                )
                Spacer(modifier = Modifier.width(12.dp))
            }
            Spacer(modifier = Modifier.height(37.dp))
            Column(
                modifier = Modifier
                    .padding(horizontal = 17.dp)
            ) {
                TextField(
                    value = "",
                    onValueChange = {

                    },
                    label = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.pencil),
                                contentDescription = "card",
                                modifier = Modifier
                                    .size(16.dp),
                                tint = LoginText
                            )
                            Spacer(modifier = Modifier.width(21.dp))
                            Text(
                                text = "Tell us about your experience",
                                style = TextStyle(
                                    color = LoginText,
                                    fontFamily = AppFontFamily,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight(500)
                                )
                            )
                        }
                    },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black,
                        focusedLabelColor = Color.Transparent,
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(164.dp)
                        .clip(shape = RoundedCornerShape(5.dp)),

                    )
                Spacer(modifier = Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp))
                        .background(LightGreen)
                        .clickable {

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Start shopping",
                        style = TextStyle(
                            color = Color.White,
                            fontFamily = AppFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight(600)
                        )
                    )
                }
            }
        }
    }
}