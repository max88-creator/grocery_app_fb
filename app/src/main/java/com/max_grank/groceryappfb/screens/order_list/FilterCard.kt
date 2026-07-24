package com.max_grank.groceryappfb.screens.order_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.max_grank.groceryappfb.ui.theme.RectangleBg
import com.max_grank.groceryappfb.utils.BottomPrimaryButton

@Composable
@Preview(showBackground = true)
fun FilterCard() {
    Scaffold(
        topBar = {
            FilterTopElement()
        },
        bottomBar = {
//            BottomPrimaryButton(
//                label = "Apply filter"
//            )
        }
        ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 17.dp)
                .background(RectangleBg)
                .padding(paddingValues)
        ) {
            Spacer(modifier = Modifier.height(21.dp))
            FilterOptionCard()
        }
    }
}