package com.max_grank.groceryappfb.screens.auth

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.util.rangeTo
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.auth
import com.max_grank.groceryappfb.R
import com.max_grank.groceryappfb.navigation.data.CreateAccountNavData
import com.max_grank.groceryappfb.navigation.data.ForgotPasswordNavData
import com.max_grank.groceryappfb.ui.theme.AppFontFamily
import com.max_grank.groceryappfb.ui.theme.LightBlue
import com.max_grank.groceryappfb.ui.theme.LightGreen
import com.max_grank.groceryappfb.ui.theme.LoginText
import com.max_grank.groceryappfb.utils.create_account_customs.RoundedEmailTextField

//Start 18:38
@Composable
fun Auth1_Login(
    onForgotPasswordClick: (String) -> Unit,
    onCreateAccountClick: (String) -> Unit,
) {

//    var triggerNavigate by remember { mutableStateOf<String?>(null) }
//
//    LaunchedEffect(triggerNavigate) {
//        val route = triggerNavigate
//        if (route != null) {
//            navHostController.navigate(route)
//        }
//    }

    var auth: FirebaseAuth
    auth = Firebase.auth

    val scrolState = rememberScrollState()
    var isChecked by remember { mutableStateOf(false) }

    var emailValue by remember { mutableStateOf("") }

    var passwordValue by remember { mutableStateOf("") }

    val passwordFocusRequester = remember { FocusRequester() }

    val emailFocusRequester = remember { FocusRequester() }
    Box(
        modifier = Modifier
    ) {
        Image(
            painter = painterResource(R.drawable.woman_login),
            contentDescription = "woman_login",
            modifier = Modifier
                .width(806.dp),
            contentScale = ContentScale.Crop
        )
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 63.dp),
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
            .padding(top = 484.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(358.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(LoginText.copy(alpha = 0.2f))
        ) {
            Spacer(modifier = Modifier.height(30.dp))
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .verticalScroll(
                        state = scrolState
                    )
            ) {
                Text(
                    text = "Welcome back !",
                    style = TextStyle(
                        fontFamily = AppFontFamily,
                        fontSize = 25.sp,
                        fontWeight = FontWeight(600),
                        color = Color.Black
                    )
                )
                Text(
                    text = "Sign in to your account",
                    style = TextStyle(
                        fontFamily = AppFontFamily,
                        fontSize = 15.sp,
                        fontWeight = FontWeight(400),
                        color = LoginText
                    )
                )
                Spacer(modifier = Modifier.height(26.dp))
                RoundedEmailTextField(
                    value = emailValue,
                    onValueChange = {
                        emailValue = it
                    },
                    labelText = "Email address",
                    leadingIcon = R.drawable.ic_envelope,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next,
                        keyboardType = KeyboardType.Email
                    ),
                    keyboardActions = KeyboardActions(
                        onNext = { passwordFocusRequester.requestFocus() }
                    ),
                    modifier = Modifier.focusRequester(emailFocusRequester)
                )
                Spacer(modifier = Modifier.height(3.dp))
                TextField(
                    value = passwordValue,
                    onValueChange = {
                        passwordValue = it
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.door_look),
                            contentDescription = "search",
                            modifier = Modifier
                                .width(17.dp)
                                .height(23.dp)
                        )
                    },
                    label = {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                        ) {
                            repeat(8) {
                                Box(
                                    modifier = Modifier
                                        .size(9.dp)
                                        .clip(shape = CircleShape)
                                        .background(LoginText)

                                )
                                Spacer(modifier = Modifier.width(8.dp))
                            }
                        }
                    },
                    trailingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_red_eye),
                            contentDescription = "filter",
                            modifier = Modifier
                                .width(26.dp)
                                .height(17.dp)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp))
                )
                Spacer(modifier = Modifier.height(21.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Switch(
                        checked = isChecked,
                        onCheckedChange = {
                            isChecked = !isChecked
                        },
                        modifier = Modifier
                            .graphicsLayer(scaleX = 0.6f, scaleY = 0.5f),
                        thumbContent = {
                            Box(
                                modifier = Modifier
                                    .size(25.dp)
                                    .clip(shape = CircleShape)
                                    .background(Color.White)
                            )

                        },
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = LightGreen,
                            uncheckedTrackColor = Color.Transparent,
                            uncheckedThumbColor = Color.White
                        ),
//                interactionSource = TODO()
                    )
                    Spacer(modifier = Modifier.width(9.dp))
                    Text(
                        text = "Remember me",
                        style = TextStyle(
                            color = LoginText,
                            fontFamily = AppFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight(500)
                        ),
                        modifier = Modifier
                            .weight(1f)
                    )
                    Text(
                        text = "Forgot password",
                        style = TextStyle(
                            color = LightBlue,
                            fontFamily = AppFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight(500)
                        ),
                        modifier = Modifier
                            .clickable {
                                onForgotPasswordClick(ForgotPasswordNavData.toString())
                                //         triggerNavigate = ForgotPasswordNavData.ROUTE
                            }
                    )
                }
                Spacer(modifier = Modifier.height(17.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(shape = RoundedCornerShape(5.dp))
                        .background(LightGreen)
                        .clickable {
                            signIn(
                                auth = auth,
                                email = emailValue,
                                password = passwordValue,
                            )
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Login",
                        style = TextStyle(
                            color = Color.White,
                            fontFamily = AppFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight(500)
                        )
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onCreateAccountClick(CreateAccountNavData.toString())
                        },
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Don’t have an account ?",
                        style = TextStyle(
                            color = LoginText,
                            fontFamily = AppFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight(300)
                        )
                    )
                    Text(
                        text = "Sign up",
                        style = TextStyle(
                            color = Color.Black,
                            fontFamily = AppFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight(600)
                        )
                    )
                }
                Spacer(modifier = Modifier.height(42.dp))
            }
        }
    }
}

private fun signIn(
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
    auth.signInWithEmailAndPassword(email, password)
        .addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Log.d("auth", "signInWithEmail:success")
                val user = auth.currentUser

            } else {
                val exception = task.exception
                Log.w("auth", "signInWithEmail:failure", exception)
                when (exception) {
                    is FirebaseAuthInvalidCredentialsException -> {
                        Log.d("auth", "Ошибка: неверный email или пароль")

                    }

                    is FirebaseAuthInvalidUserException -> {
                        Log.d("auth", "Ошибка: пользователь не найден")

                    }

                    else -> {
                        Log.d("auth", "Другая ошибка: ${exception?.message}")
                    }
                }
            }
        }
}
