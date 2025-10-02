package com.example.cyclecast.domain.usecase

import com.example.cyclecast.R
import com.example.cyclecast.domain.model.CycleCastFactor
import com.example.cyclecast.domain.model.CycleCastRecommendation
import com.example.cyclecast.domain.model.CycleCastScore
import com.example.cyclecast.domain.model.DailyForecast
import com.example.cyclecast.domain.model.Weather
import com.example.cyclecast.domain.provider.ResourceProvider

class CalculateBikeRidingScoreUseCase(
    private val resourceProvider: ResourceProvider
) {
    operator fun invoke(forecast: DailyForecast): CycleCastScore {
        val factors = mutableListOf<CycleCastFactor>()

        // final weight is 1 / 0.25+0.20+0.25+0.20+0.10=1
        // Temperature factor (optimal: 15-25°C)
        val tempScore = calculateTemperatureScore(forecast.temperature.max)
        factors.add(
            CycleCastFactor(
                name = resourceProvider.getString(R.string.factor_temperature),
                score = tempScore,
                weight = 0.25,
                description = getTemperatureDescription(forecast.temperature.max),
                icon = getTemperatureIcon(forecast.temperature.max)
            )
        )

        // Wind factor (optimal: < 15 km/h)
        val windScore = calculateWindScore(forecast.windSpeed)
        factors.add(
            CycleCastFactor(
                name = resourceProvider.getString(R.string.factor_wind),
                score = windScore,
                weight = 0.20,
                description = getWindDescription(forecast.windSpeed),
                icon = getWindIcon(forecast.windSpeed)
            )
        )

        // Precipitation factor (optimal: 0%)
        val precipScore = calculatePrecipitationScore(forecast.precipitationProbability)
        factors.add(
            CycleCastFactor(
                name = resourceProvider.getString(R.string.factor_precipitation),
                score = precipScore,
                weight = 0.25,
                description = getPrecipitationDescription(forecast.precipitationProbability),
                icon = getPrecipitationIcon(forecast.precipitationProbability)
            )
        )

        // Weather condition factor (e.g., clear, rain, snow)
        val weatherScore = calculateWeatherScore(forecast.weather.firstOrNull())
        factors.add(
            CycleCastFactor(
                name = resourceProvider.getString(R.string.factor_weather),
                score = weatherScore,
                weight = 0.20,
                description = getWeatherDescription(forecast.weather.firstOrNull()),
                icon = getWeatherIcon(forecast.weather.firstOrNull())
            )
        )

        // Humidity factor (optimal: 40-60%)
        val humidityScore = calculateHumidityScore(forecast.humidity)
        factors.add(
            CycleCastFactor(
                name = resourceProvider.getString(R.string.factor_humidity),
                score = humidityScore,
                weight = 0.10,
                description = getHumidityDescription(forecast.humidity),
                icon = getHumidityIcon(forecast.humidity)
            )
        )

        // Calculate weighted average score from all factors
        val totalScore = factors.sumOf { it.score * it.weight }.toInt()

        // Return the final score, recommendation, and details
        return CycleCastScore(
            score = totalScore,
            recommendation = getRecommendation(totalScore),
            factors = factors,
            overallRating = getOverallRating(totalScore)
        )
    }

    // Calculate score based on temperature (°C)
    private fun calculateTemperatureScore(temp: Double): Int {
        return when {
            temp < -10 -> 0 // Too cold
            temp < 0 -> 20
            temp < 10 -> 60
            temp in 15.0..25.0 -> 100 // Optimal range
            temp < 30 -> 80
            temp < 35 -> 40
            else -> 10 // Too hot
        }
    }

    // Calculate score based on wind speed (m/s)
    private fun calculateWindScore(windSpeed: Double): Int {
        val windKmh = windSpeed * 3.6 // Convert m/s to km/h
        return when {
            windKmh < 10 -> 100 // Perfect
            windKmh < 15 -> 80
            windKmh < 20 -> 60
            windKmh < 25 -> 40
            windKmh < 30 -> 20
            else -> 0 // Too windy
        }
    }

    // Calculate score based on precipitation probability (0.0-1.0)
    private fun calculatePrecipitationScore(probability: Double): Int {
        return when {
            probability < 0.1 -> 100 // No rain
            probability < 0.2 -> 80
            probability < 0.3 -> 60
            probability < 0.5 -> 40
            probability < 0.7 -> 20
            else -> 0 // High chance of rain
        }
    }

    // Calculate score based on weather condition code
    private fun calculateWeatherScore(weather: Weather?): Int {
        val weatherId = weather?.id ?: 800
        return when (weatherId) {
            in 200..232 -> 0 // Thunderstorm
            in 300..321 -> 20 // Drizzle
            in 500..531 -> 30 // Rain
            in 600..622 -> 40 // Snow
            in 701..781 -> 60 // Atmosphere (fog, mist)
            800 -> 100 // Clear sky
            in 801..804 -> 80 // Clouds
            else -> 50
        }
    }

    // Calculate score based on humidity percentage
    private fun calculateHumidityScore(humidity: Int): Int {
        return when {
            humidity < 30 -> 60 // Too dry
            humidity in 40..60 -> 100 // Optimal
            humidity < 70 -> 80
            humidity < 80 -> 60
            else -> 40 // Too humid
        }
    }

    // Get recommendation enum based on total score
    private fun getRecommendation(score: Int): CycleCastRecommendation {
        return when {
            score >= 85 -> CycleCastRecommendation.EXCELLENT
            score >= 70 -> CycleCastRecommendation.GOOD
            score >= 50 -> CycleCastRecommendation.MODERATE
            score >= 30 -> CycleCastRecommendation.POOR
            else -> CycleCastRecommendation.DANGEROUS
        }
    }

    // Get overall rating string based on total score
    private fun getOverallRating(score: Int): String =
        when {
            score >= 85 -> resourceProvider.getString(R.string.cycling_rating_excellent)
            score >= 70 -> resourceProvider.getString(R.string.cycling_rating_good)
            score >= 50 -> resourceProvider.getString(R.string.cycling_rating_moderate)
            score >= 30 -> resourceProvider.getString(R.string.cycling_rating_poor)
            else -> resourceProvider.getString(R.string.cycling_rating_dangerous)
        }


    // Description methods for each factor
    private fun getTemperatureDescription(temp: Double): String = when {
        temp < 0 -> resourceProvider.getString(R.string.temp_very_cold)
        temp < 10 -> resourceProvider.getString(R.string.temp_cold)
        temp in 15.0..25.0 -> resourceProvider.getString(R.string.temp_perfect)
        temp < 30 -> resourceProvider.getString(R.string.temp_warm)
        else -> resourceProvider.getString(R.string.temp_hot)
    }

    private fun getWindDescription(windSpeed: Double): String {
        val windKmh = windSpeed * 3.6
        return when {
            windKmh < 10 -> resourceProvider.getString(R.string.wind_light)
            windKmh < 15 -> resourceProvider.getString(R.string.wind_moderate)
            windKmh < 20 -> resourceProvider.getString(R.string.wind_strong)
            windKmh < 25 -> resourceProvider.getString(R.string.wind_very)
            else -> resourceProvider.getString(R.string.wind_extreme)
        }
    }

    private fun getPrecipitationDescription(probability: Double): String = when {
        probability < 0.1 -> resourceProvider.getString(R.string.precip_none)
        probability < 0.2 -> resourceProvider.getString(R.string.precip_low)
        probability < 0.3 -> resourceProvider.getString(R.string.precip_some)
        probability < 0.5 -> resourceProvider.getString(R.string.precip_moderate)
        probability < 0.7 -> resourceProvider.getString(R.string.precip_high)
        else -> resourceProvider.getString(R.string.precip_very_likely)
    }

    private fun getWeatherDescription(weather: Weather?): String =
        weather?.description?.capitalize() ?: resourceProvider.getString(R.string.weather_clear)

    private fun getHumidityDescription(humidity: Int): String = when {
        humidity < 30 -> resourceProvider.getString(R.string.humidity_very_dry)
        humidity in 40..60 -> resourceProvider.getString(R.string.humidity_comfortable)
        humidity < 70 -> resourceProvider.getString(R.string.humidity_moderate)
        humidity < 80 -> resourceProvider.getString(R.string.humidity_high)
        else -> resourceProvider.getString(R.string.humidity_very_humid)
    }

    // Icon methods for each factor
    private fun getTemperatureIcon(temp: Double): String {
        return when {
            temp < 0 -> "❄️"
            temp < 10 -> "🥶"
            temp in 15.0..25.0 -> "🌡️"
            temp < 30 -> "🔥"
            else -> "☀️"
        }
    }

    private fun getWindIcon(windSpeed: Double): String {
        val windKmh = windSpeed * 3.6 //m/s
        return when {
            windKmh < 10 -> "🍃"
            windKmh < 15 -> "💨"
            windKmh < 20 -> "🌪️"
            windKmh < 25 -> "💨💨"
            else -> "🌪️💨"
        }
    }

    private fun getPrecipitationIcon(probability: Double): String {
        return when {
            probability < 0.1 -> "☀️"
            probability < 0.2 -> "🌤️"
            probability < 0.3 -> "⛅"
            probability < 0.5 -> "🌦️"
            probability < 0.7 -> "🌧️"
            else -> "⛈️"
        }
    }

    private fun getWeatherIcon(weather: Weather?): String {
        return when (weather?.id) {
            in 200..232 -> "⛈️" // Thunderstorm
            in 300..321 -> "🌦️" // Drizzle
            in 500..531 -> "🌧️" // Rain
            in 600..622 -> "❄️" // Snow
            in 701..781 -> "🌫️" // Atmosphere
            800 -> "☀️" // Clear sky
            in 801..804 -> "☁️" // Clouds
            else -> "🌤️"
        }
    }

    private fun getHumidityIcon(humidity: Int): String {
        return when {
            humidity < 30 -> "🏜️"
            humidity in 40..60 -> "🌤️"
            humidity < 70 -> "💧"
            humidity < 80 -> "💧💧"
            else -> "💧💧💧"
        }
    }

    private fun String.capitalize(): String? {
        return this.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
    }
}