package com.example.uppdate.Conocenos

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.uppdate.BaseActivity
import com.example.uppdate.R
import com.example.uppdate.MainActivity
import com.example.uppdate.Carreras.CarrerasActivity
import com.example.uppdate.Convocatorias.PDFActivity
import com.example.uppdate.Eventos.CalendarioActivity
import com.example.uppdate.Perfil.ProfileActivity

class ConocenosActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_conocenos)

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
            val groupInviteLink = "https://chat.whatsapp.com/DUI18aSNSJBCA5U5GHNjwa?mode=ac_t"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(groupInviteLink))
            startActivity(intent)

        }

        // Botón de Notificaciones
        btnNotif.setOnClickListener {
            Toast.makeText(this, "Ver notificaciones (aún no implementado)", Toast.LENGTH_SHORT)
                .show()
        }

        val btnRegistra: Button = findViewById(R.id.btnRegistra)

// Configurar el OnClickListener para el botón
        btnRegistra.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://sii.upp.edu.mx/vista/aspirantes/vPreRegistro.php")
            )
            startActivity(intent)
        }

}
        // Función para abrir el enlace de Facebook
        fun openFacebook(view: View) {
            val facebookUrl = "https://www.facebook.com/UPPachuca"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(facebookUrl))
            startActivity(intent)
        }

        // Función para abrir el enlace de Chrome (sitio web)
        fun openChrome(view: View) {
            val chromeUrl = "https://www.upp.edu.mx/"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(chromeUrl))
            startActivity(intent)
        }

        // Función para abrir el enlace de Instagram
        fun openInstagram(view: View) {
            val instagramUrl = "https://www.instagram.com/uppachuca"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(instagramUrl))
            startActivity(intent)
        }


    }
