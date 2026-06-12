package com.example.uppdate.Perfil


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.uppdate.R

class FavoritosAdapter(private val favoritosList: List<String>) : RecyclerView.Adapter<FavoritosAdapter.FavoritosViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoritosViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_favorito, parent, false)
        return FavoritosViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavoritosViewHolder, position: Int) {
        holder.bind(favoritosList[position])
    }

    override fun getItemCount(): Int {
        return favoritosList.size
    }

    class FavoritosViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val carreraNameTextView: TextView = itemView.findViewById(R.id.tvCarreraName)

        fun bind(carreraName: String) {
            carreraNameTextView.text = carreraName
        }
    }
}
