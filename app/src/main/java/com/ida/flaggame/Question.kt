package com.ida.flaggame

data class Question(
    val country: String,
    val flag: Int,
    val options: List<String>,
    //R.drawable.img   - Int
)