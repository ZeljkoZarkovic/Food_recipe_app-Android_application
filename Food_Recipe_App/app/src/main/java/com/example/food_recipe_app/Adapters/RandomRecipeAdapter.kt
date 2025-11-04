package com.example.food_recipe_app.Adapters

import android.view.LayoutInflater
import androidx.recyclerview.widget.RecyclerView

import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import com.example.food_recipe_app.R
import android.content.Context
import com.example.food_recipe_app.Listeners.RecipeClickListener
import com.squareup.picasso.Picasso //Uvoz Picasso biblioteke za uciitavanje slika
import com.example.food_recipe_app.Models.Recipe


class RandomRecipeAdapter (
    private val context: Context,
    private val list: ArrayList<Recipe>, //Lista recepata koja se prikazuje u RecyclerView-u
    private val listener: RecipeClickListener
) : RecyclerView.Adapter<RandomRecipeViewHolder>() {

    //Kreiranje novog ViewHoldera kada RecyclerView treba da prikaze novi item
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RandomRecipeViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.list_random_recipe, parent, false)
        return RandomRecipeViewHolder(view)
    }

    //Vezivanje podataka iz liste sa prikazom u ViewHolder-u
    override fun onBindViewHolder(holder: RandomRecipeViewHolder, position: Int) {
        val recipe = list[position]

        //Naslov recepta, scrollo-vanje naslova
        holder.textViewTitle.text = recipe.title
        holder.textViewTitle.isSelected = true
        //Prikazivanje broja lajkova, porcija i vreme pripreme
        holder.textViewLikes.text = "${recipe.aggregateLikes} Likes"
        holder.textViewServings.text = "${recipe.servings} Servings"
        holder.textViewTime.text = "${recipe.readyInMinutes} Minutes"
        //Ucitavanje slike recepta - Picasso biblioteka
        Picasso.get().load(recipe.image).into(holder.imageViewFood)

        holder.randomListContainer.setOnClickListener {
            listener.onRecipeClicked(list[holder.adapterPosition].id.toString())
        }
    }

    //Vracanje ukupnog broja itema u listu
    override fun getItemCount(): Int {
        return list.size
    }
}

//ViewHolder klasa koja cuva reference na UI elemente za svaki item u RecyclerView-u
class RandomRecipeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val randomListContainer: CardView = itemView.findViewById(R.id.random_list_container)
    val textViewTitle: TextView = itemView.findViewById(R.id.textView_title)
    val imageViewFood: ImageView = itemView.findViewById(R.id.imageView_food)
    val textViewServings: TextView = itemView.findViewById(R.id.textView_servings)
    val textViewLikes: TextView = itemView.findViewById(R.id.textView_likes)
    val textViewTime: TextView = itemView.findViewById(R.id.textView_time)
}