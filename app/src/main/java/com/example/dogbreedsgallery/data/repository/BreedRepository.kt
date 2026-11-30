package com.example.dogbreedsgallery.data.repository

import com.example.dogbreedsgallery.data.local.LocalDataSource
import com.example.dogbreedsgallery.data.local.entity.BreedEntity
import com.example.dogbreedsgallery.data.remote.RemoteDataSource
import com.example.dogbreedsgallery.data.remote.dto.BreedDto
import kotlinx.coroutines.flow.Flow

class BreedRepository(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource
) {

    fun getAllBreeds(): Flow<List<BreedEntity>> {
        return localDataSource.getAllBreeds()
    }

    fun getBreedById(breedId: Int): Flow<BreedEntity?> {
        return localDataSource.getBreedById(breedId)
    }

    fun getFavoriteBreeds(): Flow<List<BreedEntity>> {
        return localDataSource.getFavoriteBreeds()
    }

    fun searchBreeds(query: String): Flow<List<BreedEntity>> {
        return localDataSource.searchBreeds(query)
    }

    suspend fun refreshBreeds() {
        val remoteBreeds = remoteDataSource.getBreeds()

        val localBreeds = remoteBreeds.map { breed ->
            breed.toEntity()
        }

        localDataSource.saveBreeds(localBreeds)
    }

    suspend fun getBreedImages(breedId: Int): List<String> {
        return remoteDataSource.getBreedImages(breedId)
            .map { it.url }
    }

    suspend fun updateFavorite(
        breedId: Int,
        isFavorite: Boolean
    ) {
        localDataSource.updateFavorite(breedId, isFavorite)
    }

    private fun BreedDto.toEntity(): BreedEntity {
        return BreedEntity(
            id = id,
            name = name,
            temperament = temperament.orEmpty(),
            origin = origin,
            lifeSpan = lifeSpan.orEmpty(),
            description = description ?: bredFor,
            imageUrl = image?.url
                ?: referenceImageId?.let {
                    "https://cdn2.thedogapi.com/images/$it.jpg"
                }
                ?: "",
            isFavorite = false
        )
    }
}