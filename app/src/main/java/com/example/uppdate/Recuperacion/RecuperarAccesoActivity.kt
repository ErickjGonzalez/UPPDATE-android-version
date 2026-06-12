package com.example.uppdate.Recuperacion

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.uppdate.R

class RecuperarAccesoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recup)

        val btnContinuar = findViewById<Button>(R.id.btn_continuar)
        val btnRegresar = findViewById<Button>(R.id.btn_regresar)

        // Configurar el botón de continuar
        btnContinuar.setOnClickListener {
            val email = findViewById<EditText>(R.id.et_email).text.toString()
            if (email.isNotEmpty()) {
                // Lógica para recuperar la cuenta (enviar correo o lo que necesites hacer)

                // Redirigir a la actividad de verificación
                val intent = Intent(this, VerificarAccesoActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Por favor ingresa un correo", Toast.LENGTH_SHORT).show()
            }
        }

        // Configurar el botón de regresar
        btnRegresar.setOnClickListener {
            finish()  // Regresa a la actividad anterior
        }
    }
}
