package com.example.dogbreedsgallery.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.dogbreedsgallery.data.local.entity.BreedEntity

@Composable
fun BreedCard(
    breed: BreedEntity,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column {

            AsyncImage(
                model = breed.imageUrl,
                contentDescription = breed.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = breed.name,
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = breed.temperament.ifBlank {
                        "No description available"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Life span: ${breed.lifeSpan}",
                    style = MaterialTheme.typography.bodySmall
                )

                if (breed.isFavorite) {
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "♥ Favorite",
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}