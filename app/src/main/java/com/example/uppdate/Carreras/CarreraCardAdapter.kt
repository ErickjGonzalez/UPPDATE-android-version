package com.example.uppdate.Carreras

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.uppdate.R

class CarreraCardAdapter(
    private val listaCarreras: List<Carrera>,
    private val onCarreraClick: (Carrera) -> Unit
) : RecyclerView.Adapter<CarreraCardAdapter.CarreraViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarreraViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_carrera_item, parent, false)
        return CarreraViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarreraViewHolder, position: Int) {
        val carrera = listaCarreras[position]
        holder.nombre.text = carrera.nombre
        holder.descripcion.text = carrera.descripcion
        holder.director.text = "Coordinador: ${carrera.coordinador}"
        holder.duracion.text = "Duración: ${carrera.duracion ?: "No disponible"}"

        // Configura el clic solo en el botón "Más información"
        holder.btnMasInformacion.setOnClickListener {
            onCarreraClick(carrera)
        }
    }

    override fun getItemCount(): Int = listaCarreras.size

    // ViewHolder donde agregamos la referencia al botón
    class CarreraViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nombre: TextView = itemView.findViewById(R.id.tvNombreCarrera)
        val descripcion: TextView = itemView.findViewById(R.id.tvDescripcionCarrera)
        val director: TextView = itemView.findViewById(R.id.tvDirectorCarrera)
        val duracion: TextView = itemView.findViewById(R.id.tvDuracionCarrera)
        val btnMasInformacion: Button = itemView.findViewById(R.id.btnMasInformacion) // Referencia al botón
    }
}
