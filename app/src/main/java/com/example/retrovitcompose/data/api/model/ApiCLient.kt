package com.example.retrovitcompose.data.api.model

import com.example.retrovitcompose.data.api.Photos
import retrofit2.http.GET

interface ApiCLient {
    @GET("/photos")
    suspend fun getAllPhotos():List<Photos>
}