package com.example.loginui.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.loginui.presentation.navigation.Routes

@Composable
fun SignUpScreenUi(navController: NavController){
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().background(Color.White) , horizontalAlignment = Alignment.CenterHorizontally)
    {
        Spacer(modifier = Modifier.height(25.dp))
        Text(
            text = "Welcome To Meesho\nAre You New?\nThen SignUp Here....",
            fontWeight = FontWeight.Medium,
            color = Color(0xFFEC88AF),
            fontSize = 25.sp,
            lineHeight = 27.sp, // control spacing here
            modifier = Modifier.padding(15.dp).align(Alignment.Start)
        )
        Spacer(modifier = Modifier.height(35.dp))
        OutlinedTextField(
            value = name,
            onValueChange = {name = it } ,
            placeholder = { Text("Enter your full name", fontWeight = FontWeight.Light)},
            keyboardOptions = KeyboardOptions( imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 15.dp),
            shape = RoundedCornerShape(12.dp),
            colors =  OutlinedTextFieldDefaults.colors(unfocusedBorderColor = Color(0xFFEC88AF))
        )
        Spacer(modifier = Modifier.height(25.dp))
        OutlinedTextField(
            value = email,
            onValueChange = {email = it } ,
            placeholder = { Text("Enter your Email", fontWeight = FontWeight.Light)},
            keyboardOptions =KeyboardOptions( imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 15.dp),
            shape = RoundedCornerShape(12.dp),
            colors =  OutlinedTextFieldDefaults.colors(unfocusedBorderColor = Color(0xFFEC88AF))
        )
        Spacer(modifier = Modifier.height(25.dp))
        OutlinedTextField(
            value = password,
            onValueChange = {password = it } ,
            placeholder = { Text("Enter your password", fontWeight = FontWeight.Light)},
            keyboardOptions = KeyboardOptions( imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 15.dp),
            shape = RoundedCornerShape(12.dp),
            colors =  OutlinedTextFieldDefaults.colors(unfocusedBorderColor = Color(0xFFEC88AF)),
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(modifier = Modifier.height(50.dp))
        Button(colors =  ButtonDefaults.buttonColors(Color(0xFFEC88AF)),
            onClick = {navController.navigate(Routes.LoginScreen)},
            modifier = Modifier.fillMaxWidth().padding(horizontal = 50.dp).height(50.dp)
        )
        {
            Text("SignUp", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

    }
}