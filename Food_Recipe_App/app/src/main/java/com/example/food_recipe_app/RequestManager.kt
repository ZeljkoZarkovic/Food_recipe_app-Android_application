package com.example.food_recipe_app

import android.content.Context
import android.util.EventLogTags
import com.example.food_recipe_app.Listeners.InstructionsListener
import com.example.food_recipe_app.Listeners.RandomRecipeResponseListener
import com.example.food_recipe_app.Listeners.RecipeDetailsListener
import com.example.food_recipe_app.Listeners.SimilarRecipesListener
import com.example.food_recipe_app.Models.InstructionsResponse
import com.example.food_recipe_app.Models.RandomRecipeApiResponse
import com.example.food_recipe_app.Models.RecipeDetailsResponse
import com.example.food_recipe_app.Models.SimilarRecipeResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Query
import retrofit2.http.GET
import retrofit2.Callback
import retrofit2.http.Path

class RequestManager(private val context: Context) {

    //Retrofit instanca za interakciju sa API-jem
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://api.spoonacular.com")
        //Konverter JSON odgovora u objekte
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    //Upravljanje API zahtevima
    class RequestManager(context: Context) {
        private val context: Context = context
    }

    //Random dobavljanje recepata putem API-ja
    fun getRandomRecipes(listener: RandomRecipeResponseListener, tags: List<String>) {
        val callRandomRecipes = retrofit.create(CallRandomRecipes::class.java)
        val call = callRandomRecipes.callRandomRecipe(context.getString(R.string.app_key), "10", tags)

        //Asinhroni poziv ka API-ju
        call.enqueue(object : Callback<RandomRecipeApiResponse> {
            //Izvrsava se kada API uspesno odgovori
            override fun onResponse(call: Call<RandomRecipeApiResponse>, response: Response<RandomRecipeApiResponse>) {
                if (!response.isSuccessful) {
                    listener.didError(response.message())
                    return
                }
                listener.didFetch(response.body()!!, response.message())
            }

            //U slucaju neuspesnog api poziva
            override fun onFailure(call: Call<RandomRecipeApiResponse>, t: Throwable) {
                listener.didError(t.message ?: "Unkown error")
            }
        })
    }

    //Funkcija koja poziva API za dobijanje detalja o receptu
    fun getRecipeDetails(listener: RecipeDetailsListener, id: Int) {
        val callRecipeDetails = retrofit.create(CallRecipeDetails::class.java)
        val call = callRecipeDetails.callRecipeDetails(id, context.getString(R.string.app_key))

        //Asinhroni poziv na API
        call.enqueue(object : Callback<RecipeDetailsResponse> {
            //Kada dobijemo odgovor sa servera
            override fun onResponse(
                call: Call<RecipeDetailsResponse>,
                response: Response<RecipeDetailsResponse>
            ) {
                //Ako odgovor nije uspesan
                if(!response.isSuccessful) {
                    listener.didError(response.message())
                    return
                }
                //Provera da li je telo odgovora null pre nego sto ga prosledimo
                response.body()?.let {
                    listener.didFetch(it, response.message())
                } ?: run {
                    listener.didError("Response body is null")
                }
            }
            //Ako dodje do greske prilikom poziva
            override fun onFailure(call: Call<RecipeDetailsResponse>, t: Throwable) {
                listener.didError(t.message ?: "Unknown error")
            }
        })
    }

    // Funkcija za preuzimanje sličnih recepata
    fun getSimilarRecipes(listener: SimilarRecipesListener, id: Int) {
        // Kreiranje Retrofit poziva za slične recepte
        val callSimilarRecipes = retrofit.create(CallSimilarRecipes::class.java)
        // Definisanje poziva sa parametrima (id recepta, broj rezultata, API ključ)
        val call: Call<List<SimilarRecipeResponse>> = callSimilarRecipes.callSimilarRecipe(id, "4", context.getString(R.string.app_key))
        call.enqueue(object : Callback<List<SimilarRecipeResponse>>{
            // Metoda koja se poziva kada je odgovor uspešan
            override fun onResponse(
                call: Call<List<SimilarRecipeResponse>>,
                response: Response<List<SimilarRecipeResponse>>
            ) {
                // Provera da li je odgovor uspešan
                if(!response.isSuccessful) {
                    listener.didError(response.message())
                    return
                }
                // Ako je odgovor uspešan, prosleđujemo telo odgovora listener-u
                response.body()?.let {
                    listener.didFetch(it, response.message())
                } ?: run {
                    // Ako telo odgovora nije null, pozivamo onError sa odgovarajućom porukom
                    listener.didError("Response body is null")
                }
            }

            // Metoda koja se poziva ako dođe do greške pri povezivanju
            override fun onFailure(call: Call<List<SimilarRecipeResponse>>, t: Throwable) {
                listener.didError(t.message ?: "Unknown error")
            }

        })
    }

    // Funkcija za preuzimanje instrukcija recepta sa API-ja
    fun getInstructions(listener: InstructionsListener, id: Int) {
        val callInstructions = retrofit.create(CallInstructions::class.java)
        val call: Call<List<InstructionsResponse>> = callInstructions.callInstructions(id, context.getString(R.string.app_key))
        // Pokretanje asinhronog API poziva
        call.enqueue(object : Callback<List<InstructionsResponse>> {
            // Obrada odgovora sa servera
            override fun onResponse(
                call: Call<List<InstructionsResponse>>,
                response: Response<List<InstructionsResponse>>
            ) {
                // Proveravamo da li je odgovor uspešan
                if(!response.isSuccessful) {
                    listener.didError(response.message())
                    return
                }
                // Ako je telo odgovora validno, šaljemo podatke listener-u
                response.body()?.let {
                    listener.didFetch(it, response.message())
                } ?: run {
                    listener.didError("Response body is null")
                }
            }
            // Obrada greške pri neuspelom API pozivu
            override fun onFailure(call: Call<List<InstructionsResponse>>, t: Throwable) {
                listener.didError(t.message ?: "Unknown error")
            }

        })
    }

    //Interface za definisanje API poziva
    private interface CallRandomRecipes {
        @GET("recipes/random")
        fun callRandomRecipe(
            @Query("apiKey") apiKey: String,
            @Query("number") number: String,
            @Query("include-tags") tags: List<String>
        ): Call<RandomRecipeApiResponse>
    }

    //Interface za poziv API-ja koji vraca detalje o receptu
    private interface CallRecipeDetails {
        @GET("recipes/{id}/information")
        fun callRecipeDetails(
            @Path("id") id: Int,
            @Query("apiKey") apiKey: String
        ): Call<RecipeDetailsResponse>
    }

    // Interfejs za Retrofit poziv za preuzimanje sličnih recepata
    private interface CallSimilarRecipes {
        @GET("recipes/{id}/similar")
        fun callSimilarRecipe(
            @Path("id") id: Int,
            @Query("number") number: String,
            @Query("apiKey") apiKey: String
        ): Call<List<SimilarRecipeResponse>>
    }

    // Retrofit interfejs za API pozive
    private interface CallInstructions {
        @GET("recipes/{id}/analyzedInstructions")
        fun callInstructions (
            @Path("id") id: Int,
            @Query("apiKey") apiKey: String
        ): Call<List<InstructionsResponse>>
    }
}