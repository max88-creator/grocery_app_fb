package com.max_grank.groceryappfb.screens.create_account

//import android.util.Log
//import androidx.lifecycle.ViewModel
//import com.google.firebase.auth.FirebaseAuth
//import dagger.hilt.android.lifecycle.HiltViewModel
//import javax.inject.Inject
//
//@HiltViewModel
//class CreateAccountViewModel @Inject constructor(
//
//) : ViewModel() {
//
//
//
//
//    val currentUser = auth.currentUser
////    if (currentUser != null) {
////        return
////    }
//
//    fun createUser(email: String, password: String) {
//        if (email.isNotBlank() && password.isNotBlank()) {
//            auth.createUserWithEmailAndPassword(email, password)
//                .addOnCompleteListener { task ->
//                    if (task.isSuccessful) {
//                        Log.d("auth", "createUserWithEmail:success")
//                        val user = auth.currentUser
//                    }else {
//                        Log.d("auth", "createUserWithEmail:failure", task.exception)
////                        Toast.makeText(
////                            context,
////                            "Authentication failed.",
////                            Toast.LENGTH_SHORT,
////                        ).show()
//                    }
//                }
//        }
//    }
//}