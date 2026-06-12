package com.example.uppdate.Carreras

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.uppdate.R


class CarreraAdapter(private val listaCarreras: List<Carrera>) :
    RecyclerView.Adapter<CarreraAdapter.CarreraViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarreraViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_carrera, parent, false)
        return CarreraViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarreraViewHolder, position: Int) {
        val carrera = listaCarreras[position]
        holder.nombre.text = carrera.nombre
        holder.descripcion.text = carrera.descripcion
    }

    override fun getItemCount(): Int = listaCarreras.size

    class CarreraViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nombre: TextView = itemView.findViewById(R.id.tvNombreCarrera)
        val descripcion: TextView = itemView.findViewById(R.id.tvDescripcionCarrera)
    }
}
