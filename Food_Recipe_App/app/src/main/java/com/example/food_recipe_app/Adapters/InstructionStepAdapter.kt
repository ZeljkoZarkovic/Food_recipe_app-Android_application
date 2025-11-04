package com.example.food_recipe_app.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.food_recipe_app.Models.Step
import com.example.food_recipe_app.R
import org.w3c.dom.Text

//Adapter za prikaz koraka instrukcije u RecyclerView-u
class InstructionStepAdapter(
    private val context: Context,
    private val list: List<Step>
) : RecyclerView.Adapter<InstructionStepViewHolder>(){
    // Metoda za kreiranje novog ViewHolder objekta
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InstructionStepViewHolder {
        // Inflater kreira izgled svakog elementa liste na osnovu XML fajla
        return InstructionStepViewHolder(LayoutInflater.from(context).inflate(R.layout.list_instructions_steps, parent, false))
    }
    //Vraca broj elemenata u listi
    override fun getItemCount(): Int {
        return list.size
    }
    // Metoda za povezivanje podataka sa ViewHolder-om
    override fun onBindViewHolder(holder: InstructionStepViewHolder, position: Int) {
        holder.textView_instructions_step_number.text = list[position].number.toString()
        holder.textView_instructions_step_title.setText(list.get(position).step)

        // Podešavanje RecyclerView-a za sastojke
        holder.recycler_instructions_ingredients.setHasFixedSize(true)
        holder.recycler_instructions_ingredients.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        // Kreiranje i povezivanje adaptera za sastojke
        val instructionsIngredientsAdapter: InstructionsIngredientsAdapter = InstructionsIngredientsAdapter(context, list.get(position).ingredients)
        holder.recycler_instructions_ingredients.adapter = instructionsIngredientsAdapter

        // Podešavanje RecyclerView-a za opremu
        holder.recycler_instructions_equipments.setHasFixedSize(true)
        holder.recycler_instructions_equipments.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        // Kreiranje i povezivanje adaptera za opremu
        val instructionsEquipmentsAdapter: InstructionsEquipmentsAdapter = InstructionsEquipmentsAdapter(context, list.get(position).equipment)
        holder.recycler_instructions_equipments.adapter = instructionsEquipmentsAdapter
    }

}
// ViewHolder klasa koja drži reference na UI elemente jedne stavke
class InstructionStepViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
    val textView_instructions_step_number: TextView = itemView.findViewById(R.id.textView_instructions_step_number)
    val textView_instructions_step_title: TextView = itemView.findViewById(R.id.textView_instructions_step_title)
    val recycler_instructions_equipments: RecyclerView = itemView.findViewById(R.id.recycler_instructions_equipments)
    val recycler_instructions_ingredients: RecyclerView = itemView.findViewById(R.id.recycler_instructions_ingredients)
}