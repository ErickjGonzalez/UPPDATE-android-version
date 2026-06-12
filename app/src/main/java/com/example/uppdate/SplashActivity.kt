package com.example.uppdate

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.uppdate.LoginScreen.LoginActivity // ✅ Asegúrate de tener este import
import com.example.uppdate.Principal.MainScreen
import com.example.uppdate.MainActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({
            // 🔁 Redirige al LoginActivity en lugar de MainActivity
            startActivity(Intent(this, MainActivity ::class.java))
            finish()
        }, 1500) // 3 segundos
    }
}
