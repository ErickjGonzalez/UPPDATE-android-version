package com.example.uppdate.Perfil

data class UpdateUserRequest(
    val nombre_completo: String,
    val correo: String,
    val telefono: String,
    val fecha_nacimiento: String,
    val municipio: String,
    val lengua_indigena: String,
    val discapacidad_visual: Int,     // <- CAMBIAR
    val discapacidad_auditiva: Int,   // <- CAMBIAR
    val discapacidad_motriz: Int,     // <- CAMBIAR
    val discapacidad_otra: Int,       // <- CAMBIAR
    val discapacidad_otra_texto: String?
)



