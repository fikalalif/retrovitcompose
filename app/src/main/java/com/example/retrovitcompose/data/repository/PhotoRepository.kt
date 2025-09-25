package com.example.retrovitcompose.data.repository

import com.example.retrovitcompose.data.api.Photos
import com.example.retrovitcompose.data.api.model.ApiCLient
import javax.inject.Inject

class PhotoRepository @Inject constructor(
    private val apiClient: ApiCLient
){
    suspend fun getAllPhotos(): List<Photos>{
        return apiClient.getAllPhotos()
    }
}