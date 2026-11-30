package com.example.dogbreedsgallery.data.local

import androidx.room.withTransaction
import com.example.dogbreedsgallery.data.local.entity.BreedEntity
import kotlinx.coroutines.flow.Flow

class LocalDataSource(
    private val database: DogDatabase
) {

    private val dao = database.breedDao()

    fun getAllBreeds(): Flow<List<BreedEntity>> {
        return dao.getAllBreeds()
    }

    fun getBreedById(breedId: Int): Flow<BreedEntity?> {
        return dao.getBreedById(breedId)
    }

    fun getFavoriteBreeds(): Flow<List<BreedEntity>> {
        return dao.getFavoriteBreeds()
    }

    fun searchBreeds(query: String): Flow<List<BreedEntity>> {
        return dao.searchBreeds(query)
    }

    suspend fun saveBreeds(breeds: List<BreedEntity>) {
        database.withTransaction {
            val favoriteIds = dao.getFavoriteIds().toSet()

            val updatedBreeds = breeds.map { breed ->
                breed.copy(
                    isFavorite = breed.id in favoriteIds
                )
            }

            dao.insertBreeds(updatedBreeds)
        }
    }

    suspend fun updateFavorite(
        breedId: Int,
        isFavorite: Boolean
    ) {
        dao.updateFavorite(breedId, isFavorite)
    }
}