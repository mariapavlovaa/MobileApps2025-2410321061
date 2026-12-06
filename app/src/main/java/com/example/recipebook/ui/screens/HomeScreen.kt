package com.example.recipebook.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.recipebook.viewmodel.RecipeViewModel
import com.example.recipebook.data.local.entity.Recipe
import com.example.recipebook.ui.components.RecipeImage
import androidx.compose.ui.draw.clip
import com.example.recipebook.ui.components.FavoriteButton


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: RecipeViewModel,
    onAddRecipeClick: () -> Unit,
    onRecipeClick: (Recipe) -> Unit
) {
    val recipes by viewModel.allRecipes.collectAsState(
        initial = emptyList()
    )

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                text = "RecipeBook",
                style = MaterialTheme.typography.headlineLarge
            )

            Text(
                text = "What are we cooking today?",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "My Recipes (${recipes.size})",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (recipes.isEmpty()) {
                Text(
                    text = "No recipes yet. Add your first recipe!",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(
                        items = recipes,
                        key = { it.id }
                    ) { recipe ->
                        Card(
                            onClick = { onRecipeClick(recipe) },
                            modifier = Modifier.fillMaxWidth(),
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

        FloatingActionButton(
            onClick = onAddRecipeClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp),
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ) {
            Text(
                text = "+",
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}