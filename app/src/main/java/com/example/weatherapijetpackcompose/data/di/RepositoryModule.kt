package com.example.weatherapijetpackcompose.data.di

import com.example.weatherapijetpackcompose.data.repository.WeatherRepository
import com.example.weatherapijetpackcompose.data.repository.WeatherRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Binds
    fun bindWeatherRepository(repository : WeatherRepositoryImpl): WeatherRepository

}