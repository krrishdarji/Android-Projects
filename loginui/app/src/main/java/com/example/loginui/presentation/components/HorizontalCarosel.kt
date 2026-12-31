package com.example.loginui.presentation.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.loginui.R

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun HorizontalCaresol()
{
    data class CarouselItem(val id : Int ,
                            @DrawableRes val imageresid : Int,
                            val contentDescription : String )

    val items  = listOf(
        CarouselItem(0, R.drawable.carousel_pic_1,"shopping lady"),
        CarouselItem(0, R.drawable.carousel_pic_2,"profile image"),
        CarouselItem(0, R.drawable.carousel_pic_3,"another profile image"),

    )
    val carouselstate =   rememberCarouselState { items.count() }
    HorizontalMultiBrowseCarousel(
        state = carouselstate,
        modifier = Modifier
            .width(412.dp)
            .height(221.dp),
        preferredItemWidth = 186.dp,
        itemSpacing = 8.dp,
        contentPadding = PaddingValues(horizontal = 16.dp)

    ){
            i ->

        Image(
            modifier = Modifier
                .height(205.dp)
                .clip(MaterialTheme.shapes.extraLarge),
            painter = painterResource(id = items[i].imageresid),
            contentDescription = items[i].contentDescription,
            contentScale = ContentScale.Crop
        )

    }

}
