package com.example.food_recipe_app

import android.widget.SearchView
import com.example.food_recipe_app.Listeners.RandomRecipeResponseListener
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify

class SearchViewUnitTest {
    @Test
    fun testOnQueryTextSubmitCallManager() {
        // Kreiramo mock za RequestManager i RandomRecipeResponseListener
        val mockManager = mock<RequestManager>()
        val mockListener = mock<RandomRecipeResponseListener>()
        val tags = mutableListOf<String>()

        // Postavljamo OnQueryTextListener
        val listener = object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                tags.clear()
                query?.let { tags.add(it) }
                mockManager.getRandomRecipes(mockListener, tags)
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean = false
        }

        listener.onQueryTextSubmit("Pasta")

        assertEquals(1, tags.size)
        assertEquals("Pasta", tags[0])
        verify(mockManager).getRandomRecipes(mockListener, tags)
    }

    @Test
    fun testOnQueryTextChange() {
        val listener = object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = true
            override fun onQueryTextChange(query: String?): Boolean = false
        }

        assertFalse(listener.onQueryTextChange("New query"))
    }
}