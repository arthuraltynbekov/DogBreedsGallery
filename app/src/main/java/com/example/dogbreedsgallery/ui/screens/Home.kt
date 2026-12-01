package com.example.dogbreedsgallery.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dogbreedsgallery.ui.components.BreedCard
import com.example.dogbreedsgallery.viewmodel.BreedUiState

@Composable
fun Home(
    uiState: BreedUiState,
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    onBreedClick: (Int) -> Unit,
    onFavoritesClick: () -> Unit,
    onRefresh: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Dog Breeds",
                style = MaterialTheme.typography.headlineMedium
            )

            TextButton(
                onClick = onFavoritesClick
            ) {
                Text("Favorites")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("Search breeds")
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            when {

                uiState.isLoading &&
                        uiState.breeds.isEmpty() -> {

                    CircularProgressIndicator(
                        modifier = Modifier.align(
                            Alignment.Center
                        )
                    )
                }

                uiState.error != null &&
                        uiState.breeds.isEmpty() -> {

                    Column(
                        modifier = Modifier.align(
                            Alignment.Center
                        ),
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = uiState.error,
                            color = MaterialTheme.colorScheme.error
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Button(onClick = onRefresh) {
                            Text("Try again")
                        }
                    }
                }

                uiState.breeds.isEmpty() -> {

                    Text(
                        text = "No breeds found",
                        modifier = Modifier.align(
                            Alignment.Center
                        )
                    )
                }

                else -> {

                    LazyColumn(
                        verticalArrangement =
                            Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(
                            bottom = 16.dp
                        )
                    ) {
                        items(
                            items = uiState.breeds,
                            key = { it.id }
                        ) { breed ->

                            BreedCard(
                                breed = breed,
                                onClick = {
                                    onBreedClick(breed.id)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}