package com.example.recipebook.data.remote.dto

data class MealDto(
    val id: String,
    val title: String,
    val category: String,
    val instructions: String,
    val imageUrl: String,
    val ingredients: List<String>
)