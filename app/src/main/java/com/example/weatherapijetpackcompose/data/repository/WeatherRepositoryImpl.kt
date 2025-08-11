package com.example.weatherapijetpackcompose.data.repository

import com.example.weatherapijetpackcompose.data.model.WeatherInfo
import com.example.weatherapijetpackcompose.data.remote.RemoteDataSource
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale
import javax.inject.Inject
import kotlin.math.roundToInt

class WeatherRepositoryImpl @Inject constructor(private val remoteDataSource: RemoteDataSource): WeatherRepository {
    override suspend fun getWeatherData(lat: Float, lon: Float): WeatherInfo {
        val response = remoteDataSource.getWeatherDataResponse(lat, lon)
        val weather = response.weather[0]

        val tempCelsius = (response.main.temp - 273.15).roundToInt()

        return WeatherInfo(
            locationName = response.name,
            conditionIcon = weather.icon,
            condition = weather.main,
            temperature = tempCelsius,
            dayOfWeek = LocalDate.now().dayOfWeek.getDisplayName(TextStyle.FULL, Locale.getDefault()),
            isDay = weather.icon.last() == 'd'
        )
    }

}