package com.madhur.omdbassignment.data.local

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages the OMDB API key using secure encrypted storage.
 */
@Singleton
class ApiKeyManager @Inject constructor(
    private val securePreferences: SecurePreferences
) {
    private val _apiKeyState = MutableStateFlow(getApiKey())
    val apiKeyState: StateFlow<String?> = _apiKeyState.asStateFlow()

    /**
     * Check if API key is configured
     */
    fun hasApiKey(): Boolean {
        return securePreferences.contains(KEY_API_KEY) && 
               !securePreferences.getString(KEY_API_KEY).isNullOrBlank()
    }

    /**
     * Get the stored API key
     */
    fun getApiKey(): String? {
        return securePreferences.getString(KEY_API_KEY)
    }

    /**
     * Save the API key securely
     */
    fun saveApiKey(apiKey: String) {
        securePreferences.saveString(KEY_API_KEY, apiKey)
        _apiKeyState.value = apiKey
    }

    /**
     * Clear the stored API key
     */
    fun clearApiKey() {
        securePreferences.remove(KEY_API_KEY)
        _apiKeyState.value = null
    }

    companion object {
        private const val KEY_API_KEY = "omdb_api_key"
    }
}

