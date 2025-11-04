package com.example.food_recipe_app.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.food_recipe_app.Models.Equipment
import com.example.food_recipe_app.Models.Ingredient
import com.example.food_recipe_app.R
import com.squareup.picasso.Picasso

//Adapter za prikaz equipmenta(opreme) u RecyclerView-u
class InstructionsEquipmentsAdapter(
    private val context: Context,
    private val list: List<Equipment>
) : RecyclerView.Adapter<InstructionEquipmentsViewHolder>(){
    //Metoda za kreiranje novog ViewHolder objekta
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): InstructionEquipmentsViewHolder {
        //Inflate kreira izgled svakog elementa liste na osnovu XML fajla
        return InstructionEquipmentsViewHolder(LayoutInflater.from(context).inflate(R.layout.list_instructions_step_items, parent, false))
    }
    //Vraca broj elemenata u listi
    override fun getItemCount(): Int {
        return list.size
    }
    //Metoda za povezivanje podataka sa ViewHolder-om
    override fun onBindViewHolder(holder: InstructionEquipmentsViewHolder, position: Int) {
        holder.textView_instructions_step_item.setText(list.get(position).name)
        holder.textView_instructions_step_item.isSelected = true
        Picasso.get().load("https://img.spoonacular.com/equipment_100x100/"+list.get(position).image).into(holder.imageView_instructions_step_items)

    }
}
//ViewHolder klasa koja drzi reference na UI elemente jedne stavke
class InstructionEquipmentsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val imageView_instructions_step_items: ImageView = itemView.findViewById(R.id.imageView_instructions_step_items)
    val textView_instructions_step_item: TextView = itemView.findViewById(R.id.textView_instructions_step_item)
}