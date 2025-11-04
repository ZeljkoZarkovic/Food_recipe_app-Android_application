package com.example.food_recipe_app.Listeners

import com.example.food_recipe_app.Models.RecipeDetailsResponse

interface RecipeDetailsListener {
    fun didFetch(response: RecipeDetailsResponse, message: String)
    fun didError(message: String)
}