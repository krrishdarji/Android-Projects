package com.example.loginui.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.VIEW_MODEL_STORE_OWNER_KEY
import com.example.loginui.R
@Composable
fun DetailedProductCard()
{
    Card(modifier = Modifier.background(Color.White),shape = RoundedCornerShape(0.dp)) {
        Column(modifier = Modifier.fillMaxWidth().background(Color.White)) {
            Box(modifier = Modifier.fillMaxWidth()){
                Image(painter = painterResource(id = R.drawable.google), contentDescription = null)
                IconButton(onClick = {}, modifier = Modifier.background(Color.Gray, shape = CircleShape).align(Alignment.TopEnd)) {
                    Icon(     imageVector = Icons.Filled.Favorite,
                        contentDescription = "Favorite")
                }
            }
        }
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp)) {
            Text("productname", color = Color.DarkGray, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(6.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                Text("discountedprice", color = Color.Black, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text("productprice", fontSize = 14.sp, color = Color.Gray, textDecoration = TextDecoration.LineThrough)
                Spacer(modifier = Modifier.width(4.dp))
                Text("discount", color = Color.DarkGray, fontSize = 14.sp)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Box(modifier = Modifier.background(color = Color.Green.copy(0.2f))){
                Row(modifier = Modifier.padding(1.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("discountapplied", fontSize = 10.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(imageVector = Icons.Filled.Favorite, contentDescription = null, modifier = Modifier.size(8.dp))
                }

            }
            Spacer(modifier = Modifier.height(6.dp))
            Text("Free delivery", fontSize = 12.sp)
            Spacer(modifier = Modifier.height(6.dp))

                Card(modifier = Modifier.size(height = 25.dp, width = 140.dp), shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(Color.Green.copy(0.2f)))
                {
                    Row(modifier = Modifier.fillMaxWidth().padding(4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically)
                    {
                        Text("rating", fontWeight = FontWeight.SemiBold, fontSize = 12.sp, color = Color.White)
                        Icon(imageVector = Icons.Filled.Star, modifier = Modifier.size(10.dp), tint = Color.White, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("ratingcount", fontWeight = FontWeight.Light, fontSize = 14.sp)
                    }
                }



        }
    }
}