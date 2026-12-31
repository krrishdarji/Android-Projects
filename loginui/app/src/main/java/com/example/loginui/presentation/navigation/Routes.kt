package com.example.loginui.presentation.navigation
import kotlinx.serialization.Serializable

sealed class Routes {
    @Serializable
    object LoginScreen

   @Serializable
    object  SignUpScreen

   @Serializable
    object  HomeScreen
}