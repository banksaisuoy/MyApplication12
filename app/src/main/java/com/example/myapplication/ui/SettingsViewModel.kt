package com.example.myapplication.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SettingsViewModel(private val repository: SettingsRepository) : ViewModel() {

    private val _isDarkModeEnabled = MutableStateFlow(repository.isDarkModeEnabledSync())
    val isDarkModeEnabled: StateFlow<Boolean> = _isDarkModeEnabled.asStateFlow()

    private val _isNotificationsEnabled = MutableStateFlow(repository.isNotificationsEnabledSync())
    val isNotificationsEnabled: StateFlow<Boolean> = _isNotificationsEnabled.asStateFlow()

    init {
        // Values initialized synchronously
    }

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            repository.saveDarkModeEnabled(enabled)
            _isDarkModeEnabled.value = enabled
        }
    }

    fun setNotifications(enabled: Boolean) {
        viewModelScope.launch {
            repository.saveNotificationsEnabled(enabled)
            _isNotificationsEnabled.value = enabled
        }
    }
}

class SettingsViewModelFactory(private val repository: SettingsRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SettingsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SettingsViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
