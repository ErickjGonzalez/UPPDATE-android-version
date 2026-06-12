package com.example.uppdate.LoginScreen


data class LoginResponse(
    val status: String,
    val message: String,
    val aspirante: AspiranteData?
)

data class AspiranteData(
    val id: Int,
    val nombre_completo: String,
    val usuario: String,
    val correo: String
)
