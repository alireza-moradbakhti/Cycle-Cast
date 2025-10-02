package com.example.cyclecast.presentation.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.example.cyclecast.presentation.theme.SurfaceWhite
import com.example.cyclecast.presentation.theme.White


@Composable
fun WelcomeScreen() {

    Column(
        modifier = Modifier.fillMaxSize()
            .padding(dimensionResource(R.dimen.space_16)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Icon(
            painter = painterResource(id = R.drawable.ic_cycle_cast_32),
            contentDescription = null
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.space_16)))
        Text(
            text = stringResource(R.string.app_name),
            color= White,
            fontSize = dimensionResource(R.dimen.space_32).value.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.space_8)))
        Text(
            text = stringResource(R.string.welcome_screen_title),
            color= SurfaceWhite,
            fontSize = dimensionResource(R.dimen.space_18).value.sp,
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.space_24)))
        Text(
            text = stringResource(R.string.welcome_screen_subtitle),
            color= SurfaceWhite,
            fontSize = dimensionResource(R.dimen.space_14).value.sp,
            textAlign = TextAlign.Center
        )
    }
}