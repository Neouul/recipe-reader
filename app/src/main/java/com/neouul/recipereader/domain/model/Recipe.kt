package com.neouul.recipereader.domain.model

data class Recipe(
    val id: Long,
    val name: String,
    val category: String,
    val imageUrl: String,
    val chef: String,
    val time: String,
    val rating: Double,
    val ingredients: String // JSON 형태의 문자열
)
