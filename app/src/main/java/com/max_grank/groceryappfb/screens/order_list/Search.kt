package com.max_grank.groceryappfb.screens.order_list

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.ui.theme.AppFontFamily
import com.max_grank.groceryappfb.ui.theme.LightBlue
import com.max_grank.groceryappfb.ui.theme.LoginText

@Composable
@Preview(showBackground = true)
fun Search() {
    var searchValue by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(118.dp)
                    .background(Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .padding(
                            top = 52.dp,
                            start = 17.dp,
                            end = 17.dp
                        ),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.arrow_back_a_1),
                        contentDescription = "arrow",
                        modifier = Modifier
                            .padding(top = 21.dp)
                            .width(23.dp)
                            .height(16.dp)
                    )
                    Spacer(modifier = Modifier.width(11.dp))
                    TextField(
                        value = searchValue,
                        onValueChange = {
                            searchValue = it
                        },
                        leadingIcon = {
                            Icon(
                                painter = painterResource(R.drawable.ic_search),
                                contentDescription = "search",
                                modifier = Modifier
                                    .size(20.dp)
                            )
                        },
                        label = {
                            Text(
                                text = "Search keywords..",
                                style = TextStyle(
                                    fontFamily = AppFontFamily,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight(500),
                                    color = LoginText
                                )
                            )
                        },
                        trailingIcon = {
                            Icon(
                                painter = painterResource(R.drawable.ic_filter),
                                contentDescription = "filter",
                                modifier = Modifier
                                    .width(19.dp)
                                    .height(17.dp)
                            )
                        },
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            disabledIndicatorColor = Color.Transparent,
                            unfocusedTextColor = Color.Black,
                            focusedTextColor = Color.Black,
                        ),
                        modifier = Modifier
                            .weight(1f)
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(LoginText.copy(alpha = 0.2f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        top = 21.dp,
                        start = 16.dp,
                        end = 16.dp
                    )
            ) {
                Row(

                ) {
                    Text(
                        text = "Search History",
                        style = TextStyle(
                            fontFamily = AppFontFamily,
                            fontSize = 18.sp,
                            fontWeight = FontWeight(600),
                            color = Color.Black
                        ),
                        modifier = Modifier
                            .weight(1f)
                    )
                    Text(
                        text = "clear",
                        style = TextStyle(
                            fontFamily = AppFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight(500),
                            color = LightBlue
                        ),
                        modifier = Modifier
                            .clickable {

                            }
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 1.dp),
                   horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .width(88.dp)
                            .height(27.dp)
                            .background(Color.White)
                            .clickable {

                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Fresh Grocery",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight(500),
                                color = LoginText
                            )
                        )
                    }
                    Box(
                        modifier = Modifier
                            .width(64.dp)
                            .height(27.dp)
                            .background(Color.White)
                            .clickable {

                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Bananas",
                            style = TextStyle(
                                fontFamily = AppFontFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight(500),
                                color = LoginText
                            )
                        )
                    }
                    Box(
                        modifier = Modifier
                            .width(64.dp)
                            .height(27.dp)
                            .background(Color.White)
                            .clickable {

                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "cheetos",
                            style = TextStyle(
                                color = LoginText,
                                fontFamily = AppFontFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight(500)
                            )
                        )
                    }

                    Box(
                        modifier = Modifier
                            .width(75.dp)
                            .height(27.dp)
                            .background(Color.White)
                            .clickable {

                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "vegetables",
                            style = TextStyle(
                                color = LoginText,
                                fontFamily = AppFontFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight(500)
                            )
                        )
                    }
                    Box(
                        modifier = Modifier
                            .width(41.dp)
                            .height(27.dp)
                            .background(Color.White)
                            .clickable {

                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Fruits",
                            style = TextStyle(
                                color = LoginText,
                                fontFamily = AppFontFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight(500)
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Row(

                modifier = Modifier
                    .padding(start = 17.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(103.dp)
                        .height(27.dp)
                        .background(Color.White)
                        .clickable {

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "discounted items",
                        style = TextStyle(
                            color = LoginText,
                            fontFamily = AppFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight(500)
                        )
                    )
                }
                Spacer(modifier = Modifier.width(5.dp))
                Box(
                    modifier = Modifier
                        .width(103.dp)
                        .height(27.dp)
                        .background(Color.White)
                        .clickable {

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Fresh vegetables",
                        style = TextStyle(
                            color = LoginText,
                            fontFamily = AppFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight(500)
                        )
                    )
                }
            }
            Spacer(modifier = Modifier.height(29.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        top = 21.dp,
                        start = 16.dp,
                        end = 16.dp
                    )
            ) {
                Row(

                ) {
                    Text(
                        text = "Discover more",
                        style = TextStyle(
                            fontFamily = AppFontFamily,
                            fontSize = 18.sp,
                            fontWeight = FontWeight(600),
                            color = Color.Black
                        ),
                        modifier = Modifier
                            .weight(1f)
                    )
                    Text(
                        text = "clear",
                        style = TextStyle(
                            fontFamily = AppFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight(500),
                            color = LightBlue
                        ),
                        modifier = Modifier
                            .clickable {

                            }
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 1.dp),
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {

                    Image(
                        painter = painterResource(R.drawable.search_tags),
                        contentDescription = "st",
                        modifier = Modifier
                            .width(88.dp)
                            .height(27.dp)
                            .clickable {

                            }
                    )
                    Image(
                        painter = painterResource(R.drawable.search_tags2),
                        contentDescription = "st",
                        modifier = Modifier
                            .width(64.dp)
                            .height(27.dp)
                            .clickable {

                            }
                    )

                    Box(
                        modifier = Modifier
                            .width(64.dp)
                            .height(27.dp)
                            .background(Color.White)
                            .clickable {

                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "cheetos",
                            style = TextStyle(
                                color = LoginText,
                                fontFamily = AppFontFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight(500)
                            )
                        )
                    }

                    Image(
                        painter = painterResource(R.drawable.search_tags5),
                        contentDescription = "st",
                        modifier = Modifier
                            .width(75.dp)
                            .height(27.dp)
                            .clickable {

                            }
                    )
                    Image(
                        painter = painterResource(R.drawable.search_tags4),
                        contentDescription = "st",
                        modifier = Modifier
                            .width(41.dp)
                            .height(27.dp)
                            .clickable {

                            }
                    )
                }

            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(

                modifier = Modifier
                    .padding(start = 17.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(103.dp)
                        .height(27.dp)
                        .background(Color.White)
                        .clickable {

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "discounted items",
                        style = TextStyle(
                            color = LoginText,
                            fontFamily = AppFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight(500)
                        )
                    )
                }
                Spacer(modifier = Modifier.width(5.dp))
                Box(
                    modifier = Modifier
                        .width(103.dp)
                        .height(27.dp)
                        .background(Color.White)
                        .clickable {

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Fresh vegetables",
                        style = TextStyle(
                            color = LoginText,
                            fontFamily = AppFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight(500)
                        )
                    )
                }
            }
            Spacer(modifier = Modifier.height(348.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 17.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.image_search),
                    contentDescription = "st",
                    modifier = Modifier
                        .width(175.dp)
                        .height(60.dp)
                        //       .weight(1f)
                        .clickable {

                        }
                )
                Spacer(modifier = Modifier.width(12.dp))
                Image(
                    painter = painterResource(R.drawable.voice_search),
                    contentDescription = "st",
                    modifier = Modifier
                        .width(175.dp)
                        .height(60.dp)
                        //   .weight(1f)
                        .clickable {

                        }
                )
            }
        }
    }
}