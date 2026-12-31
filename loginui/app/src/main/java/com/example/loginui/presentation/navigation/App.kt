package com.example.loginui.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.loginui.presentation.screens.HomeScreenUi
import com.example.loginui.presentation.screens.LoginScreenUi
import com.example.loginui.presentation.screens.SignUpScreenUi

@Composable
fun App(modifier: Modifier)
{
        val navController = rememberNavController()

        Box(modifier = Modifier.fillMaxSize())
        {
            NavHost(navController = navController, startDestination = Routes.LoginScreen)
            {
                composable<Routes.LoginScreen>
                {
                    LoginScreenUi(navController = navController)
                }
                composable<Routes.SignUpScreen>
                {
                    SignUpScreenUi(navController = navController)
                }
                composable<Routes.HomeScreen> {
                    HomeScreenUi(navController = navController)
                }
            }
        }
}
