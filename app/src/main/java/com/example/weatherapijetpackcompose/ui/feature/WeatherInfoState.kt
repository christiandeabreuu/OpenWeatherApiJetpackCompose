package com.example.weatherapijetpackcompose.ui.feature

import com.example.weatherapijetpackcompose.data.model.WeatherInfo

data class WeatherInfoState(
    val weatherInfo: WeatherInfo? = null,
    val isLoading: Boolean = false,
    val error: String? = null

)
