package com.tubeboost.ai.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tubeboost.ai.data.repository.SeoRepository
import com.tubeboost.ai.data.repository.SeoResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ResultUiState(
    val isLoading: Boolean = false,
    val result: String? = null,
    val previewResult: String? = null,    // 30% of result shown before ad
    val isFullResultUnlocked: Boolean = false,
    val errorMessage: String? = null,
    val isNetworkError: Boolean = false,
    val isSaved: Boolean = false,
    val topic: String = "",
    val type: String = ""
)

class ResultViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = SeoRepository(application)

    private val _uiState = MutableStateFlow(ResultUiState())
    val uiState: StateFlow<ResultUiState> = _uiState.asStateFlow()

    fun generate(topic: String, type: String) {
        _uiState.value = ResultUiState(
            isLoading = true,
            topic = topic,
            type = type
        )

        viewModelScope.launch {
            when (val result = repository.generate(topic, type)) {
                is SeoResult.Success -> {
                    val fullResult = result.content
                    val previewLength = (fullResult.length * 0.30f).toInt().coerceAtLeast(50)
                    val preview = fullResult.take(previewLength) + "...\n\n🔒 Watch a short ad to unlock the full result"

                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        result = fullResult,
                        previewResult = preview,
                        isFullResultUnlocked = false,
                        errorMessage = null,
                        isNetworkError = false
                    )
                }

                is SeoResult.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = result.message,
                        isNetworkError = false
                    )
                }

                SeoResult.NetworkError -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isNetworkError = true,
                        errorMessage = "No internet connection. Please check your network and try again."
                    )
                }

                SeoResult.Loading -> { /* handled by isLoading */ }
            }
        }
    }

    fun unlockFullResult() {
        _uiState.value = _uiState.value.copy(isFullResultUnlocked = true)
    }

    fun saveToHistory() {
        val state = _uiState.value
        val resultToSave = state.result ?: return

        viewModelScope.launch {
            try {
                repository.saveToHistory(
                    topic = state.topic,
                    type = state.type,
                    result = resultToSave
                )
                _uiState.value = state.copy(isSaved = true)
            } catch (e: Exception) {
                // Non-critical, silently fail
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(
            errorMessage = null,
            isNetworkError = false
        )
    }

    fun retry() {
        val state = _uiState.value
        if (state.topic.isNotBlank() && state.type.isNotBlank()) {
            generate(state.topic, state.type)
        }
    }
}
