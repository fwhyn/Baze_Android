package com.fwhyn.app.deandro.feature.presentation.learnnav

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navigation

object Routes {
    // Group Auth
    const val AUTH = "auth"
    const val LOGIN = "login"
    const val REGISTER = "register"

    // Group Main
    const val MAIN = "main"
    const val HOME = "home"
    const val PROFILE = "profile"
    const val DETAIL = "detail/{productId}"
    fun detail(id: Int) = "detail/$id"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute == Routes.HOME || currentRoute == Routes.PROFILE

    fun goToTab(route: String) {
        navController.navigate(route) {
            popUpTo(Routes.MAIN) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentRoute == Routes.HOME,
                        onClick = { goToTab(Routes.HOME) },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Home"
                            )
                        },
                        label = {
                            Text(text = "Home")
                        }
                    )

                    NavigationBarItem(
                        selected = currentRoute == Routes.PROFILE,
                        onClick = { goToTab(Routes.PROFILE) },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Profile"
                            )
                        },
                        label = {
                            Text(text = "Profile")
                        }
                    )

                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.AUTH,
            modifier = androidx.compose.ui.Modifier.padding(innerPadding)
        ) {
            navigation(
                startDestination = Routes.LOGIN,
                route = Routes.AUTH
            ) {
                composable(Routes.LOGIN) {
                    LoginScreen(
                        onLoginSuccess = {
                            navController.navigate(Routes.MAIN) {
                                popUpTo(Routes.AUTH) {
                                    inclusive = true
                                }
                            }
                        },
                        onRegisterClick = {
                            navController.navigate(Routes.REGISTER)
                        }
                    )
                }
                composable(Routes.REGISTER) {
                    RegisterScreen(
                        onRegisterSuccess = {
                            navController.navigate(Routes.MAIN) {
                                popUpTo(Routes.AUTH) {
                                    inclusive = true
                                }
                            }
                        }
                    )
                }

            }
            navigation(
                startDestination = Routes.HOME,
                route = Routes.MAIN
            ) {
                composable(Routes.HOME) {
                    HomeScreen(
                        onProductClick = { id ->
                            navController.navigate(Routes.detail(id))
                        }
                    )
                }
                composable(
                    route = Routes.DETAIL,
                    arguments = listOf(
                        navArgument("productId") {
                            type = NavType.IntType
                        }
                    )
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getInt("productId") ?: 0
                    DetailScreen(
                        productId = id,
                        onBack = {
                            navController.popBackStack()
                        }
                    )
                }
                composable(Routes.PROFILE) {
                    ProfileScreen()
                }
            }
        }

    }

//    NavHost(
//        navController = navController,
//        startDestination = Routes.AUTH
//    ) {
//        navigation(
//            startDestination = Routes.LOGIN,
//            route = Routes.AUTH
//        ) {
//            composable(Routes.LOGIN) {
//                LoginScreen(
//                    onLoginSuccess = {
//                        navController.navigate(Routes.MAIN) {
//                            popUpTo(Routes.AUTH) {
//                                inclusive = true
//                            }
//                        }
//                    },
//                    onRegisterClick = {
//                        navController.navigate(Routes.REGISTER)
//                    }
//                )
//            }
//            composable(Routes.REGISTER) {
//                RegisterScreen(
//                    onRegisterSuccess = {
//                        navController.navigate(Routes.MAIN) {
//                            popUpTo(Routes.AUTH) {
//                                inclusive = true
//                            }
//                        }
//                    }
//                )
//            }
//
//        }
//        navigation(
//            startDestination = Routes.HOME,
//            route = Routes.MAIN
//        ) {
//            composable(Routes.HOME) {
//                HomeScreen(
//                    onProductClick = { id ->
//                        navController.navigate(Routes.detail(id))
//                    }
//                )
//            }
//            composable(
//                route = Routes.DETAIL,
//                arguments = listOf(
//                    navArgument("productId") {
//                        type = NavType.IntType
//                    }
//                )
//            ) { backStackEntry ->
//                val id = backStackEntry.arguments?.getInt("productId") ?: 0
//                DetailScreen(
//                    productId = id,
//                    onBack = {
//                        navController.popBackStack()
//                    }
//                )
//            }
//            composable(Routes.PROFILE) {
//                ProfileScreen()
//            }
//        }
//    }
}