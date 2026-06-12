package com.example.uppdate.Register

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.uppdate.LoginScreen.LoginActivity
import com.example.uppdate.R
import com.example.uppdate.data.RetrofitClient
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegisterActivity : AppCompatActivity() {

    private lateinit var spinnerGenero: AutoCompleteTextView
    private lateinit var generoOtroLayout: TextInputLayout
    private lateinit var generoOtro: TextInputEditText
    private lateinit var checkOtra: MaterialCheckBox
    private lateinit var discapacidadOtraLayout: TextInputLayout
    private lateinit var discapacidadOtraTexto: TextInputEditText
    private lateinit var checkTerminos: MaterialCheckBox
    private lateinit var btnRegistrar: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)
        toolbar.setNavigationOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
        val tvLogin = findViewById<TextView>(R.id.tv_login)

        // Configura el enlace de "¿Ya tienes una cuenta? Inicia sesión"
        tvLogin.setOnClickListener {
            // Redirige al LoginActivity
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
        spinnerGenero = findViewById(R.id.spinnerGenero)
        generoOtroLayout = findViewById(R.id.layoutGeneroOtro)
        generoOtro = findViewById(R.id.generoOtro)
        checkOtra = findViewById(R.id.checkOtra)
        discapacidadOtraLayout = findViewById(R.id.discapacidadOtraLayout)
        discapacidadOtraTexto = findViewById(R.id.discapacidadOtraTexto)
        checkTerminos = findViewById(R.id.checkTerminos)
        btnRegistrar = findViewById(R.id.btnRegistrar)

        val generos = resources.getStringArray(R.array.genero_options)
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, generos)
        spinnerGenero.setAdapter(adapter)

        spinnerGenero.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val generoSeleccionado = generos[position]
            generoOtroLayout.visibility =
                if (generoSeleccionado == "Otro") View.VISIBLE else View.GONE
        }

        checkOtra.setOnCheckedChangeListener { _, isChecked ->
            discapacidadOtraLayout.visibility = if (isChecked) View.VISIBLE else View.GONE
        }

        btnRegistrar.setOnClickListener {
            if (validarCampos()) {
                registrarUsuario()
            }
        }
    }

    private fun validarCampos(): Boolean {
        val nombre = findViewById<TextInputEditText>(R.id.nombreCompleto).text.toString().trim()
        val curp = findViewById<TextInputEditText>(R.id.curp).text.toString().trim()
        val fechaNacimiento = findViewById<TextInputEditText>(R.id.fechaNacimiento).text.toString().trim()
        val telefono = findViewById<TextInputEditText>(R.id.telefono).text.toString().trim()
        val correo = findViewById<TextInputEditText>(R.id.correo).text.toString().trim()
        val usuario = findViewById<TextInputEditText>(R.id.nombreUsuario).text.toString().trim()
        val contrasena = findViewById<TextInputEditText>(R.id.contrasena).text.toString()
        val confirmarContrasena = findViewById<TextInputEditText>(R.id.confirmarContrasena).text.toString()
        val generoSeleccionado = spinnerGenero.text.toString()
        val generoOtroTexto = generoOtro.text.toString().trim()
        val discapacidadOtraChecked = checkOtra.isChecked
        val discapacidadOtraTextoStr = discapacidadOtraTexto.text.toString().trim()

        // Nombre obligatorio
        if (nombre.isEmpty()) {
            Toast.makeText(this, "Ingresa tu nombre completo", Toast.LENGTH_SHORT).show()
            return false
        }

        // CURP obligatorio y con formato (18 caracteres y patrón básico)
        if (curp.isEmpty()) {
            Toast.makeText(this, "Ingresa tu CURP", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!curp.matches(Regex("^[A-Z]{4}[0-9]{6}[HM][A-Z]{2}[A-Z]{3}[A-Z0-9][0-9]\$"))) {
            Toast.makeText(this, "CURP inválido. Debe tener formato correcto (18 caracteres)", Toast.LENGTH_SHORT).show()
            return false
        }


        // Fecha nacimiento obligatorio y formato dd-MM-yyyy
        if (fechaNacimiento.isEmpty()) {
            Toast.makeText(this, "Ingresa tu fecha de nacimiento", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!validarFormatoFecha(fechaNacimiento)) {
            Toast.makeText(this, "Fecha de nacimiento inválida. Usa formato dd-MM-yyyy", Toast.LENGTH_SHORT).show()
            return false
        }

        // Teléfono obligatorio y mínimo 7 dígitos (ajustar si quieres)
        if (telefono.isEmpty()) {
            Toast.makeText(this, "Ingresa tu teléfono", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!telefono.matches(Regex("^\\+?\\d{7,15}\$"))) {
            Toast.makeText(this, "Teléfono inválido", Toast.LENGTH_SHORT).show()
            return false
        }

        // Correo obligatorio y válido
        if (correo.isEmpty()) {
            Toast.makeText(this, "Ingresa tu correo electrónico", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            Toast.makeText(this, "Correo electrónico inválido", Toast.LENGTH_SHORT).show()
            return false
        }

        // Usuario obligatorio
        if (usuario.isEmpty()) {
            Toast.makeText(this, "Ingresa un nombre de usuario", Toast.LENGTH_SHORT).show()
            return false
        }

        // Género - si es "Otro" el campo no debe estar vacío
        if (generoSeleccionado == "Otro" && generoOtroTexto.isEmpty()) {
            Toast.makeText(this, "Por favor especifica tu género", Toast.LENGTH_SHORT).show()
            return false
        }

        // Si discapacidad otra está marcada, el texto no debe estar vacío
        if (discapacidadOtraChecked && discapacidadOtraTextoStr.isEmpty()) {
            Toast.makeText(this, "Por favor especifica la discapacidad", Toast.LENGTH_SHORT).show()
            return false
        }

        // Contraseña mínimo 6 caracteres
        if (contrasena.isEmpty()) {
            Toast.makeText(this, "Ingresa una contraseña", Toast.LENGTH_SHORT).show()
            return false
        }
        if (contrasena.length < 6) {
            Toast.makeText(this, "La contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show()
            return false
        }

        // Contraseñas deben coincidir
        if (contrasena != confirmarContrasena) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
            return false
        }

        // Términos obligatorios
        if (!checkTerminos.isChecked) {
            Toast.makeText(this, "Debes aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }

    private fun validarFormatoFecha(fecha: String): Boolean {
        val regex = Regex("""^\d{2}/\d{2}/\d{4}$""") // formato dd/MM/yyyy con barras
        if (!fecha.matches(regex)) return false

        val parts = fecha.split("/")
        val dia = parts[0].toInt()
        val mes = parts[1].toInt()
        val anio = parts[2].toInt()

        if (mes !in 1..12) return false
        if (dia !in 1..31) return false

        return true
    }



    private fun registrarUsuario() {
        val nombre = findViewById<TextInputEditText>(R.id.nombreCompleto).text.toString()
        val curp = findViewById<TextInputEditText>(R.id.curp).text.toString()
        val fechaNacimiento = findViewById<TextInputEditText>(R.id.fechaNacimiento).text.toString()
        val telefono = findViewById<TextInputEditText>(R.id.telefono).text.toString()
        val generoSeleccionado = spinnerGenero.text.toString()
        val generoEspecifico = generoSeleccionado
        val generoOtroTexto = if (generoSeleccionado == "Otro") generoOtro.text.toString() else null

        val escuela = findViewById<TextInputEditText>(R.id.escuelaProveniente).text.toString()
        val municipio = findViewById<TextInputEditText>(R.id.municipio).text.toString()
        val estado = findViewById<TextInputEditText>(R.id.estado).text.toString()
        val lenguaIndigena = findViewById<TextInputEditText>(R.id.lenguaIndigena).text.toString()

        val discapacidadVisual = findViewById<MaterialCheckBox>(R.id.checkVisual).isChecked
        val discapacidadAuditiva = findViewById<MaterialCheckBox>(R.id.checkAuditiva).isChecked
        val discapacidadMotriz = findViewById<MaterialCheckBox>(R.id.checkMotriz).isChecked
        val discapacidadOtra = checkOtra.isChecked
        val discapacidadOtraTexto = if (discapacidadOtra) discapacidadOtraTexto.text.toString() else null

        val correo = findViewById<TextInputEditText>(R.id.correo).text.toString()
        val usuario = findViewById<TextInputEditText>(R.id.nombreUsuario).text.toString()
        val contrasena = findViewById<TextInputEditText>(R.id.contrasena).text.toString()

        val aspirante = Aspirante(
            nombreCompleto = nombre,
            curp = curp,
            fechaNacimiento = fechaNacimiento,
            telefono = telefono,
            genero = generoEspecifico,
            genero_otro = generoOtroTexto,
            escuela_procedencia = escuela,
            municipio = municipio,
            estado = estado,
            lengua_indigena = lenguaIndigena,
            discapacidad_visual = discapacidadVisual,
            discapacidad_auditiva = discapacidadAuditiva,
            discapacidad_motriz = discapacidadMotriz,
            discapacidad_otra = discapacidadOtra,
            discapacidad_otra_texto = discapacidadOtraTexto,
            correo = correo,
            usuario = usuario,
            contrasena = contrasena
        )

        val call = RetrofitClient.instance.registrarAspirante(aspirante)
        call.enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@RegisterActivity, "Registro exitoso", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
                    finish()
                } else {
                    val errorBody = response.errorBody()?.string()

                    // 👇 Esto muestra el error en un Toast
                    Toast.makeText(this@RegisterActivity, "Error ${response.code()}:\n$errorBody", Toast.LENGTH_LONG).show()

                    // 👇 Esto imprime el error en Logcat (ventana inferior de Android Studio)
                    Log.e("RegistroError", errorBody ?: "Sin detalles del servidor")
                }
            }


            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(this@RegisterActivity, "Error de conexión: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
