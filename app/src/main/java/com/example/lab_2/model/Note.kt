package com.example.lab_2.model

data class Note(
    val id: Int,
    val text: String,
    val time: String,
    val language: String = "unknown"
)