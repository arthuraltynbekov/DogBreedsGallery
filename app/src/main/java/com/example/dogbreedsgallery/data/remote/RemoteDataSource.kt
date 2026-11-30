package com.example.dogbreedsgallery.data.remote

import com.example.dogbreedsgallery.data.remote.dto.BreedDto
import com.example.dogbreedsgallery.data.remote.dto.BreedImageDto

class RemoteDataSource(
    private val api: DogApiService
) {

    suspend fun getBreeds(): List<BreedDto> {
        return api.getBreeds()
    }

    suspend fun getBreedImages(
        breedId: Int
    ): List<BreedImageDto> {
        return api.getBreedImages(breedId)
    }
}