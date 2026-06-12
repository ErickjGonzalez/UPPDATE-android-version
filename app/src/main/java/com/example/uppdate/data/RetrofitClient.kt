package com.example.uppdate.data

import com.example.uppdate.data.ApiService // ✅ tu interfaz real
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "http://10.0.27.186:8000/api/" // Usa tu IP si pruebas en dispositivo físico

    val instance: ApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        retrofit.create(ApiService::class.java)
    }
}
