package com.example.uppdate.Eventos

import com.google.gson.annotations.SerializedName
import java.text.SimpleDateFormat
import java.util.*

data class Convocatoria(
    val id: Int,
    val titulo: String,
    val descripcion: String,

    @SerializedName("fecha_inicio")
    val fechaInicio: String?,

    @SerializedName("fecha_fin")
    val fechaFin: String?,

    val tipo: String,
    val lugar: String? = null,
    val estado: String? = null,
    val pdf: String? = null,
    val imagen: String? = null,

    @SerializedName("user_id")
    val userId: Int? = null,

    @SerializedName("created_at")
    val createdAt: String?,

    @SerializedName("updated_at")
    val updatedAt: String?,

    @SerializedName("pdf_url")
    val pdfUrl: String? = null,

    @SerializedName("imagen_url")
    val imagenUrl: String? = null
) {
    fun tienePdf(): Boolean = !pdfUrl.isNullOrEmpty()

    fun tieneImagen(): Boolean = !imagenUrl.isNullOrEmpty()

    fun getFechaFormateada(): String {
        val fechaInicioFormateada = fechaInicio?.let { formatearFechaISO(it) }
        val fechaFinFormateada = fechaFin?.let { formatearFechaISO(it) }

        return when {
            !fechaInicioFormateada.isNullOrEmpty() && !fechaFinFormateada.isNullOrEmpty() ->
                "$fechaInicioFormateada - $fechaFinFormateada"
            !fechaInicioFormateada.isNullOrEmpty() -> fechaInicioFormateada
            else -> "Sin fecha definida"
        }
    }

    fun getFechaInicioSolo(): String? {
        return fechaInicio?.substring(0, 10) // "2925-12-11"
    }

    fun getFechaFinSolo(): String? {
        return fechaFin?.substring(0, 10) // "2925-12-12"
    }

    fun getTipoFormateado(): String {
        return when (tipo.lowercase(Locale.getDefault())) {
            "convocatoria" -> "Convocatoria"
            "evento" -> "Evento"
            "anuncio" -> "Anuncio"
            else -> tipo.replaceFirstChar { it.uppercase() }
        }
    }

    private fun formatearFechaISO(fechaISO: String): String {
        return try {
            // Manejar formato ISO 8601: "2925-12-11T00:00:00.000000Z"
            val formatoEntrada = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
            formatoEntrada.timeZone = TimeZone.getTimeZone("UTC")
            val fecha = formatoEntrada.parse(fechaISO)

            val formatoSalida = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            formatoSalida.format(fecha ?: Date())
        } catch (e: Exception) {
            // Si falla, intentar solo con la parte de la fecha
            try {
                fechaISO.substring(0, 10) // "2925-12-11"
            } catch (e2: Exception) {
                fechaISO
            }
        }
    }
}