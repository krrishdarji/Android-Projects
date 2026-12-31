package com.example.instaramui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.instaramui.ui.theme.InstaramuiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InstaramuiTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = { MyBottomAppBar() },
        topBar = { MyTopAppBar() }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            // Screen content here
        }
    }
}

@Composable
fun MyBottomAppBar() {
    BottomAppBar(modifier = Modifier.height(60.dp), containerColor = Color.White) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(painter = painterResource(id = R.drawable.insta_home), contentDescription = "Home", modifier = Modifier.fillMaxHeight().clickable {  }.weight(1f), contentScale = ContentScale.Fit)
            Image(painter = painterResource(id = R.drawable.insta_reels), contentDescription = "Reels", modifier = Modifier.fillMaxHeight().clickable {  }.weight(1f), contentScale = ContentScale.Fit)
            Image(painter = painterResource(id = R.drawable.insta_sent), contentDescription = "Messages", modifier = Modifier.fillMaxHeight().clickable {  }.weight(1f), contentScale = ContentScale.Fit)
            Image(painter = painterResource(id = R.drawable.insta_search), contentDescription = "Search", modifier = Modifier.fillMaxHeight().clickable {  }.weight(1f), contentScale = ContentScale.Fit)
            Image(painter = painterResource(id = R.drawable.insta_profile), contentDescription = "Profile", modifier = Modifier.fillMaxHeight().clickable {  }.weight(1f), contentScale = ContentScale.Fit)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar() {
    CenterAlignedTopAppBar(
        title = {
            Text(
                "Instagram",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
            )
        },
        actions = {
            Image(
                painter = painterResource(id = R.drawable.insta_sent),
                contentDescription = "Messages",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        )
    )
}


@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    InstaramuiTheme {
        MainScreen()
    }
}
