package com.example.uppdate.OfertaEdu

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.uppdate.BaseActivity
import com.example.uppdate.R
import com.example.uppdate.Principal.MainScreen
import com.example.uppdate.Carreras.CarrerasActivity
import com.example.uppdate.Convocatorias.PDFActivity
import com.example.uppdate.Perfil.ProfileActivity
import com.example.uppdate.Eventos.CalendarioActivity
import com.example.uppdate.MainActivity

class OfertaEduActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.ofertaedu)

        // Configuración de los bloques desplegables
        val bloques = mapOf(
            R.id.layout_licenciaturas to R.id.lista_licenciaturas,
            R.id.layout_ingenierias to R.id.lista_ingenierias,
            R.id.layout_especialidades to R.id.lista_especialidades,
            R.id.layout_maestrias to R.id.lista_maestrias,
            R.id.layout_doctorados to R.id.lista_doctorados,

        )

        // Agregar un click listener para cada bloque desplegable
        for ((layoutId, listaId) in bloques) {
            val layout = findViewById<LinearLayout>(layoutId)
            val lista = findViewById<LinearLayout>(listaId)

            layout.setOnClickListener {
                // Alternar la visibilidad de la lista
                if (lista.visibility == View.GONE) {
                    lista.visibility = View.VISIBLE
                } else {
                    lista.visibility = View.GONE
                }
            }
        }

        // Navegación entre pantallas
        val navHome = findViewById<ImageButton>(R.id.nav_home)
        val navBook = findViewById<ImageButton>(R.id.nav_book)
        val navCalendar = findViewById<ImageButton>(R.id.nav_calendar)
        val btnChat = findViewById<ImageButton>(R.id.btn_chat)
        val btnNotif = findViewById<ImageButton>(R.id.btn_notif)
        val btnProfile = findViewById<ImageButton>(R.id.btn_profile)

        navHome.setOnClickListener {
            // Esto solo debe ejecutarse si 'MainScreen' ya está cargado en 'MainActivity'
            val mainActivityIntent = Intent(this, MainActivity::class.java)
            startActivity(mainActivityIntent)
            finish()
        }


        // Navegar a CarrerasActivity
        navBook.setOnClickListener {
            val intent = Intent(this, CarrerasActivity::class.java)
            startActivity(intent)
        }

        // Ya estamos en OfertaEdu, mostrar un mensaje
        navCalendar.setOnClickListener {
            // En lugar de un Toast, se navega directamente al CalendarioActivity
            val intent = Intent(this, CalendarioActivity::class.java)
            startActivity(intent)
        }

        // Navegar a ProfileActivity
        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        // Chat (aún no implementado)
        btnChat.setOnClickListener {
            val groupInviteLink = "https://chat.whatsapp.com/DUI18aSNSJBCA5U5GHNjwa?mode=ac_t"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(groupInviteLink))
            startActivity(intent)        }

        // Notificaciones (aún no implementado)
        btnNotif.setOnClickListener {
            Toast.makeText(this, "Ver notificaciones (aún no implementado)", Toast.LENGTH_SHORT).show()
        }
        val btnRegistra: Button = findViewById(R.id.btnRegistra)

// Configurar el OnClickListener para el botón
        btnRegistra.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://sii.upp.edu.mx/vista/aspirantes/vPreRegistro.php"))
            startActivity(intent)
        }

    }

    }




