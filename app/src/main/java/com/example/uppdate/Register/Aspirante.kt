package com.example.uppdate.Register

import com.google.gson.annotations.SerializedName

data class Aspirante(
    @SerializedName("nombre_completo") val nombreCompleto: String,
    val curp: String,
    @SerializedName("fecha_nacimiento") val fechaNacimiento: String,
    val telefono: String,
    val genero: String,
    val genero_otro: String? = "",
    val escuela_procedencia: String? = "",
    val municipio: String? = "",
    val estado: String? = "",
    val lengua_indigena: String? = "",
    val discapacidad_visual: Boolean = false,
    val discapacidad_auditiva: Boolean = false,
    val discapacidad_motriz: Boolean = false,
    val discapacidad_otra: Boolean = false,
    val discapacidad_otra_texto: String? = "",
    val correo: String,
    val usuario: String,
    @SerializedName("password") val contrasena: String
)

