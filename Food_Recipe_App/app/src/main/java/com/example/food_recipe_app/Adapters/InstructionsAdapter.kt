package com.example.food_recipe_app.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView.ItemView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.food_recipe_app.Models.InstructionsResponse
import com.example.food_recipe_app.R

//Adapter za prikaz instrukcije u RecyclerView-u
class InstructionsAdapter(
    private val context: Context,       //Kontekst aktivnosti ili fragmenata
    private val list: List<InstructionsResponse>
): RecyclerView.Adapter<InstructionsViewHolder>() {
    //Metoda za kreiranje novog ViewHolder objekta
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InstructionsViewHolder {
        //Inflate kreira izgled svakog elementa liste na oxnovu XML fajla
        return InstructionsViewHolder(LayoutInflater.from(context).inflate(R.layout.list_instructions, parent, false))
    }
    //Vraca broj elemenata u listi
    override fun getItemCount(): Int {
        return list.size
    }
    //Metoda za povezivanje podataka sa ViewHolder-om
    override fun onBindViewHolder(holder: InstructionsViewHolder, position: Int) {
        holder.textView_instructions_name.setText(list.get(position).name)
        holder.recycler_instruction_steps.setHasFixedSize(true)
        holder.recycler_instruction_steps.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        //Kreiranje i povezivanje adaptera za korake unutar instrukcije
        val stepAdapter: InstructionStepAdapter = InstructionStepAdapter(context, list.get(position).steps)
        holder.recycler_instruction_steps.adapter = stepAdapter
    }

}

//ViewHolder klasa koja drzi reference na UI elemente jedne stavke
class InstructionsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val textView_instructions_name: TextView = itemView.findViewById(R.id.textView_instructions_name)
    val recycler_instruction_steps: RecyclerView = itemView.findViewById(R.id.recycler_instruction_steps)
}