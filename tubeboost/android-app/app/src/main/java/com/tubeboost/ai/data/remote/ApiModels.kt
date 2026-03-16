package com.tubeboost.ai.data.remote

import com.google.gson.annotations.SerializedName

/**
 * Request body for POST /generate
 */
data class GenerateRequest(
    @SerializedName("topic") val topic: String,
    @SerializedName("type") val type: String
)

/**
 * Successful response from POST /generate
 */
data class GenerateResponse(
    @SerializedName("result") val result: String,
    @SerializedName("topic") val topic: String,
    @SerializedName("type") val type: String,
    @SerializedName("generatedAt") val generatedAt: String
)

/**
 * Error response wrapper
 */
data class ErrorResponse(
    @SerializedName("error") val error: String
)
