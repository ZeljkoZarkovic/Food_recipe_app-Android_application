package com.example.food_recipe_app

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.food_recipe_app.Adapters.RandomRecipeAdapter
import com.example.food_recipe_app.Listeners.RandomRecipeResponseListener
import com.example.food_recipe_app.Models.RandomRecipeApiResponse
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.AdapterView
import android.view.View
import retrofit2.http.Query
import androidx.appcompat.widget.SearchView
import com.example.food_recipe_app.Listeners.RecipeClickListener

class MainActivity : AppCompatActivity() {

    private lateinit var dialog: ProgressDialog     //Dialog za prikaz tokom ucitavanja
    private lateinit var manager: RequestManager    //Instance za upravljanje zahtevima ka API-ju
    private lateinit var randomRecipeAdapter: RandomRecipeAdapter   //Adapter za prikazivanje recepata u RecyclerView-u
    private lateinit var recyclerView: RecyclerView     //RecyclerView za prikaz liste recepata
    private lateinit var spinner: Spinner
    val tags = mutableListOf<String>()      //Dinamicka lista za cuvanje oznaka (tagova)
    private lateinit var searchView: SearchView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dialog = ProgressDialog(this).apply {
            setTitle("Loading...")
        }

        searchView = findViewById(R.id.searchView_home)
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                tags.clear()
                query?.let {
                    tags.add(it)
                }
                manager.getRandomRecipes(randomRecipeResponseListener, tags)
                dialog.show()
                return true
            }

            override fun onQueryTextChange(newText: String): Boolean {
                return false
            }
        })

        spinner = findViewById(R.id.spinner_tags)
        val arrayAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.tags,
            R.layout.spinner_text
        )
        arrayAdapter.setDropDownViewResource(R.layout.spinner_inner_text)
        spinner.adapter = arrayAdapter
        spinner.onItemSelectedListener = spinnerSelectedListener

        manager = RequestManager(this)
//      manager.getRandomRecipes(randomRecipeResponseListener) //API odgovor se prosledjuje listener-u
//      dialog.show() //Prikaz tokom ucitavanja podataka
    }

    //Preuzimanje podataka o receptima
    private val randomRecipeResponseListener = object : RandomRecipeResponseListener {
        override fun didFetch(response: RandomRecipeApiResponse, message: String) {
            dialog.dismiss() //Zatvaranje nakon uspesnog ucitavanja

            recyclerView = findViewById(R.id.recycler_random)
            recyclerView.setHasFixedSize(true)
            recyclerView.layoutManager = GridLayoutManager(this@MainActivity, 1)

            //Kreira adapter sa preuzetim receptima i postavlja ga u RecyclerView
            randomRecipeAdapter = RandomRecipeAdapter(this@MainActivity, response.recipes, recipeClickListener)
            recyclerView.adapter = randomRecipeAdapter
        }

        //Metoda koja se poziva u slucaju greske tokom preuzimanja podataka
        override fun didError(message: String) {
            Toast.makeText(this@MainActivity, message, Toast.LENGTH_SHORT).show()
        }
    }

    //Reagovanje na dogadjaje kada korisnik izabere nesto u Spinner-u
    val spinnerSelectedListener = object : AdapterView.OnItemSelectedListener {
        //Metoda koja se poziva kada se stavka izabere u spinneru
        override fun onItemSelected(
            parentView: AdapterView<*>?,    //Referenca na Spinner
            view: View?,    //Izgled izabrane stavke (Moze biti null)
            position: Int,  //Pozicija izabrane stavke
            id: Long    //ID izabrane stavke
        ) {
            tags.clear()
            tags.add(parentView?.selectedItem.toString())

            manager.getRandomRecipes(randomRecipeResponseListener, tags)
            dialog.show()
        }

        //Pozivanje metoda kada nijedna stavka nije izabrana u Spinner-u
        override fun onNothingSelected(parentView: AdapterView<*>?) {

        }
    }

    //Kreiranje objekta koji implementira RecipeClickListener
    private val recipeClickListener = object : RecipeClickListener {
        override fun onRecipeClicked(id: String) {
            //Startovanje aktivnosti za prikaz detalja recepta
            startActivity(
                Intent(this@MainActivity, RecipeDetailsActivity::class.java).apply {
                    putExtra("id", id)
                }
            )
        }
    }

}



