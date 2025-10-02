package com.example.cyclecast.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import com.example.cyclecast.R
import com.example.cyclecast.domain.model.CycleCastFactor
import com.example.cyclecast.presentation.theme.FactorCardItem
import com.example.cyclecast.presentation.theme.FactorDescription
import com.example.cyclecast.presentation.theme.White

@Composable
fun FactorItem(
    factor: CycleCastFactor,
    height: Dp
) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = FactorCardItem.copy(0.6f)
        ),
        shape = RoundedCornerShape(dimensionResource(R.dimen.radius_12)),
        modifier = Modifier
            .width(dimensionResource(R.dimen.size_80))
            .height(height)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(dimensionResource(R.dimen.space_6))
        ) {
            Text(
                text = factor.icon,
                fontSize = dimensionResource(R.dimen.text_18).value.sp,
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.space_6)))
            Text(
                text = factor.name,
                fontSize = dimensionResource(R.dimen.text_10).value.sp,
                color = White,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.space_4)))
            Text(
                text = factor.description,
                fontSize = dimensionResource(R.dimen.text_8).value.sp,
                color = FactorDescription,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                lineHeight = dimensionResource(R.dimen.text_10).value.sp,
                textAlign = TextAlign.Center
            )
        }
    }

}