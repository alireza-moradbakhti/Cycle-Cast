package com.example.cyclecast.data.repository

import com.example.cyclecast.R
import com.example.cyclecast.core.utils.AppConstants
import com.example.cyclecast.core.helper.Resource
import com.example.cyclecast.data.remote.WeatherApi
import com.example.cyclecast.domain.model.WeatherResponse
import com.example.cyclecast.domain.provider.ResourceProvider
import com.example.cyclecast.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException


class WeatherRepositoryImpl(
    private val weatherApi: WeatherApi,
    private val resourceProvider: ResourceProvider
) : WeatherRepository {


    override fun getWeatherForecast(
        lat: Double,
        lon: Double
    ): Flow<Resource<WeatherResponse>> = flow {
        emit(Resource.Loading())
        try {
            val response = weatherApi.getWeatherForecast(
                lat = lat,
                lon = lon,
                apiKey = AppConstants.WEATHER_API_KEY
            )
            emit(Resource.Success(response))
        } catch (e: IOException) {
            emit(Resource.Error(resourceProvider.getString(R.string.error_network)))
        } catch (e: Exception) {
            emit(
                Resource.Error(
                    resourceProvider.getString(
                        R.string.error_generic,
                        e.message ?: resourceProvider.getString(R.string.error_unknown)
                    )
                )
            )
        }
    }


}