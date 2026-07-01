package com.example.myapplication.data

data class Item(
    val id: String,
    val title: String,
    val description: String,
    val price: Double,
    val imageUrl: String? = null
)
