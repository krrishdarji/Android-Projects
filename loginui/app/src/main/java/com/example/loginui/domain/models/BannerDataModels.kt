package com.example.loginui.domain.models

data class BannerDataModels(
    val name : String = "",
    val image : String = "",
    val date : Long =  System.currentTimeMillis()
)