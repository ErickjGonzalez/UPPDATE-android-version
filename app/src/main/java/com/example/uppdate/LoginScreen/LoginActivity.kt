package com.example.uppdate.LoginScreen

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.text.InputType
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.uppdate.BaseActivity
import com.example.uppdate.MainActivity
import com.example.uppdate.Perfil.ProfileActivity
import com.example.uppdate.R
import com.example.uppdate.Recuperacion.RecuperarAccesoActivity
import com.example.uppdate.Register.RegisterActivity
import com.example.uppdate.data.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.text.SimpleDateFormat
import java.util.*

class LoginActivity : BaseActivity() {

    private lateinit var usernameEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var togglePasswordVisibility: ImageView
    private lateinit var rememberSwitch: Switch
    private lateinit var loginButton: Button
    private lateinit var forgotPasswordText: TextView
    private lateinit var registerText: TextView

    private var passwordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Vincular vistas con IDs
        usernameEditText = findViewById(R.id.usernameEditText)
        passwordEditText = findViewById(R.id.passwordEditText)
        togglePasswordVisibility = findViewById(R.id.togglePasswordVisibility)
        rememberSwitch = findViewById(R.id.rememberSwitch)
        loginButton = findViewById(R.id.loginButton)
        forgotPasswordText = findViewById(R.id.forgotPasswordText)
        registerText = findViewById(R.id.registerText)

        togglePasswordVisibility.setOnClickListener {
            passwordVisible = !passwordVisible
            passwordEditText.inputType = if (passwordVisible) {
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            } else {
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            }
            togglePasswordVisibility.setImageResource(
                if (passwordVisible) R.drawable.ic_eye_on else R.drawable.ic_eye_off
            )
            passwordEditText.setSelection(passwordEditText.text.length)
        }

        forgotPasswordText.setOnClickListener {
            // Redirigir a la pantalla de recuperación de acceso
            val intent = Intent(this, RecuperarAccesoActivity::class.java)
            startActivity(intent)
        }

        registerText.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        loginButton.setOnClickListener {
            val username = usernameEditText.text.toString().trim()
            val password = passwordEditText.text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Por favor ingresa usuario y contraseña", Toast.LENGTH_SHORT).show()
            } else {
                login(username, password)
            }
        }
    }

    private fun login(username: String, password: String) {
        val loginRequest = LoginRequest(username, password)

        RetrofitClient.instance.login(loginRequest).enqueue(object : Callback<LoginResponse> {
            override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                if (response.isSuccessful && response.body() != null) {
                    val usuario = response.body()!!.aspirante
                    val nombre = usuario?.nombre_completo ?: "Aspirante"
                    val userId = usuario?.id.toString() // Obtener el ID del usuario

                    Toast.makeText(this@LoginActivity, "Bienvenido, $nombre", Toast.LENGTH_SHORT).show()

                    // Guardar el nombre del usuario, userId y la última sesión
                    saveUserData(nombre, userId)

                    // Redirige a la pantalla principal
                    val intent = Intent(this@LoginActivity, MainActivity::class.java)
                    startActivity(intent)
                    finish()

                } else {
                    Toast.makeText(this@LoginActivity, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                Toast.makeText(this@LoginActivity, "Error de conexión: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun saveUserData(userName: String, userId: String) {
        // Obtener la fecha actual para la última sesión
        val currentDate = SimpleDateFormat("dd/MM/yy", Locale.getDefault()).format(Date())

        // Guardar el nombre, el userId y la última sesión en SharedPreferences
        val sharedPreferences: SharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE)
        val editor = sharedPreferences.edit()

        // Guardar el nombre, userId y la última sesión
        editor.putString("userName", userName)
        editor.putString("userId", userId)  // Guardar el userId
        editor.putString("lastLogin", currentDate)

        // Aplicar los cambios
        editor.apply()
    }
}



