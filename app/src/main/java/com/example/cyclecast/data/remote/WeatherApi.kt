package com.example.cyclecast.data.remote

import com.example.cyclecast.core.utils.AppConstants
import com.example.cyclecast.domain.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {

    @GET("forecast")
    suspend fun getWeatherForecast(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("appid") apiKey: String,
        @Query("units") units: String = AppConstants.UNIT_METRIC
    ): WeatherResponse
}