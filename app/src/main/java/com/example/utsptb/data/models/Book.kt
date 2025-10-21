package com.example.utsptb.data.models

import androidx.annotation.DrawableRes

class Book (
    val id: String,
    val title: String,
    val author: String,
    val description: String,
    @DrawableRes val imageRes: Int,
    val isFavorite: Boolean = false,
)