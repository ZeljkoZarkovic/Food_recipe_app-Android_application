package com.example.food_recipe_app

import com.example.food_recipe_app.Listeners.RandomRecipeResponseListener
import com.example.food_recipe_app.Models.RandomRecipeApiResponse
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import android.content.Context


class RequestManagerTest {
    private lateinit var mockWebServer: MockWebServer
    private lateinit var requestManager: RequestManager
    private lateinit var mockContext: Context
    private val dummyApiKey = "1164369dd7404f9f80f3ecb2d9875e2a"

    @Before
    fun setUp() {
        // MockWebServer za simulaciju API odgovora
        mockWebServer = MockWebServer()
        mockWebServer.start()

        //Kreiranje laznog konteksta
        mockContext = Mockito.mock(Context::class.java)
        Mockito.`when`(mockContext.getString(Mockito.anyInt())).thenReturn(dummyApiKey)

        //Kreiranje RequesManager instance sa MockWebServer baznim URL-om
        val retrofit = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        requestManager = RequestManager(mockContext)
    }

    @After
    fun tearDown() {
        mockWebServer.shutdown()
    }

    @Test
    fun testGetRandomRecipes_SuccessfulResponse() {
        //Simulacija uspesnog API odgovora
        val jsonResponse = """
        {
            "recipes": [
            {
                "id": 1,
                "title": "Test Recipe",
                "image": "test_image_url"
            }
            ]
        }
        """.trimIndent()

        mockWebServer.enqueue(
            MockResponse()
                .setResponseCode(200)
                .setBody(jsonResponse)
        )

        val listener = object : RandomRecipeResponseListener {
            override fun didFetch(response: RandomRecipeApiResponse, message: String) {
                //Provera da li je odgovor ispravan
                assertEquals(1, response.recipes.size)
                assertEquals("Test Recipe", response.recipes[0].title)
            }

            override fun didError(message: String) {
                throw AssertionError("Test failed: $message")
            }

        }
        //Pozvanje metode za testiranje
        requestManager.getRandomRecipes(listener, listOf("Vegan"))
    }

    @Test
    fun testGetRandomRecipes_FailedResponse() {
        //Simulacija neuspesnog API odgovora
        mockWebServer.enqueue(
            MockResponse()
                .setResponseCode(400)
                .setBody("{\"status\": \"failure\"}")
        )

        val listener = object : RandomRecipeResponseListener {
            override fun didFetch(response: RandomRecipeApiResponse, message: String) {
                throw AssertionError("Test failed!")
            }

            override fun didError(message: String) {
                assertEquals("HTTP 400 Client Error", message)
            }
        }

        //Pozivanje metode za testiranje
        requestManager.getRandomRecipes(listener, listOf("Vegan"))
    }
}