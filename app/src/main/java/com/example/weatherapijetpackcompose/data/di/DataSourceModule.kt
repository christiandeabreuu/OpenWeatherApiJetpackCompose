package com.example.weatherapijetpackcompose.data.di

import com.example.weatherapijetpackcompose.data.KtorRemoteDataSource
import com.example.weatherapijetpackcompose.data.remote.RemoteDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

interface DataSourceModule {

    @Binds
    @Singleton
    fun bindRemoteDataSource(
        remoteDataSource: KtorRemoteDataSource
    ): RemoteDataSource

}