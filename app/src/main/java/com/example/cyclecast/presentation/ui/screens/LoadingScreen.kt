package com.example.cyclecast.presentation.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.cyclecast.R
import com.example.cyclecast.presentation.theme.ProgressBarColor
import com.example.cyclecast.presentation.theme.White

@Composable
fun LoadingScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator(
                color = ProgressBarColor,
                modifier = Modifier.size(dimensionResource(R.dimen.size_48)),
                strokeWidth = dimensionResource(R.dimen.size_4)
            )
            Spacer(modifier = Modifier.size(dimensionResource(R.dimen.size_16)))

            Text(
                text = stringResource(R.string.loading),
                color = White,
                fontSize = dimensionResource(R.dimen.text_16).value.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}