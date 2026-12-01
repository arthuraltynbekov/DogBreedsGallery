package com.example.dogbreedsgallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dogbreedsgallery.di.AppDependencies
import com.example.dogbreedsgallery.navigation.AppNavigation
import com.example.dogbreedsgallery.ui.theme.DogBreedsGalleryTheme
import com.example.dogbreedsgallery.viewmodel.BreedViewModel
import com.example.dogbreedsgallery.viewmodel.BreedViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val repository = AppDependencies.getRepository(
            applicationContext
        )

        val factory = BreedViewModelFactory(repository)

        setContent {
            DogBreedsGalleryTheme {

                val breedViewModel: BreedViewModel = viewModel(
                    factory = factory
                )

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    AppNavigation(
                        viewModel = breedViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}