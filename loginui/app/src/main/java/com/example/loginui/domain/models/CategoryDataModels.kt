package com.example.loginui.domain.models

data class CategoryDataModels(
    var name : String = "",
    val date : Long = System.currentTimeMillis() ,
    var createdBy : String = "",
    var CategoryImage : String =""

)
