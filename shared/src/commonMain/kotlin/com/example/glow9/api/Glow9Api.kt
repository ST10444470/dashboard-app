package com.example.glow9.api

import com.example.glow9.auth.UserProfile
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

class Glow9Api {
    private val httpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                useAlternativeNames = false
            })
        }
    }

    private val baseUrl = "https://api.glow9.co.za" // Hypothetical endpoint

    suspend fun login(email: String): UserProfile {
        return httpClient.post("$baseUrl/auth/login") {
            setBody(mapOf("email" to email))
        }.body()
    }

    suspend fun updateProfile(user: UserProfile): UserProfile {
        return httpClient.put("$baseUrl/profile") {
            setBody(user)
        }.body()
    }
}
