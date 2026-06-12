package com.example.uppdate.Carreras

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import com.example.uppdate.BaseActivity
import com.example.uppdate.Eventos.CalendarioActivity
import com.example.uppdate.MainActivity
import com.example.uppdate.Perfil.ProfileActivity
import com.example.uppdate.R
import com.example.uppdate.data.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CarreraDetailActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_carrera_detail)

        // Obtener todos los datos del Intent
        showDataFromIntent()

        // Opcional: Si quieres datos actualizados de la API, descomenta esto:
        /*
        val carreraId = intent.getIntExtra("id", -1)
        if (carreraId != -1) {
            getCarreraDetails(carreraId)
        }
        */

        setupNavigation()
    }

    private fun showDataFromIntent() {
        try {
            // Obtener todos los datos del Intent
            val nombre = intent.getStringExtra("nombre") ?: "Nombre no disponible"
            val descripcion = intent.getStringExtra("descripcion") ?: "Descripción no disponible"
            val coordinador = intent.getStringExtra("coordinador") ?: "Coordinador no disponible"
            val duracion = intent.getStringExtra("duracion") ?: "Duración no disponible"
            val modalidad = intent.getStringExtra("modalidad") ?: "Modalidad no disponible"
            val planEstudios = intent.getStringExtra("planEstudios") ?: "Plan de estudios no disponible"
            val perfilIngreso = intent.getStringExtra("perfilIngreso") ?: "Perfil de ingreso no disponible"
            val campoProfesional = intent.getStringExtra("campoProfesional") ?: "Campo profesional no disponible"
            val areasEspecializacion = intent.getStringExtra("areasEspecializacion") ?: "Áreas de especialización no disponibles"
            val testimonios = intent.getStringExtra("testimonios") ?: "Testimonios no disponibles"
            val ubicacionEdificio = intent.getStringExtra("ubicacionEdificio") ?: "Ubicación no disponible"

            // Asignar los valores a los TextViews
            findViewById<TextView>(R.id.tvDetalleNombre).text = nombre
            findViewById<TextView>(R.id.tvDetalleDescripcion).text = descripcion
            findViewById<TextView>(R.id.tvDetalleCoordinador).text = coordinador
            findViewById<TextView>(R.id.tvDetalleDuracion).text = duracion
            findViewById<TextView>(R.id.tvModalidad).text = modalidad
            findViewById<TextView>(R.id.tvPlanEstudios).text = planEstudios
            findViewById<TextView>(R.id.tvPerfilIngreso).text = perfilIngreso
            findViewById<TextView>(R.id.tvCampoProfesional).text = campoProfesional
            findViewById<TextView>(R.id.tvAreasEspecializacion).text = areasEspecializacion
            findViewById<TextView>(R.id.tvTestimonios).text = testimonios
            findViewById<TextView>(R.id.tvUbicacionEdificio).text = ubicacionEdificio

            // Log para debugging
            Log.d("CarreraDetail", "Datos cargados: $nombre")

        } catch (e: Exception) {
            Log.e("CarreraDetail", "Error cargando datos: ${e.message}")
            Toast.makeText(this, "Error cargando los datos de la carrera", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupNavigation() {
        val navHome = findViewById<ImageButton>(R.id.nav_home)
        val navBook = findViewById<ImageButton>(R.id.nav_book)
        val navCalendar = findViewById<ImageButton>(R.id.nav_calendar)
        val btnChat = findViewById<ImageButton>(R.id.btn_chat)
        val btnNotif = findViewById<ImageButton>(R.id.btn_notif)
        val btnProfile = findViewById<ImageButton>(R.id.btn_profile)

        navHome.setOnClickListener {
            val mainActivityIntent = Intent(this, MainActivity::class.java)
            startActivity(mainActivityIntent)
            finish()
        }

        navBook.setOnClickListener {
            finish()
        }

        navCalendar.setOnClickListener {
            val intent = Intent(this, CalendarioActivity::class.java)
            startActivity(intent)
        }

        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        btnChat.setOnClickListener {
            val groupInviteLink = "https://chat.whatsapp.com/DUI18aSNSJBCA5U5GHNjwa?mode=ac_t"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(groupInviteLink))
            startActivity(intent)
        }

        btnNotif.setOnClickListener {
            Toast.makeText(this, "Ver notificaciones (aún no implementado)", Toast.LENGTH_SHORT).show()
        }
    }

    // MÉTODO OPCIONAL: Para obtener datos actualizados de la API
    private fun getCarreraDetails(carreraId: Int) {
        Log.d("CarreraDetail", "Buscando carrera con ID: $carreraId")

        RetrofitClient.instance.getCarreraById(carreraId).enqueue(object : Callback<Carrera> {
            override fun onResponse(call: Call<Carrera>, response: Response<Carrera>) {
                Log.d("CarreraDetail", "Respuesta API - Código: ${response.code()}")

                if (response.isSuccessful) {
                    val carrera = response.body()
                    if (carrera != null) {
                        Log.d("CarreraDetail", "Datos API recibidos: ${carrera.nombre}")

                        // Actualizar UI con datos de la API
                        updateUIWithCarreraData(carrera)

                    } else {
                        Log.e("CarreraDetail", "Response body es null")
                        // Mantener datos del Intent
                    }
                } else {
                    Log.e("CarreraDetail", "Error en API: ${response.code()} - ${response.message()}")
                    // Mantener datos del Intent
                }
            }

            override fun onFailure(call: Call<Carrera>, t: Throwable) {
                Log.e("CarreraDetail", "Error de red: ${t.message}")
                // Mantener datos del Intent
            }
        })
    }

    private fun updateUIWithCarreraData(carrera: Carrera) {
        findViewById<TextView>(R.id.tvDetalleNombre).text = carrera.nombre
        findViewById<TextView>(R.id.tvDetalleDescripcion).text = carrera.descripcion
        findViewById<TextView>(R.id.tvDetalleCoordinador).text = carrera.coordinador
        findViewById<TextView>(R.id.tvDetalleDuracion).text = carrera.duracion
        findViewById<TextView>(R.id.tvModalidad).text = carrera.modalidad ?: "Modalidad no disponible"
        findViewById<TextView>(R.id.tvPlanEstudios).text = carrera.planEstudiosUrl ?: "Plan de estudios no disponible"
        findViewById<TextView>(R.id.tvPerfilIngreso).text = carrera.perfilIngreso ?: "Perfil de ingreso no disponible"
        findViewById<TextView>(R.id.tvCampoProfesional).text = carrera.campoProfesional ?: "Campo profesional no disponible"
        findViewById<TextView>(R.id.tvAreasEspecializacion).text = carrera.areasEspecializacion ?: "Áreas de especialización no disponibles"
        findViewById<TextView>(R.id.tvTestimonios).text = carrera.testimonios ?: "Testimonios no disponibles"
        findViewById<TextView>(R.id.tvUbicacionEdificio).text = carrera.ubicacionEdificio ?: "Ubicación no disponible"
    }

    private fun saveFavorite(carreraNombre: String) {
        val sharedPreferences = getSharedPreferences("Favorites", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()

        val favoriteCourses = sharedPreferences.getStringSet("favorite_courses", mutableSetOf()) ?: mutableSetOf()
        favoriteCourses.add(carreraNombre)

        editor.putStringSet("favorite_courses", favoriteCourses)
        editor.apply()

        Toast.makeText(this, "$carreraNombre ha sido guardada como favorita", Toast.LENGTH_SHORT).show()
    }
}