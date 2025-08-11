package com.example.weatherapijetpackcompose.data.repository

import com.example.weatherapijetpackcompose.data.model.WeatherInfo

interface WeatherRepository {

    suspend fun getWeatherData(
        lat: Float,
        lon: Float
    ): WeatherInfo
}