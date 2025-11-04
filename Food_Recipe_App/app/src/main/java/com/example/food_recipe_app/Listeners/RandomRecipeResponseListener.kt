package com.example.food_recipe_app.Listeners

import com.example.food_recipe_app.Models.RandomRecipeApiResponse

//Upravljanje odgovorima API poziva
interface RandomRecipeResponseListener {
    fun didFetch(response: RandomRecipeApiResponse, message: String)
    fun didError(message: String)
}