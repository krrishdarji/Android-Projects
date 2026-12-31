package com.example.loginui.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.loginui.R

@Preview(showBackground = true)
@Composable
fun CategoryProductCard(){
    Card(modifier = Modifier.width(100.dp), elevation = CardDefaults.cardElevation(110.dp)) {
        Column(modifier = Modifier.fillMaxSize().background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally
            ) {
            Image(
                painter = painterResource(id = R.drawable.google),
                modifier = Modifier.clip(shape = CircleShape).size(60.dp),
                contentDescription = "product image",
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text("product category", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Medium)

        }

    }
}