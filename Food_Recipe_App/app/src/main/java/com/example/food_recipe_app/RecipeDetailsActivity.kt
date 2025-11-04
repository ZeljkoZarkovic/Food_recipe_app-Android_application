package com.example.food_recipe_app

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.food_recipe_app.Adapters.IngredientsAdapter
import com.example.food_recipe_app.Adapters.InstructionsAdapter
import com.example.food_recipe_app.Adapters.SimilarRecipeAdapter
import com.example.food_recipe_app.Listeners.InstructionsListener
import com.example.food_recipe_app.Listeners.RecipeClickListener
import com.example.food_recipe_app.Listeners.RecipeDetailsListener
import com.example.food_recipe_app.Listeners.SimilarRecipesListener
import com.example.food_recipe_app.Models.InstructionsResponse
import com.example.food_recipe_app.Models.RecipeDetailsResponse
import com.example.food_recipe_app.Models.SimilarRecipeResponse
import com.squareup.picasso.Picasso

class RecipeDetailsActivity : AppCompatActivity() {
    //Varijable za UI komponente
    var id: Int = 0
    private lateinit var textView_meal_name: TextView
    private lateinit var textView_meal_source: TextView
    private lateinit var textView_meal_summary: TextView
    private lateinit var imageView_meal_image: ImageView
    private lateinit var recycler_meal_ingredients: RecyclerView
    private lateinit var manager: RequestManager
    private lateinit var dialog: ProgressDialog
    private lateinit var ingredientsAdapter: IngredientsAdapter
    private lateinit var recycler_meal_similar: RecyclerView
    private lateinit var similarRecipeAdapter: SimilarRecipeAdapter
    private lateinit var recycler_meal_instructions: RecyclerView
    private lateinit var instructionsAdapter: InstructionsAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recipe_details)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViews()     //Metoda za pronalazenje UI komponenti

        // Preuzima ID recepta iz Intent-a, ako nije validan, koristi 0 kao podrazumevanu vrednost
        id = intent.getStringExtra("id")?.toIntOrNull() ?: 0 //Ako nije broj, dodeljuje se nula
        manager = RequestManager(this)      // Inicijalizuje RequestManager za slanje zahteva
        manager.getRecipeDetails(recipeDetailsListener, id)     // Poziva metod za učitavanje detalja recepta sa servera
        manager.getSimilarRecipes(similarRecipesListener, id)
        manager.getInstructions(instructionsListener, id)
        dialog = ProgressDialog(this)       // Kreira dijalog za učitavanje
        dialog.setTitle("Loading Details...")
        dialog.show()
    }

    private fun findViews() {
        // Pronalazi UI komponente iz layout-a i dodeljuje ih odgovarajućim varijablama
        textView_meal_name = findViewById(R.id.textView_meal_name)
        textView_meal_source = findViewById(R.id.textView_meal_source)
        textView_meal_summary = findViewById(R.id.textView_meal_summary)
        imageView_meal_image = findViewById(R.id.imageView_meal_image)
        recycler_meal_ingredients = findViewById(R.id.recycler_meal_ingredients)
        recycler_meal_similar = findViewById(R.id.recycler_meal_similar)
        recycler_meal_instructions = findViewById(R.id.recycler_meal_instructions)
    }

    // Listener za rezultate sa servera
    private val recipeDetailsListener = object : RecipeDetailsListener {
        override fun didFetch(response: RecipeDetailsResponse, message: String) {
            dialog.dismiss()
            // Postavlja dobijene podatke u odgovarajuće UI komponente
            textView_meal_name.text = response.title
            textView_meal_source.text = response.sourceName
            textView_meal_summary.text = response.summary
            Picasso.get().load(response.image).into(imageView_meal_image)

            // Podesava RecyclerView za sastojke
            recycler_meal_ingredients.setHasFixedSize(true)     // Ubrzava prikaz ako se veličina RecyclerView-a ne menja
            recycler_meal_ingredients.layoutManager = LinearLayoutManager(this@RecipeDetailsActivity, LinearLayoutManager.HORIZONTAL, false)
            ingredientsAdapter = IngredientsAdapter(this@RecipeDetailsActivity, response.extendedIngredients)       // Kreira adapter sa sastojcima
            recycler_meal_ingredients.adapter = ingredientsAdapter      // Postavlja adapter za RecyclerView
        }

        // Ako se dogodi greška pri učitavanju podataka
        override fun didError(message: String) {
            Toast.makeText(this@RecipeDetailsActivity, message, Toast.LENGTH_SHORT).show()
        }
    }

    private val similarRecipesListener = object : SimilarRecipesListener {
        // Metoda koja se poziva kada su podaci uspešno preuzeti
        override fun didFetch(response: List<SimilarRecipeResponse>, message: String) {
            recycler_meal_similar.setHasFixedSize(true)     // Postavljanje RecyclerView-a sa fiksnim veličinama stavki
            recycler_meal_similar.layoutManager = LinearLayoutManager(this@RecipeDetailsActivity,LinearLayoutManager.HORIZONTAL, false)     // Postavljanje layout menadžera za horizontalni prikaz
            similarRecipeAdapter = SimilarRecipeAdapter(this@RecipeDetailsActivity, response, recipeClickListener)      // Kreiranje adaptera sa preuzetim podacima i listener-om za klik
            recycler_meal_similar.adapter = similarRecipeAdapter        // Povezivanje adaptera sa RecyclerView-om
        }

        // Metoda koja se poziva u slučaju greške
        override fun didError(message: String) {
            Toast.makeText(this@RecipeDetailsActivity, message, Toast.LENGTH_SHORT).show()
        }

    }

    // Listener za klik na recept
    private val recipeClickListener = object : RecipeClickListener {
        override fun onRecipeClicked(id: String) {
            // Pokretanje nove aktivnosti sa ID-em klikanog recepta
            startActivity(Intent(this@RecipeDetailsActivity, RecipeDetailsActivity::class.java).putExtra("id", id))
        }
    }

    // Listener za rukovanje odgovorima u vezi sa instrukcijama recepta
    private val instructionsListener = object : InstructionsListener {
        // Kada se podaci uspešno preuzmu
        override fun didFetch(response: List<InstructionsResponse>, message: String) {
            recycler_meal_instructions.setHasFixedSize(true)
            recycler_meal_instructions.layoutManager = LinearLayoutManager(this@RecipeDetailsActivity, LinearLayoutManager.VERTICAL, false)
            // Kreiranje i povezivanje adapter za prikaz instrukcija
            instructionsAdapter = InstructionsAdapter(this@RecipeDetailsActivity, response)
            recycler_meal_instructions.adapter = instructionsAdapter
        }
        // Kada se dogodi greška pri preuzimanju podataka
        override fun didError(message: String) {
            TODO("Not yet implemented")
        }

    }
}