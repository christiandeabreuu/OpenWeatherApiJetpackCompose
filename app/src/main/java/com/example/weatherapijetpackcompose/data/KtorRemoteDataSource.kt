package com.example.weatherapijetpackcompose.data

import com.example.weatherapijetpackcompose.data.remote.RemoteDataSource
import com.example.weatherapijetpackcompose.data.remote.response.WeatherDataResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import javax.inject.Inject

class KtorRemoteDataSource @Inject constructor(
    private val httpClient: HttpClient
) : RemoteDataSource {

    companion object{
        private const val BASE_URL = "https://api.openweathermap.org/data/2.5"
        private const val API_KEY = "0b5e4ec4f6168539f103ddd8670616f2"
    }

    override suspend fun getWeatherDataResponse(lat: Float, lon: Float): WeatherDataResponse {
        return httpClient
            .get("$BASE_URL/weather?lat=$lat&lon=$lon&appid=$API_KEY")
            .body()
    }
}