@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.loginui.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.loginui.R

@ExperimentalMaterial3Api
@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun TopAppBar()
{
    @Composable
    fun TopBarComponent(){
        androidx.compose.material3.TopAppBar(
            modifier = Modifier.fillMaxWidth().background(color = Color.White),
            title = {
                Column(verticalArrangement = Arrangement.Center) {
                    Text(
                        text = "Hello,",
                        color = Color.Black,
                        fontSize = 14.sp, lineHeight = 16.sp
                    )
                    Text(
                        text = "Himanshu",
                        color = Color.Black,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold, lineHeight = 16.sp
                    )
                }
            },
            navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(
                        painter = painterResource(R.drawable.profile),
                        tint = Color.Unspecified,
                        contentDescription = "Navigate to Profile Screen",
                        modifier = Modifier.size(34.dp)
                    )
                }
            },
            actions = {
                IconButton(onClick = {}) {
                    Icon(
                        painter = painterResource(R.drawable.heart),
                        contentDescription = "Favourite",
                        modifier = Modifier.size(22.dp)
                    )
                }
                IconButton(onClick = {}) {
                    Icon(
                        painter = painterResource(R.drawable.bellicon),
                        contentDescription = "Notification",
                        modifier = Modifier.size(22.dp)
                    )
                }
                IconButton(onClick = {}) {
                    Icon(
                        painter = painterResource(R.drawable.cart),
                        contentDescription = "Cart",
                        modifier = Modifier.size(22.dp)
                    )
                }
            },
        )
    }

}