package com.example.noteapp.data.local

import androidx.room.Entity

@Entity(tableName = "notes")
data class Note(
    val title: String,
    val content: String
)
