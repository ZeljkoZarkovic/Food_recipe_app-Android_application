package com.example.food_recipe_app.Models

class SimilarRecipeResponse (
    val id: Long,
    val title: String,
    val imageType: String,
    val readyInMinutes: Long,
    val servings: Long,
    val sourceUrl: String
)