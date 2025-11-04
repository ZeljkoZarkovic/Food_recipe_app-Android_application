package com.example.food_recipe_app.Listeners

import com.example.food_recipe_app.Models.SimilarRecipeResponse

interface SimilarRecipesListener {
    fun didFetch(response: List<SimilarRecipeResponse>, message: String)
    fun didError(message: String)
}