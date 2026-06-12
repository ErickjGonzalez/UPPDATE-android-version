package com.example.uppdate.Eventos

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.uppdate.R

class ConvocatoriaAdapter(
    private var convocatorias: List<Convocatoria>,
    private val onItemClick: (Convocatoria) -> Unit = {}
) : RecyclerView.Adapter<ConvocatoriaAdapter.ConvocatoriaViewHolder>() {

    class ConvocatoriaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textTitulo: TextView = view.findViewById(R.id.tvTitulo)
        val textDescripcion: TextView = view.findViewById(R.id.tvDescripcion)
        val textTipo: TextView = view.findViewById(R.id.tvTipo)
        val textFecha: TextView = view.findViewById(R.id.tvFecha)
        val imageConvocatoria: ImageView = view.findViewById(R.id.ivImagen)
        val buttonVerPdf: TextView = view.findViewById(R.id.btnVerPdf)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ConvocatoriaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_conv, parent, false)
        return ConvocatoriaViewHolder(view)
    }

    override fun onBindViewHolder(holder: ConvocatoriaViewHolder, position: Int) {
        val convocatoria = convocatorias[position]

        holder.textTitulo.text = convocatoria.titulo
        holder.textDescripcion.text = convocatoria.descripcion.take(100).let {
            if (convocatoria.descripcion.length > 100) "$it..." else it
        }

        holder.textTipo.text = convocatoria.getTipoFormateado()
        holder.textFecha.text = convocatoria.getFechaFormateada()

        // Cargar imagen
        if (convocatoria.tieneImagen()) {
            Glide.with(holder.itemView.context)
                .load(convocatoria.imagenUrl)
                .placeholder(R.drawable.ic_image_placeholder)
                .error(R.drawable.ic_error_image)
                .centerCrop()
                .into(holder.imageConvocatoria)
        } else {
            holder.imageConvocatoria.setImageResource(R.drawable.ic_image_placeholder)
        }

        // Configurar botón PDF
        if (convocatoria.tienePdf()) {
            holder.buttonVerPdf.visibility = View.VISIBLE
            holder.buttonVerPdf.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(convocatoria.pdfUrl))
                holder.itemView.context.startActivity(intent)
            }
        } else {
            holder.buttonVerPdf.visibility = View.GONE
        }

        // Click en item
        holder.itemView.setOnClickListener {
            onItemClick(convocatoria)
        }
    }

    override fun getItemCount(): Int = convocatorias.size

    fun updateList(newList: List<Convocatoria>) {
        convocatorias = newList
        notifyDataSetChanged()
    }
}