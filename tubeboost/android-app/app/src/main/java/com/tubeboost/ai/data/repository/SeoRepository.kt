package com.tubeboost.ai.data.repository

import android.content.Context
import com.tubeboost.ai.data.local.AppDatabase
import com.tubeboost.ai.data.local.HistoryEntity
import com.tubeboost.ai.data.remote.ApiClient
import com.tubeboost.ai.data.remote.GenerateRequest
import com.tubeboost.ai.utils.Constants
import com.tubeboost.ai.utils.NetworkUtils
import kotlinx.coroutines.flow.Flow

sealed class SeoResult {
    data class Success(val content: String) : SeoResult()
    data class Error(val message: String) : SeoResult()
    object NetworkError : SeoResult()
    object Loading : SeoResult()
}

class SeoRepository(private val context: Context) {

    private val apiService = ApiClient.apiService
    private val historyDao = AppDatabase.getInstance(context).historyDao()

    // ─── Remote ───────────────────────────────────────────────────────────────

    suspend fun generate(topic: String, type: String): SeoResult {
        if (!NetworkUtils.isNetworkAvailable(context)) {
            return SeoResult.NetworkError
        }

        return try {
            val response = apiService.generate(GenerateRequest(topic = topic, type = type))

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    SeoResult.Success(body.result)
                } else {
                    SeoResult.Error("Empty response from server")
                }
            } else {
                val errorMsg = when (response.code()) {
                    400 -> "Invalid request. Please check your input."
                    429 -> "Too many requests. Please wait a moment."
                    500, 502, 503 -> "Server error. Please try again later."
                    504 -> "Request timed out. Please try again."
                    else -> "Error ${response.code()}: Please try again."
                }
                SeoResult.Error(errorMsg)
            }
        } catch (e: java.net.SocketTimeoutException) {
            SeoResult.Error("Connection timed out. Please check your internet and try again.")
        } catch (e: java.net.UnknownHostException) {
            SeoResult.NetworkError
        } catch (e: Exception) {
            SeoResult.Error("Unexpected error: ${e.message ?: "Please try again."}")
        }
    }

    // ─── Local History ────────────────────────────────────────────────────────

    suspend fun saveToHistory(topic: String, type: String, result: String): Long {
        val entry = HistoryEntity(topic = topic, type = type, result = result)
        historyDao.trimToMaxEntries(Constants.MAX_HISTORY_ENTRIES - 1)
        return historyDao.insert(entry)
    }

    fun getAllHistory(): Flow<List<HistoryEntity>> =
        historyDao.getAllHistory(Constants.MAX_HISTORY_ENTRIES)

    fun getHistoryByType(type: String): Flow<List<HistoryEntity>> =
        historyDao.getHistoryByType(type)

    suspend fun deleteHistoryItem(id: Long) = historyDao.deleteById(id)

    suspend fun clearAllHistory() = historyDao.clearAll()

    suspend fun getHistoryCount(): Int = historyDao.getCount()
}
