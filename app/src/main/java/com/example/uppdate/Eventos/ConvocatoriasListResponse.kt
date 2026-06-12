package com.example.uppdate.Eventos

data class ConvocatoriasListResponse(
    val status: Boolean,
    val message: String? = null,
    val convocatorias: PaginatedResponse<Convocatoria>  // ✅ CORREGIDO: Ya no es List, es PaginatedResponse
)