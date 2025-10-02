package com.example.cyclecast.domain.usecase

import com.example.cyclecast.domain.repository.WeatherRepository


class GetWeatherForecastUseCase(
    private val repository: WeatherRepository
) {
    operator fun invoke(lat: Double, lon: Double) = repository.getWeatherForecast(lat, lon)
}