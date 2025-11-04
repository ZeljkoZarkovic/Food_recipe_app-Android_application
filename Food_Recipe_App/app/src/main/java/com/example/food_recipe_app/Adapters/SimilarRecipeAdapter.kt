package com.example.food_recipe_app.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView.ItemView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.food_recipe_app.Listeners.RecipeClickListener
import com.example.food_recipe_app.Models.SimilarRecipeResponse
import com.example.food_recipe_app.R
import com.squareup.picasso.Picasso

// Adapter za slične recepte
class SimilarRecipeAdapter(private val context: Context, private val list: List<SimilarRecipeResponse>, private val listener: RecipeClickListener): RecyclerView.Adapter<SimilarRecipeViewHolder>() {
    // Kreiranje ViewHolder-a za svaki element liste
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SimilarRecipeViewHolder {
        return SimilarRecipeViewHolder(LayoutInflater.from(context).inflate(R.layout.list_similar_recipe, parent, false))
    }

    // Vraćanje broja elemenata u listi
    override fun getItemCount(): Int {
        return list.size
    }

    // Povezivanje podataka sa ViewHolder-om na određenoj poziciji
    override fun onBindViewHolder(holder: SimilarRecipeViewHolder, position: Int) {
        holder.texiView_similar_title.setText(list.get(position).title)
        holder.texiView_similar_title.isSelected = true
        holder.texiView_similar_serving.setText("${list.get(position).servings} Persons")
        Picasso.get().load("https://img.spoonacular.com/recipes/"+list.get(position).id+"-556x370."+list.get(position).imageType).into(holder.imageView_similar)

        // Postavljanje onClickListener-a za svaki recept
        holder.similar_recipe_holder.setOnClickListener {
           listener.onRecipeClicked(list[holder.adapterPosition].id.toString())
        }
    }

}
// ViewHolder za slične recepte
class SimilarRecipeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    // Definisanje UI elemenata
    val similar_recipe_holder: CardView = itemView.findViewById(R.id.similar_recipe_holder)
    val texiView_similar_title: TextView = itemView.findViewById(R.id.texiView_similar_title)
    val texiView_similar_serving: TextView = itemView.findViewById(R.id.texiView_similar_serving)
    val imageView_similar: ImageView = itemView.findViewById(R.id.imageView_similar)
}