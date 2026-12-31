package com.example.loginui.presentation.screens

import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.loginui.R
import com.example.loginui.presentation.navigation.Routes
import kotlinx.coroutines.delay


@Composable
fun LoginScreenUi(modifier: Modifier = Modifier,navController: NavController){

    val images = listOf(
        R.drawable.img1,
        R.drawable.img2,
        R.drawable.img3,
        R.drawable.img4,
        R.drawable.img5
    )

    val pagerstate = rememberPagerState(pageCount = { images.size })

    LaunchedEffect(Unit) {
        while(true){
            delay(3000)
            val nextpage  = (pagerstate.currentPage + 1) % images.size
            pagerstate.animateScrollToPage(nextpage, animationSpec = tween(durationMillis = 900, easing = LinearOutSlowInEasing))
        }
    }

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally)
    {

        HorizontalPager(state = pagerstate , modifier = Modifier
            .fillMaxWidth()
            .height(500.dp)) {
                page -> Image(painter = painterResource(id = images[page]), modifier = Modifier.fillMaxSize(), contentScale = ContentScale.FillBounds, contentDescription = null)
        }

        Spacer(Modifier.height(20.dp))

        Text(text = "Log in or sign up", fontWeight = FontWeight.Bold, color = Color.Gray)

        var phone by remember { mutableStateOf("") }

        Row(verticalAlignment = Alignment.CenterVertically) {

            Text("\uD83C\uDDEE\uD83C\uDDF3", fontSize = 25.sp , modifier = Modifier.padding(20.dp))
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                placeholder = { Text("Enter Phone Number", color = Color.Gray) },
                leadingIcon = {
                    Text("+91", fontSize = 17.sp, fontWeight = FontWeight.Bold)
                } ,
                shape = RoundedCornerShape(10.dp),
                keyboardOptions = KeyboardOptions( keyboardType = KeyboardType.Phone),
                singleLine = true
            )
        }
        var onchecked by remember { mutableStateOf(false) }

        Row(verticalAlignment = Alignment.CenterVertically , modifier = Modifier.align(Alignment.Start)) {
            Spacer(Modifier.width(4.dp))
            Checkbox(checked = onchecked , onCheckedChange = {onchecked = it}, colors = CheckboxDefaults.colors(checkedColor =  Color.Red))
            Text("Remember my login for faster sign-in")
        }

        Button(onClick = { navController.navigate(Routes.HomeScreen)}, modifier = Modifier.fillMaxWidth().padding(20.dp).height(50.dp),shape = RoundedCornerShape(10.dp), colors = ButtonDefaults.buttonColors(
            Color(0xFFE8528E)
        )) {
            Text("LogIn", fontSize = 20.sp)
        }

        Row(verticalAlignment = Alignment.CenterVertically) { Image(painter = painterResource(id = R.drawable.google), contentDescription = null, modifier = Modifier.size(30.dp))
            Spacer(modifier = Modifier.width(20.dp))
            Image(painter = painterResource(id = R.drawable.email), contentDescription = null, modifier = Modifier.size(30.dp), contentScale = ContentScale.Crop)
        }

        Spacer(modifier = Modifier.height(10.dp))

        TextButton(onClick = { navController.navigate(Routes.SignUpScreen)}) {
            Text("you do't have any account?")
        }

        Spacer(modifier = Modifier.height(9.dp))

        Text("Terms of Service Privacy Policy  Content Policy", color = Color.Gray, fontWeight = FontWeight.Bold, fontSize = 13.sp, lineHeight = 20.sp)







    }


}
