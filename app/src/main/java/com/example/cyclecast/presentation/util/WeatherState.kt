package com.example.cyclecast.presentation.util

import com.example.cyclecast.domain.model.WeatherResponse

data class WeatherState(
    val isLoading: Boolean = false,
    val weatherData: WeatherResponse? = null,
    val error: String? = null
)
