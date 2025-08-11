package com.example.weatherapijetpackcompose.data.remote

import com.example.weatherapijetpackcompose.data.remote.response.WeatherDataResponse

interface RemoteDataSource {

    suspend fun getWeatherDataResponse(lat: Float, lon: Float): WeatherDataResponse
}
