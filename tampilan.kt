package com.example.myapplication.model

data class task(
    val title: String,
    val duration: String,
    val image: Int,
    val isDone: Boolean = false
)