package com.example.cyclecast.presentation.ui.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cyclecast.presentation.theme.BackgroundGradient
import com.example.cyclecast.presentation.viewmodel.WeatherViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun WeatherScreen(
    modifier: Modifier,
    viewModel: WeatherViewModel = koinViewModel()
) {

    val weatherState by viewModel.state.collectAsStateWithLifecycle()
    val locationPermissionGranted by viewModel.locationPermissionGranted

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            viewModel.checkLocationPermission()
        }
    }

    LaunchedEffect(Unit) {
        if (!locationPermissionGranted) {
            permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        } else {
            viewModel.checkLocationPermission()
        }
    }

    Box(
        modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = BackgroundGradient
                )
            )
    ) {

        when {

            weatherState.isLoading && weatherState.weatherData == null -> LoadingScreen()

            weatherState.error != null -> ErrorScreen(error = weatherState.error!! ,
                onRetry = { viewModel.checkLocationPermission() }
            )

            weatherState.weatherData != null -> WeatherContentScreen(
                weatherData = weatherState.weatherData!!,
                viewModel = viewModel
            )

            else -> WelcomeScreen()



        }

    }


}