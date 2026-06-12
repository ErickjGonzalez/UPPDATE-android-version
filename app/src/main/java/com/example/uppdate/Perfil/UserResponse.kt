package com.example.uppdate.Perfil

import com.google.gson.annotations.SerializedName

data class UserResponse(
    val aspirante: UserData
)

data class UserData(
    val id: Int,
    @SerializedName("nombre_completo") val nombreCompleto: String?,
    @SerializedName("correo") val correo: String?,
    @SerializedName("telefono") val telefono: String?,
    @SerializedName("fecha_nacimiento") val fechaNacimiento: String?,
    @SerializedName("municipio") val municipio: String?,
    @SerializedName("lengua_indigena") val lenguaIndigena: String?,
    @SerializedName("discapacidad_visual") val discapacidadVisual: Boolean,
    @SerializedName("discapacidad_auditiva") val discapacidadAuditiva: Boolean,
    @SerializedName("discapacidad_motriz") val discapacidadMotriz: Boolean,
    @SerializedName("discapacidad_otra") val discapacidadOtra: Boolean,
    @SerializedName("discapacidad_otra_texto") val discapacidadOtraTexto: String?
)




