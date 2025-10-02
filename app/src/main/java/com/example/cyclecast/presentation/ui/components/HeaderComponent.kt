package com.example.cyclecast.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.cyclecast.R
import com.example.cyclecast.core.utils.formatDate
import com.example.cyclecast.domain.model.CycleCastScore
import com.example.cyclecast.domain.model.DailyForecast
import com.example.cyclecast.domain.model.WeatherResponse
import com.example.cyclecast.presentation.theme.GreenPrimary
import com.example.cyclecast.presentation.theme.HeaderCardColor
import com.example.cyclecast.presentation.theme.SurfaceWhite
import com.example.cyclecast.presentation.theme.White

@Composable
fun HeaderSection(
    weatherData: WeatherResponse,
    bestDay: DailyForecast?,
    bestDayScore: CycleCastScore?,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = HeaderCardColor.copy(alpha = 0.8f)
        ),
        shape = RoundedCornerShape(dimensionResource(R.dimen.radius_20))
    ) {
        Column(
            modifier = Modifier.padding(dimensionResource(R.dimen.space_24)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.header_title),
                color = White,
                fontSize = dimensionResource(R.dimen.text_24).value.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.space_8)))
            Text(
                text = stringResource(
                    R.string.header_subtitle,
                    weatherData.city.name,
                    weatherData.city.country
                ),
                color = SurfaceWhite,
                fontSize = dimensionResource(R.dimen.text_16).value.sp
            )
            if (bestDay != null && bestDayScore != null) {
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.space_16)))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(R.string.best_day_label),
                        color = GreenPrimary,
                        fontSize = dimensionResource(R.dimen.text_18).value.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = formatDate(bestDay.date),
                        color = White,
                        fontSize = dimensionResource(R.dimen.text_18).value.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.space_8)))
                Text(
                    text = bestDayScore.overallRating,
                    color = SurfaceWhite,
                    fontSize = dimensionResource(R.dimen.text_14).value.sp
                )
            }


        }
    }
}