package com.example.uppdate.Perfil


import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.uppdate.Carreras.CarrerasActivity
import com.example.uppdate.Eventos.CalendarioActivity
import com.example.uppdate.MainActivity
import com.example.uppdate.R

class FavoritosActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var favoritosAdapter: FavoritosAdapter
    private lateinit var favoritosList: MutableList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favoritos)

        // Inicializar la lista de favoritos
        favoritosList = getFavoritos()

        // Configurar RecyclerView
        recyclerView = findViewById(R.id.recyclerViewFavoritos)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Crear el adaptador y asignarlo al RecyclerView
        favoritosAdapter = FavoritosAdapter(favoritosList)
        recyclerView.adapter = favoritosAdapter

        // Si la lista está vacía, mostrar un mensaje
        val emptyMessage = findViewById<TextView>(R.id.emptyMessage)
        if (favoritosList.isEmpty()) {
            emptyMessage.text = "No tienes carreras favoritas."
        } else {
            emptyMessage.text = ""
        }

        // Inicializando los botones de navegación
        val navHome = findViewById<ImageButton>(R.id.nav_home)
        val navBook = findViewById<ImageButton>(R.id.nav_book)
        val navCalendar = findViewById<ImageButton>(R.id.nav_calendar)
        val btnProfile = findViewById<ImageButton>(R.id.btn_profile)
        val btnChat = findViewById<ImageButton>(R.id.btn_chat)
        val btnNotif = findViewById<ImageButton>(R.id.btn_notif)

        // Navegar a la pantalla principal
        navHome.setOnClickListener {
            val mainActivityIntent = Intent(this, MainActivity::class.java)
            startActivity(mainActivityIntent)
            finish()  // Finaliza esta actividad para evitar que el usuario regrese a ella
        }

        // Navegar a CarrerasActivity
        navBook.setOnClickListener {
            val intent = Intent(this, CarrerasActivity::class.java)
            startActivity(intent)
        }

        // Navegar a CalendarioActivity
        navCalendar.setOnClickListener {
            val intent = Intent(this, CalendarioActivity::class.java)
            startActivity(intent)
        }

        // Navegar a ProfileActivity
        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        // Botón de Chat
        btnChat.setOnClickListener {
            Toast.makeText(this, "Abrir chat (aún no implementado)", Toast.LENGTH_SHORT).show()
        }

        // Botón de Notificaciones
        btnNotif.setOnClickListener {
            val groupInviteLink = "https://chat.whatsapp.com/DUI18aSNSJBCA5U5GHNjwa?mode=ac_t"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(groupInviteLink))
            startActivity(intent)        }
    }

    // Obtener los favoritos desde SharedPreferences
    private fun getFavoritos(): MutableList<String> {
        val sharedPreferences = getSharedPreferences("Favorites", Context.MODE_PRIVATE)
        return sharedPreferences.getStringSet("favorite_courses", mutableSetOf())?.toMutableList() ?: mutableListOf()
    }
}
