package com.max_grank.groceryappfb.navigation.graph

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.max_grank.groceryappfb.navigation.data.Auth1NavData
import com.max_grank.groceryappfb.navigation.data.Auth1_LoginNavData
import com.max_grank.groceryappfb.navigation.data.CartEmptyNavData
import com.max_grank.groceryappfb.navigation.data.CartNavData
import com.max_grank.groceryappfb.navigation.data.CreateAccountNavData
import com.max_grank.groceryappfb.navigation.data.FilterCardNavData
import com.max_grank.groceryappfb.navigation.data.ForgotPasswordNavData
import com.max_grank.groceryappfb.navigation.data.OrderSuccessNavData
import com.max_grank.groceryappfb.navigation.data.OtpNavData
import com.max_grank.groceryappfb.navigation.data.PaymentMethodNavData
import com.max_grank.groceryappfb.navigation.data.ShippingMethodNavData
import com.max_grank.groceryappfb.navigation.data.Splash1_1NavData
import com.max_grank.groceryappfb.navigation.data.Splash1_2NavData
import com.max_grank.groceryappfb.navigation.data.Splash1_3NavData
import com.max_grank.groceryappfb.navigation.data.Splash1_4NavData
import com.max_grank.groceryappfb.navigation.data.Splash2_1NavData
import com.max_grank.groceryappfb.navigation.data.Splash2_2NavData
import com.max_grank.groceryappfb.navigation.data.Splash2_3NavData
import com.max_grank.groceryappfb.navigation.data.Splash2_4NavData
import com.max_grank.groceryappfb.navigation.data.Splash3_1NavData
import com.max_grank.groceryappfb.navigation.data.Splash3_2NavData
import com.max_grank.groceryappfb.navigation.data.Splash3_3NavData
import com.max_grank.groceryappfb.navigation.data.WriteReviewNavData
import com.max_grank.groceryappfb.screens.auth.Auth1
import com.max_grank.groceryappfb.screens.auth.Auth1_Login
import com.max_grank.groceryappfb.screens.create_account.CreateAccount
import com.max_grank.groceryappfb.screens.auth.ForgotPassword
import com.max_grank.groceryappfb.screens.auth.Otp
import com.max_grank.groceryappfb.screens.delivery.ShippingMethod
import com.max_grank.groceryappfb.screens.order_list.Cart
import com.max_grank.groceryappfb.screens.order_list.FilterCard
import com.max_grank.groceryappfb.screens.order_list.Search
import com.max_grank.groceryappfb.screens.payment.CartEmpty
import com.max_grank.groceryappfb.screens.payment.OrderSuccess
import com.max_grank.groceryappfb.screens.payment.PaymentMethod
import com.max_grank.groceryappfb.screens.review.WriteReview
import com.max_grank.groceryappfb.screens.splash_screen.splash1.Splash1_1
import com.max_grank.groceryappfb.screens.splash_screen.splash1.Splash1_2
import com.max_grank.groceryappfb.screens.splash_screen.splash1.Splash1_3
import com.max_grank.groceryappfb.screens.splash_screen.splash1.Splash1_4
import com.max_grank.groceryappfb.screens.splash_screen.splash2.Splash2_1
import com.max_grank.groceryappfb.screens.splash_screen.splash2.Splash2_2
import com.max_grank.groceryappfb.screens.splash_screen.splash2.Splash2_3
import com.max_grank.groceryappfb.screens.splash_screen.splash2.Splash2_4
import com.max_grank.groceryappfb.screens.splash_screen.splash3.Splash3_1
import com.max_grank.groceryappfb.screens.splash_screen.splash3.Splash3_2
import com.max_grank.groceryappfb.screens.splash_screen.splash3.Splash3_3
import kotlinx.coroutines.delay

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController,
        startDestination = Splash1_1NavData
    ) {
        composable<Splash1_1NavData> {
            Splash1_1(
                onAuth1Click = {
                    navController.navigate(Auth1NavData)
                }
            )
            LaunchedEffect(true) {
                delay(3000)
                navController.navigate(Splash1_2NavData)
            }
        }
        composable<Splash1_2NavData> {
            Splash1_2(
                onAuth1Click = {
                    navController.navigate(Auth1NavData)
                }
            )
            LaunchedEffect(true) {
                delay(3000)
                navController.navigate(Splash1_3NavData)
            }
        }
        composable<Splash1_3NavData> {
            Splash1_3(
                onAuth1Click = {
                    navController.navigate(Auth1NavData)
                }
            )
            LaunchedEffect(true) {
                delay(3000)
                navController.navigate(Splash1_4NavData)
            }
        }
        composable<Splash1_4NavData> {
            Splash1_4(
                onAuth1Click = {
                    navController.navigate(Auth1NavData)
                }
            )
            LaunchedEffect(true) {
                delay(3000)
                navController.navigate(Splash2_1NavData)
            }
        }
        composable<Splash2_1NavData> {
            Splash2_1(
                onAuth1Click = {
                    navController.navigate(Auth1NavData)
                }
            )
            LaunchedEffect(true) {
                delay(3000)
                navController.navigate(Splash2_2NavData)
            }
        }
        composable<Splash2_2NavData> {
            Splash2_2(
                onAuth1Click = {
                    navController.navigate(Auth1NavData)
                }
            )
            LaunchedEffect(true) {
                delay(3000)
                navController.navigate(Splash2_3NavData)
            }
        }
        composable<Splash2_3NavData> {
            Splash2_3(
                onAuth1Click = {
                    navController.navigate(Auth1NavData)
                }
            )
            LaunchedEffect(true) {
                delay(3000)
                navController.navigate(Splash2_4NavData)
            }
        }
        composable<Splash2_4NavData> {
            Splash2_4(
                onAuth1Click = {
                    navController.navigate(Auth1NavData)
                }
            )
            LaunchedEffect(true) {
                delay(3000)
                navController.navigate(Splash3_1NavData)
            }
        }
        composable<Splash3_1NavData> {
            Splash3_1(
                onAuth1Click = {
                    navController.navigate(Auth1NavData)
                },
                onNextClick = {
                    navController.navigate(Splash3_2NavData)
                }
            )
            LaunchedEffect(true) {
                delay(3000)
                navController.navigate(Splash3_2NavData)
            }
        }
        composable<Splash3_2NavData> {
            Splash3_2(
                onAuth1Click = {
                    navController.navigate(Auth1NavData)
                },
                onNextClick = {
                    navController.navigate(Splash3_3NavData)
                }
            )
            LaunchedEffect(true) {
                delay(3000)
                navController.navigate(Splash3_3NavData)
            }
        }
        composable<Splash3_3NavData> {
            Splash3_3(
                onAuth1Click = {
                    navController.navigate(Auth1NavData)
                }
            )
            LaunchedEffect(true) {
                delay(3000)
                navController.navigate(Auth1NavData)
            }
        }
        composable<Auth1NavData> {
            Auth1(
                onLogInClick = {
                    navController.navigate(Auth1_LoginNavData)
                },
                onCreateAccountClick = {
                    navController.navigate(CreateAccountNavData)
                }
            )
        }
        composable<Auth1_LoginNavData> {
            Auth1_Login(
                onForgotPasswordClick = {
                    navController.navigate(ForgotPasswordNavData)
                },
                onCreateAccountClick = {
                    navController.navigate(CreateAccountNavData)
                }
            )
        }
        composable<CreateAccountNavData> {
            CreateAccount(
                onLogInClick = {
                    navController.navigate(Auth1_LoginNavData)
                }
            )
        }
        composable<ForgotPasswordNavData> {
            ForgotPassword()
        }
        composable<OtpNavData> {
            Otp()
        }
        composable<ShippingMethodNavData> {
            ShippingMethod()
        }
        composable<CartNavData> {
            Cart()
        }
        composable<FilterCardNavData> {
            FilterCard()
        }
        composable<OrderSuccessNavData> {
            OrderSuccess()
        }
        composable<PaymentMethodNavData> {
            PaymentMethod()
        }
        composable<WriteReviewNavData> {
            WriteReview()
        }
        composable<CartEmptyNavData> {
            CartEmpty()
        }
        composable<CartEmptyNavData> {
            Search()
        }
    }
}