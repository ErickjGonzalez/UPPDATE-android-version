package com.example.uppdate.Carreras

import com.google.gson.annotations.SerializedName

data class Carrera(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val coordinador: String,
    val duracion: String?,
    @SerializedName("plan_estudios_url") val planEstudiosUrl: String?,
    val modalidad: String?,
    @SerializedName("perfil_ingreso") val perfilIngreso: String?,
    @SerializedName("perfil_egreso") val perfilEgreso: String?,
    @SerializedName("campo_profesional") val campoProfesional: String?,
    @SerializedName("areas_especializacion") val areasEspecializacion: String?,
    val testimonios: String?,
    @SerializedName("ubicacion_edificio") val ubicacionEdificio: String? = null // si lo agregas después
)
