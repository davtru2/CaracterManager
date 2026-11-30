package com.example.caractermanager.datos

import com.example.caractermanager.datos.objetos.Spell
import com.example.caractermanager.datos.objetos.SpellsResposta
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.http.GET
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Path

interface ApiService {
    @GET("spells")
    suspend fun getSpells(): SpellsResposta
    @GET("spells/{index}")
    suspend fun getSpell(@Path("index") index: String): Spell

    companion object {
        fun create(): ApiService {
            val json = Json { ignoreUnknownKeys = true; coerceInputValues = true }
            val tipus = "application/json".toMediaType()
            return Retrofit.Builder()
                .baseUrl("https://www.dnd5eapi.co/api/2024/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService::class.java)
        }
    }
}
