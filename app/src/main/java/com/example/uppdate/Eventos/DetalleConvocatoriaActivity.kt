package com.example.uppdate.Eventos

import android.app.DownloadManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.uppdate.R
import com.example.uppdate.data.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.text.SimpleDateFormat
import java.util.*

class DetalleConvocatoriaActivity : AppCompatActivity() {

    private lateinit var textTitulo: TextView
    private lateinit var textDescripcion: TextView
    private lateinit var textTipo: TextView
    private lateinit var textFechas: TextView
    private lateinit var textLugar: TextView
    private lateinit var textEstado: TextView
    private lateinit var imageView: ImageView
    private lateinit var buttonVerPdf: Button
    private lateinit var buttonCompartir: Button
    private lateinit var progressBar: ProgressBar

    private val TAG = "DetalleConvocatoria"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_convocatoria)

        // Inicializar vistas
        textTitulo = findViewById(R.id.textTitulo)
        textDescripcion = findViewById(R.id.textDescripcion)
        textTipo = findViewById(R.id.textTipo)
        textFechas = findViewById(R.id.textFechas)
        textLugar = findViewById(R.id.textLugar)
        textEstado = findViewById(R.id.textEstado)
        imageView = findViewById(R.id.imageView)
        buttonVerPdf = findViewById(R.id.buttonVerPdf)
        buttonCompartir = findViewById(R.id.buttonCompartir)
        progressBar = findViewById(R.id.progressBar)

        val convocatoriaId = intent.getIntExtra("convocatoria_id", -1)

        if (convocatoriaId == -1) {
            Toast.makeText(this, "Error: ID de convocatoria no válido", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Configurar botón de volver
        val buttonBack: ImageButton = findViewById(R.id.buttonBack)
        buttonBack.setOnClickListener {
            finish()
        }

        cargarDetalleConvocatoria(convocatoriaId)
    }

    private fun cargarDetalleConvocatoria(id: Int) {
        progressBar.visibility = ProgressBar.VISIBLE

        RetrofitClient.instance.getConvocatoriaPublicada(id).enqueue(object : Callback<ConvocatoriaResponse> {
            override fun onResponse(call: Call<ConvocatoriaResponse>, response: Response<ConvocatoriaResponse>) {
                progressBar.visibility = ProgressBar.GONE

                if (response.isSuccessful) {
                    response.body()?.let { respuesta ->
                        if (respuesta.status) {
                            mostrarConvocatoria(respuesta.convocatoria)
                        } else {
                            mostrarError(respuesta.message ?: "Error desconocido")
                        }
                    } ?: run {
                        mostrarError("Respuesta vacía")
                    }
                } else {
                    mostrarError("Error ${response.code()}: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<ConvocatoriaResponse>, t: Throwable) {
                progressBar.visibility = ProgressBar.GONE
                mostrarError("Error de conexión: ${t.message}")
            }
        })
    }

    private fun mostrarConvocatoria(convocatoria: Convocatoria) {
        textTitulo.text = convocatoria.titulo
        textDescripcion.text = convocatoria.descripcion
        textTipo.text = "Tipo: ${convocatoria.getTipoFormateado()}"

        // ✅ MEJORADO: Usar el método formatearFechaISO de la clase Convocatoria
        val fechaInicio = convocatoria.fechaInicio?.let { formatearFechaISO(it) } ?: "No especificada"
        val fechaFin = convocatoria.fechaFin?.let { formatearFechaISO(it) } ?: "No especificada"
        textFechas.text = "Fecha: $fechaInicio - $fechaFin"

        textLugar.text = "Lugar: ${convocatoria.lugar ?: "No especificado"}"
        textEstado.text = "Estado: ${convocatoria.estado?.replaceFirstChar { it.uppercase() } ?: "Publicado"}"

        if (convocatoria.tieneImagen()) {
            Glide.with(this)
                .load(convocatoria.imagenUrl)
                .placeholder(R.drawable.ic_image_placeholder)
                .error(R.drawable.ic_error_image)
                .centerCrop()
                .into(imageView)
        } else {
            imageView.setImageResource(R.drawable.ic_image_placeholder)
        }

        if (convocatoria.tienePdf()) {
            buttonVerPdf.visibility = Button.VISIBLE
            buttonVerPdf.setOnClickListener {
                abrirPDF(convocatoria)
            }
        } else {
            buttonVerPdf.visibility = Button.GONE
        }

        buttonCompartir.setOnClickListener {
            compartirConvocatoria(convocatoria)
        }
    }

    private fun abrirPDF(convocatoria: Convocatoria) {
        val pdfUrl = convocatoria.pdfUrl ?: return

        // Mostrar diálogo de opciones
        val options = arrayOf("Abrir en navegador", "Descargar y abrir")

        AlertDialog.Builder(this)
            .setTitle("Abrir PDF")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> abrirEnNavegador(pdfUrl)
                    1 -> descargarYabrirPDF(pdfUrl, convocatoria.titulo)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun abrirEnNavegador(pdfUrl: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(pdfUrl))
            startActivity(intent)
        } catch (e: Exception) {
            mostrarError("No se pudo abrir en el navegador")
        }
    }

    private fun descargarYabrirPDF(pdfUrl: String, nombreArchivo: String) {
        // Primero descargar con DownloadManager
        val downloadManager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager

        val request = DownloadManager.Request(Uri.parse(pdfUrl))
            .setTitle("Descargando: $nombreArchivo")
            .setDescription("Descargando PDF...")
            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            .setDestinationInExternalPublicDir(
                Environment.DIRECTORY_DOWNLOADS,
                "Convocatoria_${System.currentTimeMillis()}.pdf"
            )
            .setMimeType("application/pdf")

        try {
            val downloadId = downloadManager.enqueue(request)

            // Registrar un receptor para cuando termine la descarga
            val onComplete = object : BroadcastReceiver() {
                override fun onReceive(context: Context?, intent: Intent?) {
                    val id = intent?.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1)
                    if (id == downloadId) {
                        val query = DownloadManager.Query()
                        query.setFilterById(downloadId)

                        val cursor = downloadManager.query(query)
                        if (cursor.moveToFirst()) {
                            val columnIndex = cursor.getColumnIndex(DownloadManager.COLUMN_LOCAL_URI)
                            val uri = cursor.getString(columnIndex)

                            if (uri != null) {
                                // Abrir el archivo descargado
                                val openIntent = Intent(Intent.ACTION_VIEW).apply {
                                    data = Uri.parse(uri)
                                    setDataAndType(Uri.parse(uri), "application/pdf")
                                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                }

                                try {
                                    startActivity(openIntent)
                                } catch (e: Exception) {
                                    mostrarError("Descargado. Busca en la carpeta Downloads.")
                                }
                            }
                        }
                        cursor.close()

                        // Desregistrar el receptor
                        unregisterReceiver(this)
                    }
                }
            }


            Toast.makeText(this, "Descargando PDF...", Toast.LENGTH_SHORT).show()

        } catch (e: Exception) {
            mostrarError("Error al descargar: ${e.message}")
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

    private fun compartirConvocatoria(convocatoria: Convocatoria) {
        val fechaInicioFormateada = convocatoria.fechaInicio?.let { formatearFechaISO(it) } ?: ""
        val fechaFinFormateada = convocatoria.fechaFin?.let { formatearFechaISO(it) } ?: ""

        val shareText = buildString {
            append("🔔 ${convocatoria.titulo}\n\n")
            append("${convocatoria.descripcion}\n\n")

            if (fechaInicioFormateada.isNotEmpty()) {
                append("📅 Fecha: $fechaInicioFormateada")
                if (fechaFinFormateada.isNotEmpty()) {
                    append(" - $fechaFinFormateada")
                }
                append("\n")
            }

            if (!convocatoria.lugar.isNullOrEmpty()) {
                append("📍 Lugar: ${convocatoria.lugar}\n")
            }

            if (!convocatoria.pdfUrl.isNullOrEmpty()) {
                append("📎 PDF disponible: ${convocatoria.pdfUrl}")
            }
        }

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, convocatoria.titulo)
            putExtra(Intent.EXTRA_TEXT, shareText)
        }

        startActivity(Intent.createChooser(intent, "Compartir convocatoria"))
    }

    private fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
        Log.e(TAG, mensaje)
    }
}