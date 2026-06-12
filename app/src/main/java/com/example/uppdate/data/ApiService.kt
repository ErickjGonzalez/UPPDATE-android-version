package com.example.uppdate.data

import com.example.uppdate.Carreras.Carrera
import com.example.uppdate.Carreras.CarreraResponse
import com.example.uppdate.Eventos.Convocatoria
import com.example.uppdate.Eventos.ConvocatoriaResponse
import com.example.uppdate.Eventos.ConvocatoriasListResponse
import com.example.uppdate.LoginScreen.LoginRequest
import com.example.uppdate.LoginScreen.LoginResponse
import com.example.uppdate.Perfil.UpdateUserRequest
import com.example.uppdate.Perfil.UserApiResponse
import com.example.uppdate.Register.Aspirante
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.*

interface ApiService {
    @POST("aspirantes/register")
    fun registrarAspirante(@Body aspirante: Aspirante): Call<Void>

    @POST("login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    @GET("public/carreras")
    fun getCarreras(): Call<CarreraResponse>

    @GET("public/carreras/{id}")
    fun getCarreraById(@Path("id") carreraId: Int): Call<Carrera>

    // ✅ API de convocatorias públicas - CORREGIDO
    @GET("public/convocatorias/publicadas")
    fun getConvocatoriasPublicadas(): Call<ConvocatoriasListResponse>

    @GET("public/convocatorias/publicadas")
    fun getConvocatoriasFiltradas(
        @Query("tipo") tipo: String? = null,
        @Query("search") search: String? = null
    ): Call<ConvocatoriasListResponse>

    @GET("public/convocatorias/publicadas/{id}")
    fun getConvocatoriaPublicada(@Path("id") id: Int): Call<ConvocatoriaResponse>

    // Para ver PDF directamente
    @GET("public/convocatorias/{id}/pdf")
    @Streaming
    fun verPdfConvocatoria(@Path("id") id: Int): Call<ResponseBody>

    @PUT("public/aspirantes/{id}")
    fun updateUser(
        @Path("id") userId: Int,
        @Body updatedUser: UpdateUserRequest
    ): Call<ResponseBody>

    @GET("public/aspirantes/{id}")
    fun getUserData(@Path("id") userId: Int): Call<UserApiResponse>
}