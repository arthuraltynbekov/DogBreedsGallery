package com.example.dogbreedsgallery.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.dogbreedsgallery.ui.screens.Home
import com.example.dogbreedsgallery.ui.screens.Details
import com.example.dogbreedsgallery.ui.screens.Favorites
import com.example.dogbreedsgallery.viewmodel.BreedViewModel

@Composable
fun AppNavigation(
    viewModel: BreedViewModel,
    modifier: Modifier = Modifier
) {
    val backStack = rememberNavBackStack(HomeScreen)

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val goBack: () -> Unit = {
        if (backStack.size > 1) {
            backStack.removeAt(backStack.lastIndex)
        }
    }

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        onBack = goBack,
        entryProvider = entryProvider {

            entry<HomeScreen> {
                Home(
                    uiState = uiState,
                    searchQuery = "",
                    onSearchChange = {},
                    onBreedClick = { breedId ->
                        backStack.add(
                            DetailsScreen(breedId)
                        )
                    },
                    onFavoritesClick = {
                        backStack.add(FavoritesScreen)
                    },
                    onRefresh = {
                        viewModel.refreshBreeds()
                    }
                )
            }

            entry<DetailsScreen> { key ->

                val breed = uiState.breeds.find {
                    it.id == key.breedId
                }

                Details(
                    breed = breed,
                    onBack = goBack,
                    onFavoriteClick = { _, _ -> }
                )
            }

            entry<FavoritesScreen> {

                val favoriteBreeds = uiState.breeds.filter {
                    it.isFavorite
                }

                Favorites(
                    breeds = favoriteBreeds,
                    onBreedClick = { breedId ->
                        backStack.add(
                            DetailsScreen(breedId)
                        )
                    },
                    onBack = goBack
                )
            }
        }
    )
}