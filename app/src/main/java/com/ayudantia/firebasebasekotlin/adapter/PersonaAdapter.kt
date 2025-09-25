package com.ayudantia.firebasebasekotlin.adapter


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.ayudantia.firebasebasekotlin.R//Importante que sea desde com.tuproyecto
import com.ayudantia.firebasebasekotlin.model.Persona

class PersonaAdapter
    (
    var listaPersonas: List<Persona>,
    var onBorrarClick:(String) -> Unit,
    var onActualizarClick:(Persona)->Unit
): RecyclerView.Adapter<PersonaAdapter.ViewHolder>()
{
    class ViewHolder(itemView: View):
        RecyclerView.ViewHolder(itemView) {
        val card: CardView=itemView.findViewById(R.id.card)
        val lblNombre: TextView=itemView.findViewById(R.id.tvNombre)
        val lblApellido: TextView=itemView.findViewById(R.id.tvApellido)
        val btnDelete: ImageButton=itemView.findViewById(R.id.btnDelete)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PersonaAdapter.ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.personas_activity,parent,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val persona=listaPersonas[position]
        holder.lblNombre.text=persona.nombre
        holder.lblApellido.text=persona.apellido
        holder.btnDelete.setOnClickListener {
            onBorrarClick(persona.id)
        }
        holder.card.setOnClickListener {
            onActualizarClick(persona)
        }
    }

    override fun getItemCount(): Int {
        return listaPersonas.size
    }



}