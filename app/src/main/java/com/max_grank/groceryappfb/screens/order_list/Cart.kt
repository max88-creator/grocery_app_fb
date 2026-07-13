package com.max_grank.groceryappfb.screens.order_list

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.max_grank.groceryappfb.utils.GroceryUiCard

@Composable
@Preview(showBackground = true)
fun Cart() {
    Scaffold(
        topBar = {
            CartTopElement()
        },
        bottomBar = {
         CartBottomElement()
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 17.dp, end = 17.dp)
                .padding(paddingValues)
        ) {
            GroceryUiCard()
            Spacer(modifier = Modifier.height(14.dp))
            GroceryUiCard()
            Spacer(modifier = Modifier.height(14.dp))
            GroceryUiCard()
            Spacer(modifier = Modifier.height(14.dp))
            GroceryUiCard()
            Spacer(modifier = Modifier.height(14.dp))

        }
    }
}