package com.example.uppdate.Recuperacion

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.uppdate.R

class VerificarAccesoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verif)

        val btnVerificar = findViewById<Button>(R.id.btn_verificar)
        val btnRegresar = findViewById<Button>(R.id.btn_regresar)

        // Configurar el botón de verificar
        btnVerificar.setOnClickListener {
            val code1 = findViewById<EditText>(R.id.et_code1).text.toString()
            val code2 = findViewById<EditText>(R.id.et_code2).text.toString()
            val code3 = findViewById<EditText>(R.id.et_code3).text.toString()
            val code4 = findViewById<EditText>(R.id.et_code4).text.toString()

            // Verificar que todos los campos estén completos
            if (code1.isNotEmpty() && code2.isNotEmpty() && code3.isNotEmpty() && code4.isNotEmpty()) {
                // Lógica para verificar el código
                Toast.makeText(this, "Código verificado", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Por favor ingresa el código completo", Toast.LENGTH_SHORT).show()
            }
        }

        // Configurar el botón de regresar
        btnRegresar.setOnClickListener {
            finish()  // Regresa a la actividad anterior
        }
    }
}
