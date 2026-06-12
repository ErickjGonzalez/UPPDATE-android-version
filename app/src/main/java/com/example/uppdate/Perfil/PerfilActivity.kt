package com.example.uppdate.Perfil

import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.uppdate.Carreras.CarrerasActivity
import com.example.uppdate.Eventos.CalendarioActivity
import com.example.uppdate.LoginScreen.LoginActivity
import com.example.uppdate.MainActivity
import com.example.uppdate.R

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_base)

        val container = findViewById<FrameLayout>(R.id.container)
        if (container == null) {
            Toast.makeText(this, "Error: no se encontró el contenedor", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val profileView = LayoutInflater.from(this).inflate(R.layout.activity_profile, container, false)
        container.addView(profileView)

        val layoutCuenta = findViewById<LinearLayout>(R.id.layoutCuenta)

        layoutCuenta.setOnClickListener {
            val intent = Intent(this, CuentaActivity::class.java)
            startActivity(intent)
        }
        // --- Actualizar nombre y última sesión ---
        val tvName = profileView.findViewById<TextView>(R.id.tv_name)
        val tvLastLogin = profileView.findViewById<TextView>(R.id.tv_last_login)

        // Recupera el nombre del usuario y la última sesión de SharedPreferences
        val sharedPreferences: SharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE)
        val userName = sharedPreferences.getString("userName", "Juan Pérez") // Valor predeterminado
        val lastLogin = sharedPreferences.getString("lastLogin", "13/06/25") // Valor predeterminado

        // Actualiza los TextView con el nombre y la última sesión
        tvName.text = userName
        tvLastLogin.text = "Última sesión: $lastLogin"

        // --- NavBar Inferior ---
        val navHome = findViewById<ImageButton>(R.id.nav_home)
        val navBook = findViewById<ImageButton>(R.id.nav_book)
        val navCalendar = findViewById<ImageButton>(R.id.nav_calendar)
        val btnChat = findViewById<ImageButton>(R.id.btn_chat)
        val btnNotif = findViewById<ImageButton>(R.id.btn_notif)
        val btnProfile = findViewById<ImageButton>(R.id.btn_profile)

        // Acción para cada botón de la barra de navegación inferior
        navHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        navBook.setOnClickListener {
            val intent = Intent(this, CarrerasActivity::class.java)
            startActivity(intent)
        }

        navCalendar?.setOnClickListener {
            val intent = Intent(this, CalendarioActivity::class.java)
            startActivity(intent)
        }

        btnChat.setOnClickListener {
            val groupInviteLink = "https://chat.whatsapp.com/DUI18aSNSJBCA5U5GHNjwa?mode=ac_t"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(groupInviteLink))
            startActivity(intent)            // Si tienes una ChatActivity, usa:
            // startActivity(Intent(this, ChatActivity::class.java))
        }

        btnNotif.setOnClickListener {
            Toast.makeText(this, "Ver notificaciones (aún no implementado)", Toast.LENGTH_SHORT).show()
            // Si tienes una NotificationActivity, usa:
            // startActivity(Intent(this, NotificationActivity::class.java))
        }

        btnProfile.setOnClickListener {
            // Ya estamos en ProfileActivity, no hacer nada
        }

        // --- Botón de cerrar sesión ---
        val btnLogout = profileView.findViewById<Button>(R.id.btn_logout)
        btnLogout?.setOnClickListener {
            Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        // --- Opción "Cuenta" ---
        val cuentaLayout = profileView.findViewWithTag<LinearLayout>("Cuenta")
        if (cuentaLayout != null) {
            cuentaLayout.setOnClickListener {
                Toast.makeText(this, "Ir a cuenta", Toast.LENGTH_SHORT).show()
            }
        } else {
        }

        // Buscar el LinearLayout que contiene la opción de Favoritos
        val btnFavoritos = findViewById<LinearLayout>(R.id.btnFavoritos)

        // Agregar un OnClickListener para redirigir al usuario a FavoritosActivity
        btnFavoritos.setOnClickListener {
            val intent = Intent(this, FavoritosActivity::class.java)
            startActivity(intent)
        }
    }
}
