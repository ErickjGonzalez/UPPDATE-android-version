package com.example.uppdate.Eventos


data class ConvocatoriaResponse(
    val status: Boolean,
    val message: String? = null,
    val convocatoria: Convocatoria
)