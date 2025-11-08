package com.example.weatherapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.BuildConfig
import com.example.weatherapp.api.RetrofitInstance
import com.example.weatherapp.api.WeatherModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel: ViewModel() {
    private var _uiState = MutableStateFlow<WeatherModel?>(value = null)
    val uiState: StateFlow<WeatherModel?> = _uiState.asStateFlow()
    private val weatherAPI = RetrofitInstance.getInstance()

    fun getWeather(location: String) {
        viewModelScope.launch {
            try {
                _uiState.value = weatherAPI.getData(location = location, apiKey = BuildConfig.API_KEY)
            } catch (e: Exception) {
                _uiState.value = null
            }
        }
    }
}
