package com.example.food_recipe_app.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.food_recipe_app.Models.ExtendedIngredient
import com.example.food_recipe_app.R
import com.squareup.picasso.Picasso

class IngredientsAdapter(private val context: Context, private val list : List<ExtendedIngredient>) : RecyclerView.Adapter<IngredientsViewHolder>() {

    // Kreira ViewHolder za svaki element u listi
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IngredientsViewHolder {
        return IngredientsViewHolder(LayoutInflater.from(context).inflate(R.layout.list_meal_ingredients, parent, false))
    }

    // Vraća broj elemenata u listi
    override fun getItemCount(): Int {
        return list.size
    }

    // Povezuje podatke iz liste sa UI komponentama u ViewHolder-u
    override fun onBindViewHolder(holder: IngredientsViewHolder, position: Int) {
        holder.textView_ingredients_name.setText(list.get(position).name)
        holder.textView_ingredients_name.isSelected = true      // Omogućava animaciju za selektovani tekst
        holder.textView_ingredients_quantity.setText(list.get(position).original)
        holder.textView_ingredients_quantity.isSelected = true      // Omogućava animaciju za selektovani tekst
        Picasso.get().load("https://spoonacular.com/cdn/ingredients_100x100/"+list.get(position).image).into(holder.imageView_ingredients)
    }
}

// ViewHolder koji sadrži referencu na UI komponente za jedan element liste
class IngredientsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    // Inicijalizuje UI komponente za prikaz količine, naziva i slike sastojka
    val textView_ingredients_quantity: TextView = itemView.findViewById(R.id.textView_ingredients_quantity)
    val textView_ingredients_name: TextView = itemView.findViewById(R.id.textView_ingredients_name)
    val imageView_ingredients: ImageView = itemView.findViewById(R.id.imageView_ingredients)
}