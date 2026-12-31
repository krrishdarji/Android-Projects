package com.example.insta_profile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.insta_profile.ui.theme.Insta_profileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Insta_profileTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), topBar = { TopAppBar() }) { innerPadding ->
                    Screen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TopAppBar() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
    ) {
        Image(
            painter = painterResource(id = R.drawable.insta_plus),
            contentDescription = null,
            modifier = Modifier.weight(1f),
            contentScale = ContentScale.Fit
        )
        Spacer(modifier = Modifier.width(5.dp))
        Image(
            painter = painterResource(id = R.drawable.insta_lock),
            contentDescription = null,
            modifier = Modifier
                .weight(1f)
                .width(1.dp),
            contentScale = ContentScale.Fit
        )
        Text(text = "kd___0777", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Image(
            painter = painterResource(id = R.drawable.insta_thread),
            contentDescription = null,
            modifier = Modifier.weight(1f),
            contentScale = ContentScale.Fit
        )
        Image(
            painter = painterResource(id = R.drawable.insta_menu),
            contentDescription = null,
            modifier = Modifier.weight(1f),
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
@Preview(showBackground = true)
fun Screen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().background(Color.White)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            RoundImage(
                image = painterResource(id = R.drawable.insta_profile),
                modifier = Modifier
                    .size(100.dp)
                    .weight(3f)
            )
            userinfopanel(modifier = Modifier.weight(7f))
        }
    }
}

@Composable
fun RoundImage(image: Painter, modifier: Modifier = Modifier) {
    Image(
        painter = image, contentDescription = null, modifier = modifier
            .aspectRatio(1f, matchHeightConstraintsFirst = true)
            .border(width = 1.dp, color = Color.LightGray, shape = CircleShape)
            .padding(3.dp)
            .clip(shape = CircleShape)
    )
}
@Composable
fun userinfopanel(modifier: Modifier = Modifier){
    UserInfo(value = 0, string = "Posts")
    Spacer(modifier = Modifier.width(30.dp))
    UserInfo(value = 75, string = "followers")
    Spacer(modifier = Modifier.width(30.dp))
    UserInfo(value = 143, string = "following")
    Spacer(modifier = Modifier.width(10.dp))
}

@Composable
fun UserInfo(value: Int, string: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = value.toString(), fontWeight = FontWeight.Bold, fontSize = 15.sp, textAlign = TextAlign.Start)
        Text(text = string, fontSize = 10.sp)
    }
}
