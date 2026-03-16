package com.tubeboost.ai.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @POST("generate")
    suspend fun generate(@Body request: GenerateRequest): Response<GenerateResponse>

    @GET("health")
    suspend fun health(): Response<Map<String, String>>
}
