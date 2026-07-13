package com.max_grank.groceryappfb.ui.login

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

//@Composable
//fun LoginScreen() {
//    var emailState by remember { mutableStateOf("") }
//    var passwordState by remember { mutableStateOf("") }
//    val auth = Firebase.auth
//    Column(
//        modifier = Modifier
//            .fillMaxSize(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        TextField(
//            value = emailState,
//            onValueChange = {
//                emailState = it
//            }
//        )
//        Spacer(modifier = Modifier.height(10.dp))
//        TextField(
//            value = passwordState,
//            onValueChange = {
//                passwordState = it
//            }
//        )
//        Spacer(modifier = Modifier.height(10.dp))
//        Button(
//            onClick = {}
//        ) {
//            Text(
//                text = "Sign up"
//            )
//        }
//    }
//}
//
//private fun signUp(
//    auth: FirebaseAuth,
//    email: String,
//    password: String
//) {
//auth.createUserWithEmailAndPassword(email,password)
//    .addOnCompleteListener {
//        if (it.isSuccessful) {
//            Log.d("MyLog", "Sign up successful")
//        }else {
//            Log.d("MyLog", "Sign up failure")
//        }
//    }
//}