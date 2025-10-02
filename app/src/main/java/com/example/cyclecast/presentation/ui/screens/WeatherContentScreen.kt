package com.example.cyclecast.presentation.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cyclecast.R
import com.example.cyclecast.domain.model.WeatherResponse
import com.example.cyclecast.presentation.ui.components.CycleCastCard
import com.example.cyclecast.presentation.ui.components.HeaderSection
import com.example.cyclecast.presentation.viewmodel.WeatherViewModel

@Composable
fun WeatherContentScreen(
    weatherData: WeatherResponse,
    viewModel: WeatherViewModel
) {
    val dailyScore by viewModel.scoreState.collectAsStateWithLifecycle()
    val bestDay = dailyScore.maxByOrNull { it.second.score }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.space_16)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeaderSection(weatherData, bestDay?.first, bestDay?.second)

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(dimensionResource(R.dimen.space_16)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.space_16))
        ) {
            items(dailyScore) { (forecast, score) ->
                CycleCastCard(
                    forecast = forecast,
                    score = score,
                    isBestDay = bestDay?.first?.date == forecast.date
                )

            }
        }
    }

}
