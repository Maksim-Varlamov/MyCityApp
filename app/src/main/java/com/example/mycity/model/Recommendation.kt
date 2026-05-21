package com.example.mycity.model

data class Recommendation(
    val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val imageResId: Int,
    val detailImageResId: Int
)