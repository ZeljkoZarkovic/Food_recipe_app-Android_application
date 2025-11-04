package com.example.food_recipe_app.Listeners

import androidx.core.app.NotificationCompat.MessagingStyle.Message
import com.example.food_recipe_app.Models.InstructionsResponse

interface InstructionsListener {
    fun didFetch(response: List<InstructionsResponse>, message: String)
    fun didError(message: String)
}