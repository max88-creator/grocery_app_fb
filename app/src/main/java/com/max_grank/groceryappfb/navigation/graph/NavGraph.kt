package com.max_grank.groceryappfb.navigation.graph

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.max_grank.groceryappfb.navigation.NavRoutes
import com.max_grank.groceryappfb.screens.auth.Auth1
import com.max_grank.groceryappfb.screens.auth.Auth1_Login
import com.max_grank.groceryappfb.screens.auth.ForgotPassword
import com.max_grank.groceryappfb.screens.auth.Otp
import com.max_grank.groceryappfb.screens.create_account.CreateAccount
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
import com.max_grank.groceryappfb.ui.theme.BGGray
import com.max_grank.groceryappfb.ui.theme.LightBG
import com.max_grank.groceryappfb.utils.BottomPrimaryButton
import com.max_grank.groceryappfb.utils.NavigationButton
import kotlinx.coroutines.delay

@Composable
@Preview(showBackground = true)
fun NavGraph() {
    val navController = rememberNavController()
//    Scaffold(
//        modifier = Modifier
//            .fillMaxSize(),
//        bottomBar = {
//            Box(
//                modifier = Modifier
//                    .background(LightBG)
//            ) {
//                BottomPrimaryButton(
//                    label = "Get started",
//                    onNavClick = { navController.navigate(route = NavRoutes.Auth1.route) }
//                )
//            }
//        }
//    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
//                .padding(paddingValues)

        ) {
            NavHost(
                navController = navController,
                startDestination = NavRoutes.Splash12.route
            ) {
//                composable(route = NavRoutes.Splash11.route) {
//                    Splash1_1(
//                        onAuth1Click = { navController.navigate(NavRoutes.Auth1.route) },
//                    )
////                    LaunchedEffect(Unit) {
////                        delay(3000)
////                        navController.navigate(NavRoutes.Splash12.route)
////                    }
//                }

                composable(route = NavRoutes.Splash12.route) {
                    Splash1_2(
                        onAuth1Click = { navController.navigate(NavRoutes.Auth1.route) },
                    )
//                    LaunchedEffect(Unit) {
//                        delay(3000)
//                        navController.navigate(NavRoutes.Splash13.route)
//                    }
                }


            }
        }
    }
//}

//
//
//composable(route = NavRoutes.Splash13.route) {
//    Splash1_3(
//        onAuth1Click = { navController.navigate(NavRoutes.Auth1.route) },
//    )
//    LaunchedEffect(Unit) {
//        delay(3000)
//        navController.navigate(NavRoutes.Splash14.route)
//    }
//}
//
//composable(route = NavRoutes.Splash14.route) {
//    Splash1_4(
//        onAuth1Click = { navController.navigate(NavRoutes.Auth1.route) },
//    )
//    LaunchedEffect(Unit) {
//        delay(3000)
//        navController.navigate(NavRoutes.Splash21.route)
//    }
//}
//
//composable(route = NavRoutes.Splash21.route) {
//    Splash2_1(
//
//    )
//    LaunchedEffect(Unit) {
//        delay(3000)
//        navController.navigate(NavRoutes.Splash22.route)
//    }
//}
//
//composable(route = NavRoutes.Splash22.route) {
//    Splash2_2(
//        onAuth1Click = { navController.navigate(NavRoutes.Auth1.route) },
//    )
//    LaunchedEffect(Unit) {
//        delay(3000)
//        navController.navigate(NavRoutes.Splash23.route)
//    }
//}
//
//composable(route = NavRoutes.Splash23.route) {
//    Splash2_3(
//        onAuth1Click = { navController.navigate(NavRoutes.Auth1.route) },
//    )
//    LaunchedEffect(Unit) {
//        delay(3000)
//        navController.navigate(NavRoutes.Splash24.route)
//    }
//}
//
//composable(route = NavRoutes.Splash24.route) {
//    Splash2_4(
//        onAuth1Click = { navController.navigate(NavRoutes.Auth1.route) },
//    )
//    LaunchedEffect(Unit) {
//        delay(3000)
//        navController.navigate(NavRoutes.Splash31.route)
//    }
//}
//
//composable(route = NavRoutes.Splash31.route) {
//    Splash3_1(
//        onAuth1Click = { navController.navigate(NavRoutes.Auth1.route) },
//        onNextClick = { navController.navigate(NavRoutes.Splash32.route) }
//    )
//    LaunchedEffect(Unit) {
//        delay(3000)
//        navController.navigate(NavRoutes.Splash32.route)
//    }
//}
//
//composable(route = NavRoutes.Splash32.route) {
//    Splash3_2(
//        onAuth1Click = { navController.navigate(NavRoutes.Auth1.route) },
//        onNextClick = { navController.navigate(NavRoutes.Splash33.route) }
//    )
//    LaunchedEffect(Unit) {
//        delay(3000)
//        navController.navigate(NavRoutes.Splash33.route)
//    }
//}
//
//composable(route = NavRoutes.Splash33.route) {
//    Splash3_3(
//        onAuth1Click = { navController.navigate(NavRoutes.Auth1.route) }
//    )
//    LaunchedEffect(Unit) {
//        delay(3000)
//        navController.navigate(NavRoutes.Auth1.route)
//    }
//}

//
//composable(route = NavRoutes.Auth1.route) {
//    Auth1(
//        onLogInClick = { navController.navigate(NavRoutes.Auth1Login.route) },
//        onCreateAccountClick = { navController.navigate(NavRoutes.CreateAccount.route) }
//    )
//}
//
//composable(route = NavRoutes.Auth1Login.route) {
//    Auth1_Login(
//        onForgotPasswordClick = { navController.navigate(NavRoutes.ForgotPassword.route) },
//        onCreateAccountClick = { navController.navigate(NavRoutes.CreateAccount.route) }
//    )
//}
//
//composable(route = NavRoutes.CreateAccount.route) {
//    CreateAccount(
//        onLogInClick = { navController.navigate(NavRoutes.Auth1Login.route) }
//    )
//}
//
//composable(route = NavRoutes.ForgotPassword.route) {
//    ForgotPassword()
//}
//
//composable(route = NavRoutes.Otp.route) {
//    Otp()
//}
//
//// --- OTHER SCREENS ---
//composable(route = NavRoutes.ShippingMethod.route) {
//    ShippingMethod()
//}
//
//composable(route = NavRoutes.Cart.route) {
//    Cart()
//}
//
//composable(route = NavRoutes.FilterCard.route) {
//    FilterCard()
//}
//
//composable(route = NavRoutes.OrderSuccess.route) {
//    OrderSuccess()
//}
//
//composable(route = NavRoutes.PaymentMethod.route) {
//    PaymentMethod()
//}
//
//composable(route = NavRoutes.WriteReview.route) {
//    WriteReview()
//}
//
//composable(route = NavRoutes.CartEmpty.route) {
//    CartEmpty()
//}
//
//composable(route = NavRoutes.Search.route) {
//    Search()
//}