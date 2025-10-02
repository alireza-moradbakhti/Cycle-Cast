package com.example.cyclecast.core.utils

import androidx.compose.ui.graphics.Color
import com.example.cyclecast.presentation.theme.GreenPrimary
import com.example.cyclecast.presentation.theme.LightGreen
import com.example.cyclecast.presentation.theme.LightRed
import com.example.cyclecast.presentation.theme.Red
import com.example.cyclecast.presentation.theme.Yellow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


/**
 * Capitalizes the first character of a string.
 * @return The string with the first character capitalized.
 * @receiver The string to capitalize.
 */
fun String.capitalizeFirst(): String {
    return this.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
}

/**
 * Formats a timestamp in seconds into a "EEE, MMM d" date string.
 * @param timestamp The timestamp in seconds.
 * @return A formatted date [String].
 */
fun formatDate(timestamp: Long) : String {
    val date = Date(timestamp * 1000) // Convert seconds to milliseconds
    val dateFormat = SimpleDateFormat("EEE, MMM d", Locale.getDefault())
    return dateFormat.format(date)
}

/**
 * Generates a full URL for a weather icon.
 * @param iconCode The unique code for the weather icon.
 * @return A [String] containing the full URL to the icon image.
 */
fun getWeatherIcon(iconCode: String) : String {
    return "${AppConstants.WEATHER_ICON_BASE_URL}${iconCode}@2x.png"
}

/**
 * Determines the color associated with a given score.
 * @param score The score to evaluate.
 * @return A [Color] representing the score category.
 */
fun getScoreColor(score: Int): Color {
    return when  {
        score >= 80 -> GreenPrimary // Green - Excellent
        score >= 60 -> LightGreen // LightGreen - Good
        score >= 40 -> Yellow // Yellow - Moderate
        score >= 20 -> LightRed // LightRed - Poor
        else -> Red // Red - Dangerous
    }
}