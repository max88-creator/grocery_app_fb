package com.max_grank.groceryappfb.screens.create_account

import android.util.Log
import android.util.Patterns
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.auth
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.navigation.data.Auth1_LoginNavData
import com.max_grank.groceryappfb.ui.theme.AppFontFamily
import com.max_grank.groceryappfb.ui.theme.LightGreen
import com.max_grank.groceryappfb.ui.theme.LoginText
import com.max_grank.groceryappfb.utils.create_account_customs.RoundedEmailTextField
import com.max_grank.groceryappfb.utils.create_account_customs.RoundedPasswordTextField
import com.max_grank.groceryappfb.utils.create_account_customs.RoundedPhoneNumberTextField

@Composable
fun CreateAccount(
    onLogInClick: (String) -> Unit
) {
    var auth: FirebaseAuth
    auth = Firebase.auth



    var emailAddress by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val emailFocusRequester = remember { FocusRequester() }
    val phoneFocusRequester = remember { FocusRequester() }
    val passwordFocusRequester = remember { FocusRequester() }
    val scrolState = rememberScrollState()
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.woman_create_account),
            contentDescription = "woman_create_account",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
        )
        Column(
            modifier = Modifier
                .padding(
                    top = 459.dp,
                    start = 16.dp,
                    end = 16.dp
                )
                .verticalScroll(
                    state = scrolState
                )
        ) {
            Text(
                text = "Create account",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 25.sp,
                    fontWeight = FontWeight(600)
                )
            )
            Text(
                text = "Quickly create account",
                style = TextStyle(
                    color = LoginText,
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(400),
                    letterSpacing = 0.3.sp
                )
            )
            Spacer(modifier = Modifier.height(26.dp))
            Column(
                modifier = Modifier
                    .padding(start = 1.dp, end = 1.dp)
            ) {
              RoundedEmailTextField(
                  value = emailAddress,
                  onValueChange = {
                      emailAddress = it
                  },
                  labelText = "Email address",
                  leadingIcon = R.drawable.ic_envelope,
                  keyboardOptions = KeyboardOptions(
                      imeAction = ImeAction.Next,
                      keyboardType = KeyboardType.Email
                  ),
                  keyboardActions = KeyboardActions(
                      onNext = { phoneFocusRequester.requestFocus() }
                  ),
                  modifier = Modifier.focusRequester(emailFocusRequester)
              )
                Spacer(modifier = Modifier.height(5.dp))
                RoundedPhoneNumberTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    labelText = "Phone number",
                    leadingIcon = R.drawable.telephone,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next,
                        keyboardType = KeyboardType.Phone
                    ),
                    keyboardActions = KeyboardActions(
                        onNext = { passwordFocusRequester.requestFocus() }
                    ),
                    modifier = Modifier.focusRequester(phoneFocusRequester)
                )
                Spacer(modifier = Modifier.height(5.dp))
                RoundedPasswordTextField(
                    value = password,
                    onValueChange = { password = it },
                    trailngIcon = R.drawable.eye7,
                    leadingIcon = R.drawable.door_look,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Done,
                        keyboardType = KeyboardType.Password
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = { LocalSoftwareKeyboardController }
                    ),
                    modifier = Modifier.focusRequester(passwordFocusRequester)
                )
                Spacer(modifier = Modifier.height(17.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp))
                        .background(LightGreen)
                        .clickable {
                            signUp(
                                auth = auth,
                                email = emailAddress,
                                password = password
                            )
                            emailAddress = ""
                            phoneNumber = ""
                            password = ""
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Signup",
                        style = TextStyle(
                            color = Color.White,
                            fontFamily = AppFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight(600)
                        )
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onLogInClick(Auth1_LoginNavData.toString())
                        },
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Already have an account ? ",
                        style = TextStyle(
                            color = LoginText,
                            fontFamily = AppFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight(300)
                        )
                    )
                    Text(
                        text = "Login",
                        style = TextStyle(
                            color = Color.Black,
                            fontFamily = AppFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight(600)
                        )
                    )
                }
                Spacer(modifier = Modifier.height(85.dp))
            }
        }
    }
}

private fun signUp(
    auth: FirebaseAuth,
    email: String,
    password: String
) {
    val cleanEmail = email.trim()

    if (cleanEmail.isEmpty() || password.isEmpty()) {
        Log.d("auth", "Пустые поля после trim")
        return
    }

    if (!Patterns.EMAIL_ADDRESS.matcher(cleanEmail).matches()) {
        Log.d("auth", "Некорректный email формат: $cleanEmail")
        // Тут лучше показать пользователю ошибку, а не просто молчать
        return
    }


    auth.createUserWithEmailAndPassword(cleanEmail, password)
        .addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Log.d("auth", "createUserWithEmail:success")
                val user = auth.currentUser
            } else {
                val exception = task.exception
                Log.e("auth", "createUserWithEmail:failure", exception)
                when (exception) {
                    is FirebaseAuthInvalidCredentialsException ->
                        Log.d("auth", "Ошибка: некорректный email/пароль")

                    is FirebaseAuthWeakPasswordException ->
                        Log.d("auth", "Пароль слишком слабый (минимум 6 символов)")

                    is FirebaseAuthUserCollisionException ->
                        Log.d("auth", "Пользователь с таким email уже существует")

                    else ->
                        Log.d("auth", "Другая ошибка: ${exception?.message}")
                }
//                        Toast.makeText(
//                            context,
//                            "Authentication failed.",
//                            Toast.LENGTH_SHORT,
//                        ).show()
            }
        }
}
