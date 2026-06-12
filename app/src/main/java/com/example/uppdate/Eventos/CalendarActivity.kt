package com.example.uppdate.Eventos

import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.uppdate.Carreras.CarrerasActivity
import com.example.uppdate.MainActivity
import com.example.uppdate.Perfil.ProfileActivity
import com.example.uppdate.R
import com.example.uppdate.data.RetrofitClient
import com.google.android.material.floatingactionbutton.FloatingActionButton
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.text.SimpleDateFormat
import java.util.*

class CalendarioActivity : AppCompatActivity() {

    private lateinit var recyclerView: androidx.recyclerview.widget.RecyclerView
    private lateinit var openDateRangePickerButton: FloatingActionButton
    private lateinit var spinnerTipo: Spinner
    private lateinit var editTextSearch: EditText
    private lateinit var buttonBuscar: Button
    private lateinit var buttonLimpiar: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var textSinResultados: TextView

    private var convocatoriasList: List<Convocatoria> = emptyList()
    private lateinit var adapter: ConvocatoriaAdapter

    private val TAG = "CalendarioActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calendario)

        Log.d(TAG, "=== INICIANDO CALENDARIO ACTIVITY ===")

        // Inicializar vistas
        recyclerView = findViewById(R.id.rvConvocatorias)
        openDateRangePickerButton = findViewById(R.id.openDateRangePicker)
        spinnerTipo = findViewById(R.id.spinnerTipo)
        editTextSearch = findViewById(R.id.editTextSearch)
        buttonBuscar = findViewById(R.id.buttonBuscar)
        buttonLimpiar = findViewById(R.id.buttonLimpiar)
        progressBar = findViewById(R.id.progressBar)
        textSinResultados = findViewById(R.id.textSinResultados)

        // Configurar RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = ConvocatoriaAdapter(convocatoriasList) { convocatoria ->
            onConvocatoriaClick(convocatoria)
        }
        recyclerView.adapter = adapter

        // Configurar spinner de tipos
        val tipos = arrayOf("Todos", "convocatoria", "evento", "anuncio")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, tipos)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTipo.adapter = spinnerAdapter

        // Cargar convocatorias al iniciar
        cargarConvocatorias()

        // Listeners
        openDateRangePickerButton.setOnClickListener {
            openDateRangePicker()
        }

        buttonBuscar.setOnClickListener {
            buscarConvocatorias()
        }

        buttonLimpiar.setOnClickListener {
            limpiarFiltros()
        }

        setupNavigation()
    }

    private fun setupNavigation() {
        findViewById<ImageButton>(R.id.nav_home).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        findViewById<ImageButton>(R.id.nav_book).setOnClickListener {
            startActivity(Intent(this, CarrerasActivity::class.java))
        }

        findViewById<ImageButton>(R.id.nav_calendar).setOnClickListener {
            Toast.makeText(this, "Ya estás en convocatorias", Toast.LENGTH_SHORT).show()
        }

        findViewById<ImageButton>(R.id.btn_profile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun cargarConvocatorias(tipo: String? = null, search: String? = null) {
        Log.d(TAG, "Cargando convocatorias - Tipo: $tipo, Buscar: $search")

        progressBar.visibility = ProgressBar.VISIBLE
        textSinResultados.visibility = TextView.GONE

        val apiService = RetrofitClient.instance

        apiService.getConvocatoriasFiltradas(tipo, search).enqueue(object : Callback<ConvocatoriasListResponse> {
            override fun onResponse(
                call: Call<ConvocatoriasListResponse>,
                response: Response<ConvocatoriasListResponse>
            ) {
                progressBar.visibility = ProgressBar.GONE

                if (response.isSuccessful) {
                    val responseBody = response.body()
                    responseBody?.let {
                        if (it.status) {
                            // ✅ CORREGIDO: Acceder al array de datos dentro del objeto paginado
                            convocatoriasList = it.convocatorias.data
                            adapter.updateList(convocatoriasList)

                            if (convocatoriasList.isEmpty()) {
                                textSinResultados.visibility = TextView.VISIBLE
                                textSinResultados.text = "No hay convocatorias disponibles"
                            } else {
                                textSinResultados.visibility = TextView.GONE
                            }

                            // ✅ CORREGIDO: Mostrar información de paginación
                            Log.d(TAG, "✅ ${convocatoriasList.size} convocatorias cargadas (Página ${it.convocatorias.current_page}/${it.convocatorias.last_page})")
                            Toast.makeText(
                                this@CalendarioActivity,
                                "${convocatoriasList.size} convocatorias encontradas",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            Toast.makeText(
                                this@CalendarioActivity,
                                it.message ?: "Error al cargar convocatorias",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                } else {
                    Log.e(TAG, "Error en respuesta: ${response.code()}")
                    Toast.makeText(
                        this@CalendarioActivity,
                        "Error ${response.code()}: ${response.message()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<ConvocatoriasListResponse>, t: Throwable) {
                progressBar.visibility = ProgressBar.GONE
                Log.e(TAG, "Error de conexión: ${t.message}")
                Toast.makeText(
                    this@CalendarioActivity,
                    "Error de conexión: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    private fun buscarConvocatorias() {
        val tipoSeleccionado = spinnerTipo.selectedItem.toString()
        val busqueda = editTextSearch.text.toString().trim()

        // Convertir "Todos" a null
        val tipoFiltro = when (tipoSeleccionado) {
            "Todos" -> null
            else -> tipoSeleccionado.lowercase(Locale.getDefault())
        }

        val busquedaFiltro = if (busqueda.isNotEmpty()) busqueda else null

        cargarConvocatorias(tipoFiltro, busquedaFiltro)
    }

    private fun limpiarFiltros() {
        spinnerTipo.setSelection(0) // "Todos"
        editTextSearch.text.clear()
        cargarConvocatorias()
    }

    private fun openDateRangePicker() {
        val calendar = Calendar.getInstance()

        val startDateListener = DatePickerDialog.OnDateSetListener { _, year, month, day ->
            val startCalendar = Calendar.getInstance().apply {
                set(year, month, day)
            }

            val endDateListener = DatePickerDialog.OnDateSetListener { _, endYear, endMonth, endDay ->
                val endCalendar = Calendar.getInstance().apply {
                    set(endYear, endMonth, endDay)
                }

                val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val startDate = sdf.format(startCalendar.time)
                val endDate = sdf.format(endCalendar.time)

                filterConvocatoriasByDateRange(startDate, endDate)
            }

            DatePickerDialog(
                this,
                endDateListener,
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        DatePickerDialog(
            this,
            startDateListener,
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun filterConvocatoriasByDateRange(startDateStr: String, endDateStr: String) {
        try {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val startDate = sdf.parse(startDateStr)
            val endDate = sdf.parse(endDateStr)

            // Asegurar que endDate incluya todo el día
            val endDateInclusive = Calendar.getInstance().apply {
                time = endDate
                add(Calendar.DAY_OF_MONTH, 1)
                add(Calendar.MILLISECOND, -1)
            }.time

            val filteredList = convocatoriasList.filter { convocatoria ->
                val fechaInicio = convocatoria.fechaInicio?.let {
                    sdf.parse(it.substring(0, 10)) // Solo tomar la parte de la fecha (sin tiempo)
                }
                fechaInicio != null && startDate != null && endDate != null &&
                        (fechaInicio.after(startDate) || fechaInicio.equals(startDate)) &&
                        (fechaInicio.before(endDateInclusive) || fechaInicio.equals(endDate))
            }

            adapter.updateList(filteredList)

            if (filteredList.isEmpty()) {
                Toast.makeText(this, "No hay convocatorias en ese rango de fechas", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "${filteredList.size} convocatorias encontradas", Toast.LENGTH_SHORT).show()
            }

        } catch (e: Exception) {
            Log.e(TAG, "Error al filtrar fechas: ${e.message}", e)
            Toast.makeText(this, "Error al filtrar por fecha", Toast.LENGTH_SHORT).show()
        }
    }

    private fun onConvocatoriaClick(convocatoria: Convocatoria) {
        Log.d(TAG, "Click en convocatoria: ${convocatoria.titulo}")

        val intent = Intent(this, DetalleConvocatoriaActivity::class.java).apply {
            putExtra("convocatoria_id", convocatoria.id)
            putExtra("convocatoria_titulo", convocatoria.titulo)
        }
        startActivity(intent)
    }
}