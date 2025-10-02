package com.example.cyclecast.domain.repository

import com.example.cyclecast.core.helper.Resource
import com.example.cyclecast.domain.model.WeatherResponse
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {
    fun getWeatherForecast(lat: Double, lon: Double): Flow<Resource<WeatherResponse>>
}