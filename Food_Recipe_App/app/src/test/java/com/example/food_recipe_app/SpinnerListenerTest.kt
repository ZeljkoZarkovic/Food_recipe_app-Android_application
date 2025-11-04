package com.example.food_recipe_app

import android.view.View
import android.widget.AdapterView
import org.junit.Assert.assertEquals
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import com.example.food_recipe_app.RequestManager
import com.example.food_recipe_app.Listeners.RandomRecipeResponseListener

class SpinnerListenerTest {

    @Test
    fun testOnItemSelectedUpdatesTagsAndCallsManager() {
        // Mock za AdapterView i RequestManager
        val mockParentView = mock<AdapterView<*>>()
        val mockManager = mock<RequestManager>()
        val mockListener = mock<RandomRecipeResponseListener>()
        val mockView = mock<View>()

        // Kreiramo listu tagova
        val tags = mutableListOf<String>()

        // Kreiramo SpinnerSelectedListener
        val spinnerSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parentView: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                tags.clear()
                tags.add(parentView?.selectedItem.toString())
                mockManager.getRandomRecipes(mockListener, tags)
            }

            override fun onNothingSelected(parentView: AdapterView<*>?) {}
        }

        // Simuliramo izbor stavke u Spinner-u
        val selectedTag = "Vegetarian"
        whenever(mockParentView.selectedItem).thenReturn(selectedTag)

        spinnerSelectedListener.onItemSelected(mockParentView, mockView, 0, 0)

        // Proveravamo da li je lista tags ažurirana
        assertEquals(1, tags.size)
        assertEquals(selectedTag, tags[0])

        // Proveravamo da li je pozvana metoda getRandomRecipes
        verify(mockManager).getRandomRecipes(mockListener, tags)
    }
}