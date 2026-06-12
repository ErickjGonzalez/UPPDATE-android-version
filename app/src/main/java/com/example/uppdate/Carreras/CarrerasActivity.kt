package com.example.uppdate.Carreras

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.uppdate.BaseActivity
import com.example.uppdate.Eventos.CalendarioActivity
import com.example.uppdate.MainActivity
import com.example.uppdate.Perfil.ProfileActivity
import com.example.uppdate.R
import com.example.uppdate.data.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CarrerasActivity : BaseActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CarreraCardAdapter
    private val carrerasList = mutableListOf<Carrera>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_carreras)

        // RecyclerView
        recyclerView = findViewById(R.id.recyclerViewCarreras)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)
        recyclerView.itemAnimator = DefaultItemAnimator()

        // Adapter con manejo de clic
        adapter = CarreraCardAdapter(carrerasList) { carreraSeleccionada ->
            val intent = Intent(this, CarreraDetailActivity::class.java).apply {
                putExtra("id", carreraSeleccionada.id)
                putExtra("nombre", carreraSeleccionada.nombre)
                putExtra("descripcion", carreraSeleccionada.descripcion)
                putExtra("coordinador", carreraSeleccionada.coordinador)
                putExtra("duracion", carreraSeleccionada.duracion)
                putExtra("modalidad", carreraSeleccionada.modalidad)
                putExtra("planEstudios", carreraSeleccionada.planEstudiosUrl)
                putExtra("perfilIngreso", carreraSeleccionada.perfilIngreso)
                putExtra("campoProfesional", carreraSeleccionada.campoProfesional)
                putExtra("areasEspecializacion", carreraSeleccionada.areasEspecializacion)
                putExtra("testimonios", carreraSeleccionada.testimonios)
                putExtra("ubicacionEdificio", carreraSeleccionada.ubicacionEdificio)
            }
            startActivity(intent)
        }

        recyclerView.adapter = adapter

        // --- NavBar Inferior ---
        val navHome = findViewById<ImageButton>(R.id.nav_home)
        val navBook = findViewById<ImageButton>(R.id.nav_book)
        val navCalendar = findViewById<ImageButton>(R.id.nav_calendar)
        val btnChat = findViewById<ImageButton>(R.id.btn_chat)
        val btnNotif = findViewById<ImageButton>(R.id.btn_notif)
        val btnProfile = findViewById<ImageButton>(R.id.btn_profile)

        navHome?.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        navBook?.setOnClickListener {
            // Ya estás en CarrerasActivity, no hacer nada
        }

        navCalendar?.setOnClickListener {
            val intent = Intent(this, CalendarioActivity::class.java)
            startActivity(intent)
        }

        btnChat.setOnClickListener {
            val groupInviteLink = "https://chat.whatsapp.com/DUI18aSNSJBCA5U5GHNjwa?mode=ac_t"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(groupInviteLink))
            startActivity(intent)        }

        btnNotif.setOnClickListener {
            Toast.makeText(this, "Ver notificaciones (aún no implementado)", Toast.LENGTH_SHORT).show()
        }

        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java) // Redirige a CalendarActivity
            startActivity(intent)
        }

        // Cargar las carreras desde la API
        obtenerCarreras()
    }

    private fun obtenerCarreras() {
        val api = RetrofitClient.instance
        val call = api.getCarreras()

        call.enqueue(object : Callback<CarreraResponse> {
            override fun onResponse(
                call: Call<CarreraResponse>,
                response: Response<CarreraResponse>
            ) {
                if (response.isSuccessful && response.body()?.status == true) {
                    carrerasList.clear()
                    carrerasList.addAll(response.body()!!.carreras)
                    adapter.notifyDataSetChanged()
                } else {
                    Toast.makeText(
                        this@CarrerasActivity,
                        "Error al obtener las carreras",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<CarreraResponse>, t: Throwable) {
                Toast.makeText(
                    this@CarrerasActivity,
                    "Error de red: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
                Log.e("CarrerasActivity", "Error", t)
            }
        })
    }
}
