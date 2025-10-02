package com.example.cyclecast.presentation.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.cyclecast.R
import com.example.cyclecast.presentation.theme.ButtonColor
import com.example.cyclecast.presentation.theme.SurfaceWhite
import com.example.cyclecast.presentation.theme.White

@Composable
fun ErrorScreen(
    error: String,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.space_16)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            painter = painterResource(R.drawable.ic_error_96),
            contentDescription = null,
        )

        Spacer(modifier = Modifier.padding(dimensionResource(R.dimen.space_16)))

        Text(
            text = stringResource(R.string.error_loading),
            color = White,
            fontSize = dimensionResource(R.dimen.text_24).value.sp,
        )
        Spacer(modifier = Modifier.padding(dimensionResource(R.dimen.space_8)))
        Text(
            text = error,
            color = SurfaceWhite,
            fontSize = dimensionResource(R.dimen.text_16).value.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.padding(dimensionResource(R.dimen.space_24)))
        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(
                containerColor = ButtonColor,
                contentColor = White
            ),
            shape = RoundedCornerShape(dimensionResource(R.dimen.radius_12)),
            modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.space_32))
        ) {
            Text(
                text = stringResource(R.string.retry),
                fontWeight = FontWeight.SemiBold
            )
        }


    }
}