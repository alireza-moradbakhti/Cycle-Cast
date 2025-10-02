package com.example.cyclecast.presentation.viewmodel

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cyclecast.R
import com.example.cyclecast.core.helper.Resource
import com.example.cyclecast.domain.model.CycleCastScore
import com.example.cyclecast.domain.model.DailyForecast
import com.example.cyclecast.domain.model.Temperature
import com.example.cyclecast.domain.model.WeatherResponse
import com.example.cyclecast.domain.provider.ContextProvider
import com.example.cyclecast.domain.provider.ResourceProvider
import com.example.cyclecast.domain.usecase.CalculateBikeRidingScoreUseCase
import com.example.cyclecast.domain.usecase.GetWeatherForecastUseCase
import com.example.cyclecast.presentation.util.WeatherState
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.Priority
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * A ViewModel responsible for fetching weather data, managing location permissions,
 * and calculating a bike riding score based on the forecast.
 *
 * This class orchestrates the data flow from the location and network layers to the UI,
 * handling various states like loading, success, and error. It exposes state via
 * [StateFlow] and [State] for use in Jetpack Compose UI.
 *
 * @property weatherForecastUseCase The use case for fetching weather data.
 * @property calculateBikeRidingScoreUseCase The use case for calculating the bike riding score.
 * @property resourceProvider Provides access to string resources.
 * @property contextProvider Provides application context.
 * @property fusedLocationClient The client for retrieving the device's location.
 */
class WeatherViewModel(
    private val weatherForecastUseCase: GetWeatherForecastUseCase,
    private val calculateBikeRidingScoreUseCase: CalculateBikeRidingScoreUseCase,
    private val resourceProvider: ResourceProvider,
    private val contextProvider: ContextProvider,
    private val fusedLocationClient: FusedLocationProviderClient
) : ViewModel() {

    /**
     * Represents the state of location permission.
     * `true` if permission is granted, `false` otherwise.
     */
    private val _locationPermissionGranted = mutableStateOf(false)
    val locationPermissionGranted: State<Boolean> = _locationPermissionGranted

    /**
     * The main state flow for the weather forecast data.
     * Contains the weather data, loading status, and error messages.
     */
    private val _state = MutableStateFlow(WeatherState())
    val state: StateFlow<WeatherState> = _state.asStateFlow()

    /**
     * The state flow containing a list of daily forecasts paired with their calculated
     * bike riding scores.
     */
    private val _scoreState =
        MutableStateFlow<List<Pair<DailyForecast, CycleCastScore>>>(emptyList())
    val scoreState = _scoreState.asStateFlow()

    /**
     * Checks if the app has been granted fine location permission.
     * If granted, it triggers the location fetching process.
     */
    fun checkLocationPermission() {
        val hasPermissions =
            ContextCompat.checkSelfPermission(
                contextProvider.appContext,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

        _locationPermissionGranted.value = hasPermissions

        if (hasPermissions) getCurrentLocation()
    }

    /**
     * Fetches the current location of the device with high accuracy.
     * If successful, it calls [fetchWeatherForecast] with the coordinates.
     * Handles potential failures by updating the state with an error message.
     */
    private fun getCurrentLocation() {
        if (
            ContextCompat.checkSelfPermission(
                contextProvider.appContext,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            fusedLocationClient.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY, null
            ).addOnSuccessListener { location: Location? ->
                location?.let {
                    fetchWeatherForecast(it.latitude, it.longitude)
                }
            }.addOnFailureListener {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = resourceProvider.getString(
                        R.string.error_fetch_location,
                        it.message ?: resourceProvider.getString(R.string.error_unknown)
                    )
                )
            }
        }

    }

    /**
     * Fetches the weather forecast from the use case based on the provided latitude and longitude.
     * It observes the flow and updates the UI state with success, error, or loading status.
     *
     * @param lat The latitude coordinate.
     * @param lon The longitude coordinate.
     */
    private fun fetchWeatherForecast(lat: Double, lon: Double) {
        weatherForecastUseCase(lat, lon)
            .onEach { result ->
                when (result) {
                    is Resource.Success -> {
                        val dailyForecast = processForecastIntoDaily(result.data ?: return@onEach)
                        val scores = dailyForecast.map { forecast ->
                            forecast to calculateBikeRidingScoreUseCase(forecast)
                        }

                        _scoreState.value = scores
                        _state.update {
                            it.copy(
                                weatherData = result.data.copy(daily = dailyForecast),
                                isLoading = false,
                                error = null
                            )
                        }
                    }

                    is Resource.Error -> {
                        _state.update {
                            it.copy(
                                weatherData = null,
                                isLoading = false,
                                error = resourceProvider.getString(
                                    R.string.error_fetch_data,
                                    result.message ?: ""
                                )
                            )
                        }
                        _scoreState.value = emptyList()
                    }

                    is Resource.Loading -> {
                        _state.update {
                            it.copy(
                                isLoading = true,
                                error = null
                            )
                        }
                    }
                }
            }.launchIn(viewModelScope)
    }

    /**
     * Processes the raw weather response into a list of daily forecasts.
     * This function groups the raw forecast data by date to create a simplified,
     * daily-level forecast with min/max temperatures and the most common weather condition.
     *
     * @param response The raw [WeatherResponse] from the API.
     * @return A [List] of [DailyForecast] objects.
     */
    private fun processForecastIntoDaily(response: WeatherResponse): List<DailyForecast> {
        val dailyForecasts = mutableListOf<DailyForecast>()
        val dateFormat =
            SimpleDateFormat(resourceProvider.getString(R.string.date_format), Locale.getDefault())

        // Group weather items by date
        val dailyGroups = response.list.groupBy { item ->
            dateFormat.format(Date(item.date * 1000)) // Convert seconds to milliseconds
        }

        dailyGroups.values.forEach { dayForecast ->
            if (dayForecast.isNotEmpty()) {
                val firstForecast = dayForecast.first()
                val maxTemp = dayForecast.maxOf { it.main.tempMax }
                val minTemp = dayForecast.minOf { it.main.tempMin }
                val avgHumidity = dayForecast.map { it.main.humidity }.average().toInt()
                val avgWindSpeed = dayForecast.map { it.wind.speed }.average()
                val avgPrecipitation = dayForecast.map { it.precipitationProbability }.average()

                val mostCommonWeather = dayForecast
                    .flatMap { it.weather }
                    .groupBy { it.id }
                    .maxByOrNull { it.value.size }
                    ?.value?.first() ?: firstForecast.weather.first()


                val dailyForecast = DailyForecast(
                    date = firstForecast.date,
                    temperature = Temperature(
                        day = firstForecast.main.temp,
                        min = minTemp,
                        max = maxTemp,
                        night = firstForecast.main.temp,
                    ),
                    weather = listOf(mostCommonWeather),
                    humidity = avgHumidity,
                    windSpeed = avgWindSpeed,
                    precipitationProbability = avgPrecipitation,
                )

                dailyForecasts.add(dailyForecast)


            }
        }
        return dailyForecasts.take(7) // Limit to next 7 days
    }



}


