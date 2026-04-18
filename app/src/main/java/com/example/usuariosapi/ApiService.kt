package com.example.usuariosapi

import retrofit2.http.GET

interface ApiService {
    @GET("usuarios")
    suspend fun getUsuarios(): List<Usuario>
}