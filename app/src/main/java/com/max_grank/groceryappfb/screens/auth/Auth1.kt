package com.max_grank.groceryappfb.screens.auth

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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.navigation.data.Auth1_LoginNavData
import com.max_grank.groceryappfb.navigation.data.CreateAccountNavData
import com.max_grank.groceryappfb.ui.theme.PrimaryDark
import com.max_grank.groceryappfb.ui.theme.RectangleBg

//Start 20:18
//Paused 20:34
@Composable
fun Auth1(
    onLogInClick: (String) -> Unit,
    onCreateAccountClick: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .offset(x = (0.0).dp, y = (-134).dp)
    ) {
        Image(
            painter = painterResource(R.drawable.beautiful_female1),
            contentDescription = "beautiful_female1",
            //contentScale = ContentScale.Crop,
            modifier = Modifier
                .width(414.dp)
                .height(896.dp)
        )
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 68.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(modifier = Modifier.width(17.dp))
        Image(
            painter = painterResource(R.drawable.arrow_back_a_1),
            contentDescription = "arrow_back_a_1",
            modifier = Modifier
                .width(23.dp)
                .height(16.dp)
        )
        Spacer(modifier = Modifier.width(123.dp))
        Image(
            painter = painterResource(R.drawable.w_a_1),
            contentDescription = "w_a_1",
            modifier = Modifier
                .width(90.dp)
                .height(27.dp)
        )
    }
    Box(
        modifier = Modifier
            .padding(top = 508.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(358.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(RectangleBg)
        ) {
            Spacer(modifier = Modifier.height(27.dp))
            Box(
                modifier = Modifier
                    .padding(start = 16.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.welcome_a1),
                    contentDescription = "welcome_a1",
                    modifier = Modifier
                        .width(126.dp)
                        .height(38.dp)
                )
            }
            Box(
                modifier = Modifier
                    .padding(start = 16.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.paragraph_a_1),
                    contentDescription = "paragraph_a_1",
                    modifier = Modifier
                        .width(320.dp)
                        .height(46.dp)
                )
            }
            Spacer(modifier = Modifier.height(17.dp))
            Box(
                modifier = Modifier
                    .padding(start = 17.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.secondary_button_icon),
                    contentDescription = "secondary_button_icon",
                    modifier = Modifier
                        .width(360.dp)
                        .height(60.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .width(380.dp)
                    .height(60.dp)
                    .padding(start = 17.dp)
                    .clip(shape = RoundedCornerShape(5.dp))
                    .background(PrimaryDark)
                    .clickable {
                        onCreateAccountClick(CreateAccountNavData.toString())
                    }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spacer(modifier = Modifier.width(31.dp))
                    Image(
                        painter = painterResource(R.drawable.vector_a_1),
                        contentDescription = "vector_a_1",
                        modifier = Modifier
                            .size(26.dp)
                    )
                    Spacer(modifier = Modifier.width(61.dp))
                    Image(
                        painter = painterResource(R.drawable.title_a_1),
                        contentDescription = "title_a_1",
                        modifier = Modifier
                            .width(144.dp)
                            .height(23.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(17.dp))
            Box(
                modifier = Modifier
                    .padding(start = 78.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.auth1_p1),
                    contentDescription = "auth1_p1",
                    modifier = Modifier
                        .width(257.dp)
                        .height(23.dp)
                        .clickable {
                            onLogInClick(Auth1_LoginNavData.toString())
                        }
                )
            }
        }
    }
}
