package com.example.uppdate

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.updatePadding
import com.example.uppdate.Carreras.CarrerasActivity
import com.example.uppdate.Eventos.CalendarioActivity
import com.example.uppdate.Principal.MainScreen
import com.example.uppdate.Perfil.ProfileActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_base)

        // ✅ Hacemos que el contenido pueda dibujarse bajo las barras
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // ✅ Ajustamos padding automáticamente según los insets (status bar y nav bar)
        val rootView = findViewById<android.view.View>(R.id.container).rootView
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { view, insets ->
            val systemBars = insets.getInsets(
                androidx.core.view.WindowInsetsCompat.Type.systemBars()
            )
            view.updatePadding(
                top = systemBars.top,
                bottom = systemBars.bottom
            )
            insets
        }

        // Si savedInstanceState es null, agregamos el fragmento MainScreen como inicial
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, MainScreen())
                .commit()
        }

        // Encuentra los botones de la barra de navegación
        val navHome = findViewById<ImageButton>(R.id.nav_home)
        val navBook = findViewById<ImageButton>(R.id.nav_book)
        val navCalendar = findViewById<ImageButton>(R.id.nav_calendar)
        val btnChat = findViewById<ImageButton>(R.id.btn_chat)
        val btnNotif = findViewById<ImageButton>(R.id.btn_notif)
        val btnProfile = findViewById<ImageButton>(R.id.btn_profile)

        // Redirigir a MainScreen cuando el botón 'Home' es presionado
        navHome.setOnClickListener {
            val fragment = supportFragmentManager.findFragmentByTag(MainScreen::class.java.simpleName)
            if (fragment == null) {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.container, MainScreen(), MainScreen::class.java.simpleName)
                    .commit()
            }
        }

        // Redirigir a la actividad Carreras
        navBook.setOnClickListener {
            val intent = Intent(this, CarrerasActivity::class.java)
            startActivity(intent)
        }

        // Redirigir a la actividad Calendario
        navCalendar.setOnClickListener {
            val intent = Intent(this, CalendarioActivity::class.java)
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

        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}
