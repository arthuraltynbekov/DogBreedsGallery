package com.example.dogbreedsgallery.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.dogbreedsgallery.data.local.entity.BreedEntity

@Composable
fun Details(
    breed: BreedEntity?,
    onBack: () -> Unit,
    onFavoriteClick: (Int, Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        TextButton(onClick = onBack) {
            Text("← Back")
        }

        if (breed == null) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Breed not found")
            }

        } else {

            Text(
                text = breed.name,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                AsyncImage(
                    model = breed.imageUrl,
                    contentDescription = breed.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    onFavoriteClick(
                        breed.id,
                        !breed.isFavorite
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (breed.isFavorite) {
                        "♥ Remove from favorites"
                    } else {
                        "♡ Add to favorites"
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            BreedInfo(
                title = "Description",
                value = breed.description
            )

            BreedInfo(
                title = "Temperament",
                value = breed.temperament
            )

            BreedInfo(
                title = "Origin",
                value = breed.origin
            )

            BreedInfo(
                title = "Life span",
                value = breed.lifeSpan
            )
        }
    }
}

@Composable
private fun BreedInfo(
    title: String,
    value: String?
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge
    )

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = value?.takeIf {
            it.isNotBlank()
        } ?: "No information available",
        style = MaterialTheme.typography.bodyLarge
    )

    Spacer(modifier = Modifier.height(20.dp))
}