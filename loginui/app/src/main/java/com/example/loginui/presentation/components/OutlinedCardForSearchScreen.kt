package com.example.loginui.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Preview
@Composable
fun OutlinedCardForSearchScreen()
{
    OutlinedCard(shape = RoundedCornerShape(24.dp),border = BorderStroke(2.dp, Color.Cyan),elevation = CardDefaults.outlinedCardElevation(
            defaultElevation = 10.dp
            ),
    )
    {
        Text(
            text = "product",
            fontSize = 14.sp,
            modifier = Modifier.padding(8.dp)
        )
    }
}