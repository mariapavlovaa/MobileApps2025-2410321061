package com.example.recipebook.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.recipebook.data.local.entity.Recipe
import com.example.recipebook.ui.components.FavoriteButton
import com.example.recipebook.ui.components.RecipeImage
import com.example.recipebook.viewmodel.RecipeViewModel

@Composable
fun FavoritesScreen(
    modifier: Modifier = Modifier,
    viewModel: RecipeViewModel,
    onRecipeClick: (Recipe) -> Unit
) {
    val favorites by viewModel.favoriteRecipes.collectAsState(
        initial = emptyList()
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Favorites",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "All your favorite recipes in one place.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Favorite Recipes (${favorites.size})",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "♡",
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "No favorites yet",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = "Save your favorite recipes by tapping the heart.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(
                    items = favorites,
                    key = { it.id }
                ) { recipe ->
                    Card(
                        onClick = { onRecipeClick(recipe) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            RecipeImage(
                                imagePath = recipe.imagePath,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = recipe.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    modifier = Modifier.weight(1f)
                                )

                                FavoriteButton(
                                    isFavorite = recipe.isFavorite,
                                    onClick = {
                                        viewModel.toggleFavorite(recipe)
                                    }
                                )
                            }

                            Text(
                                text = recipe.description,
                                style = MaterialTheme.typography.bodyMedium
                            )

                            HorizontalDivider()

                            Text(
                                text = "${recipe.cookingTime} min • " +
                                        "${recipe.servings} servings • " +
                                        recipe.difficulty,
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }
}