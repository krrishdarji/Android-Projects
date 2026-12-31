package com.example.noteapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun NoteScreen(modifier: Modifier = Modifier){
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Add Note",
            style =MaterialTheme.typography.titleLarge
        )
        Spacer(modifier.height(12.dp))
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(17.dp)

        )
        Spacer(modifier.height(12.dp))
        OutlinedTextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("content", textAlign = TextAlign.End) },
            modifier = Modifier.fillMaxWidth().height(150.dp),
            singleLine = true,
            shape = RoundedCornerShape(17.dp),
            maxLines = 3

        )
        Spacer(modifier.height(50.dp))
        Button(onClick = {},modifier = Modifier.fillMaxWidth()) {
            Text(text = "Add")
        }
        Text("your notes", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier.height(12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), userScrollEnabled = true) {
            items(5) {
                Surface (modifier = Modifier.fillMaxWidth().clickable{}, color = Color.Gray.copy(alpha = 0.25f), shape = RoundedCornerShape(15.dp))
                     {  Column(modifier = Modifier.padding(16.dp)){
                         Text("title from db", style = MaterialTheme.typography.titleMedium)
                         Spacer(modifier.height(12.dp))
                         Text("content from db", style = MaterialTheme.typography.titleMedium)}

                     }
                }
            }
        }
        }
