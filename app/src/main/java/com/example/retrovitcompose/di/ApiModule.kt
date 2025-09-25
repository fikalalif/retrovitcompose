package com.example.retrovitcompose.di

import com.example.retrovitcompose.data.api.model.ApiCLient
import com.example.retrovitcompose.data.utils.Constans.Companion.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
//import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

class ApiModule {
    @Provides
    @Singleton
    fun provideRetrofit():Retrofit.Builder{
        return Retrofit
            .Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
    }
    @Provides
    @Singleton
    fun provideApiCLient(builder: Retrofit.Builder):ApiCLient{
        return builder
            .build()
            .create(ApiCLient::class.java)
    }
}