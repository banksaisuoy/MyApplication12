package com.example.myapplication

import java.io.Serializable

data class Destination(
    val id: Int,
    val name: String,
    val description: String,
    val rating: Float,
    val colorString: String // We use a color to mock a breathtaking image for UI
) : Serializable
