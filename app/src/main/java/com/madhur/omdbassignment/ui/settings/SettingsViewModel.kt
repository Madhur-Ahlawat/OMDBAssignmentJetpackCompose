package com.madhur.omdbassignment.ui.settings

import androidx.lifecycle.ViewModel
import com.madhur.omdbassignment.data.local.ApiKeyManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

data class SettingsUiState(
    val apiKey: String = "",
    val hasExistingKey: Boolean = false,
    val isSaved: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val apiKeyManager: ApiKeyManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        loadExistingKey()
    }

    private fun loadExistingKey() {
        val existingKey = apiKeyManager.getApiKey()
        _uiState.value = _uiState.value.copy(
            apiKey = existingKey ?: "",
            hasExistingKey = !existingKey.isNullOrBlank()
        )
    }

    fun onApiKeyChange(newKey: String) {
        _uiState.value = _uiState.value.copy(
            apiKey = newKey,
            isSaved = false,
            errorMessage = null
        )
    }

    fun saveApiKey() {
        val apiKey = _uiState.value.apiKey.trim()
        
        if (apiKey.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "API key cannot be empty"
            )
            return
        }

        if (apiKey.length < 8) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "API key seems too short"
            )
            return
        }

        apiKeyManager.saveApiKey(apiKey)
        _uiState.value = _uiState.value.copy(
            isSaved = true,
            hasExistingKey = true,
            errorMessage = null
        )
    }

    fun clearApiKey() {
        apiKeyManager.clearApiKey()
        _uiState.value = SettingsUiState()
    }

    fun dismissSavedMessage() {
        _uiState.value = _uiState.value.copy(isSaved = false)
    }
}

