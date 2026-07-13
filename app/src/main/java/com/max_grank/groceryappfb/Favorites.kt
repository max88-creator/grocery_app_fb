package com.max_grank.groceryappfb

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import com.max_grank.groceryappfb.screens.auth.TopForgotPasswordElement
import com.max_grank.groceryappfb.ui.theme.LoginText
import com.max_grank.groceryappfb.utils.GroceryUiCard

@Composable
@Preview(showBackground = true)
fun Favorites() {
    val items = listOf(
        GroceryUiCard(),
        GroceryUiCard(),
        GroceryUiCard(),
        GroceryUiCard(),
    )
    Scaffold(
        topBar = {
            TopForgotPasswordElement(
                title = "Favorites"
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LoginText.copy(alpha = 0.2f))
        ) {
            Spacer(modifier = Modifier.height(14.dp))
            LazyColumn(
                modifier = Modifier
               //     .padding(horizontal = 17.dp)
                    .padding(paddingValues),
                contentPadding = PaddingValues(horizontal = 17.dp)
            ) {
                items(items) { item ->
                    GroceryUiCard()
                    Spacer(modifier = Modifier.height(14.dp))
                }
            }
        }
    }
}