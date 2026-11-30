package com.example.dogbreedsgallery.di

import android.content.Context
import com.example.dogbreedsgallery.data.local.DogDatabase
import com.example.dogbreedsgallery.data.local.LocalDataSource
import com.example.dogbreedsgallery.data.remote.RemoteDataSource
import com.example.dogbreedsgallery.data.remote.RetrofitClient
import com.example.dogbreedsgallery.data.repository.BreedRepository

object AppDependencies {

    @Volatile
    private var repository: BreedRepository? = null

    fun getRepository(context: Context): BreedRepository {
        return repository ?: synchronized(this) {

            repository ?: createRepository(context).also {
                repository = it
            }
        }
    }

    private fun createRepository(
        context: Context
    ): BreedRepository {

        val database = DogDatabase.getDatabase(context)

        val localDataSource = LocalDataSource(database)

        val remoteDataSource = RemoteDataSource(
            RetrofitClient.api
        )

        return BreedRepository(
            remoteDataSource = remoteDataSource,
            localDataSource = localDataSource
        )
    }
}