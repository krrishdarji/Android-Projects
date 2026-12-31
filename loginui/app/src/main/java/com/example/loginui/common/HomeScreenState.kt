package com.example.loginui.common

import com.example.loginui.domain.models.BannerDataModels
import com.example.loginui.domain.models.CategoryDataModels
import com.example.loginui.domain.models.ProductDataModels

data class HomeScreenState(
    val isLoading :Boolean = true,
    val errorMessage : String ?= null,
    val categories :List<CategoryDataModels>? = null,
    val products : List<ProductDataModels>? = null,
    val banners : List<BannerDataModels>? = null
)