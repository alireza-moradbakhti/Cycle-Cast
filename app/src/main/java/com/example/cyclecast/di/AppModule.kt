package com.example.cyclecast.di

import com.example.cyclecast.BuildConfig
import com.example.cyclecast.core.utils.AppConstants
import com.example.cyclecast.core.provider.AndroidContextProvider
import com.example.cyclecast.core.provider.AndroidResourceProvider
import com.example.cyclecast.data.remote.WeatherApi
import com.example.cyclecast.data.repository.WeatherRepositoryImpl
import com.example.cyclecast.domain.provider.ContextProvider
import com.example.cyclecast.domain.provider.ResourceProvider
import com.example.cyclecast.domain.repository.WeatherRepository
import com.example.cyclecast.domain.usecase.CalculateBikeRidingScoreUseCase
import com.example.cyclecast.domain.usecase.GetWeatherForecastUseCase
import com.example.cyclecast.presentation.viewmodel.WeatherViewModel
import com.google.android.gms.location.LocationServices
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


val module = module {

    single {
        val interceptor = HttpLoggingInterceptor()
        interceptor.level =
            if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY else HttpLoggingInterceptor.Level.NONE
        interceptor
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<HttpLoggingInterceptor>())
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl(AppConstants.BASE_URL)
            .client(get<OkHttpClient>())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single {
        get<Retrofit>().create(WeatherApi::class.java)
    }

    single<WeatherRepository> {
        WeatherRepositoryImpl(get(), get())
    }

    single {
        GetWeatherForecastUseCase(get())
    }

    single {
        CalculateBikeRidingScoreUseCase(get())
    }

    // providers
    single<ResourceProvider> { AndroidResourceProvider(androidContext()) }
    single<ContextProvider> { AndroidContextProvider(androidContext()) }

    // fusedLocationClient
    single { LocationServices.getFusedLocationProviderClient(androidContext()) }

    viewModel {
        WeatherViewModel(
            weatherForecastUseCase = get(),
            calculateBikeRidingScoreUseCase = get(),
            resourceProvider = get(),
            contextProvider = get(),
            fusedLocationClient = get()
        )
    }

}