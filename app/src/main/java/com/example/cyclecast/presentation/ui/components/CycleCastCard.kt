package com.example.cyclecast.presentation.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.cyclecast.R
import com.example.cyclecast.core.utils.capitalizeFirst
import com.example.cyclecast.core.utils.formatDate
import com.example.cyclecast.core.utils.getScoreColor
import com.example.cyclecast.core.utils.getWeatherIcon
import com.example.cyclecast.domain.model.CycleCastScore
import com.example.cyclecast.domain.model.DailyForecast
import com.example.cyclecast.presentation.theme.BestDayColor
import com.example.cyclecast.presentation.theme.GreenPrimary
import com.example.cyclecast.presentation.theme.NotBestDayColor
import com.example.cyclecast.presentation.theme.SurfaceWhite
import com.example.cyclecast.presentation.theme.White


@Composable
fun CycleCastCard(
    forecast: DailyForecast,
    score: CycleCastScore,
    isBestDay: Boolean
) {

    val scoreColor = getScoreColor(score.score)
    val backgroundColor =
        if (isBestDay) BestDayColor.copy(alpha = 0.3f) else NotBestDayColor.copy(alpha = 0.8f)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (isBestDay) Modifier.border(
                    width = dimensionResource(R.dimen.space_2),
                    color = GreenPrimary,
                    shape = RoundedCornerShape(dimensionResource(R.dimen.radius_20))
                ) else Modifier
            ),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
        shape = RoundedCornerShape(dimensionResource(R.dimen.radius_20))
    ) {
        Column(
            modifier = Modifier.padding(dimensionResource(R.dimen.space_20))
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = formatDate(forecast.date), // You can format the date as needed
                        color = White,
                        fontSize = dimensionResource(R.dimen.text_18).value.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.padding(dimensionResource(R.dimen.space_4)))
                    Text(
                        text = score.recommendation.name,
                        color = scoreColor,
                        fontSize = dimensionResource(R.dimen.text_16).value.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                CircularProgressBar(
                    score = score.score,
                    color = scoreColor,
                    modifier = Modifier.size(dimensionResource(R.dimen.size_60))
                )
            }

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.space_12)))
            Text(
                text = score.overallRating,
                color = SurfaceWhite,
                fontSize = dimensionResource(R.dimen.text_14).value.sp
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.space_16)))
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = getWeatherIcon(forecast.weather.firstOrNull()?.icon ?: ""),
                    contentDescription = forecast.weather.firstOrNull()?.description,
                    modifier = Modifier.size(dimensionResource(R.dimen.size_48))
                )
                Spacer(modifier = Modifier.width(dimensionResource(R.dimen.space_16)))
                Column {
                    Text(
                        text = stringResource(
                            R.string.temp_day_night,
                            forecast.temperature.max.toInt(),
                            forecast.temperature.min.toInt()
                        ),
                        color = White,
                        fontSize = dimensionResource(R.dimen.text_18).value.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = forecast.weather.firstOrNull()?.description?.capitalizeFirst() ?: "",
                        color = SurfaceWhite,
                        fontSize = dimensionResource(R.dimen.text_14).value.sp
                    )
                }
            }

            Spacer(
                modifier = Modifier
                    .height(dimensionResource(R.dimen.space_16))
            )

            val maxFactorHeight = remember(score.factors) {
                score.factors.maxOfOrNull { factor ->
                    val baseHeight = 100.dp
                    val extraHeight = when {
                        factor.description.length > 30 -> 30.dp
                        factor.description.length > 20 -> 20.dp
                        else -> 0.dp

                    }
                    baseHeight + extraHeight
                } ?: 120.dp
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.space_12))) {
                items(score.factors) { factor ->
                    FactorItem(
                        factor = factor,
                        height = maxFactorHeight
                    )
                }

            }
        }


    }

}