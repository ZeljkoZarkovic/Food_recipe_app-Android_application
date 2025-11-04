package com.example.food_recipe_app.Models

class Step (
    val number: Long,
    val step: String,
    val ingredients: List<Ingredient>,
    val equipment: List<Equipment>,
    val length: Length?,
)