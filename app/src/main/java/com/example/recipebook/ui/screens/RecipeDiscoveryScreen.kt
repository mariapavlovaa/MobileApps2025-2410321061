package com.example.recipebook.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.recipebook.data.remote.dto.MealDto
import com.example.recipebook.viewmodel.RecipeDiscoveryViewModel
import com.example.recipebook.ui.components.RemoteRecipeImage
import androidx.compose.ui.draw.clip
@Composable
fun RecipeDiscoveryScreen(
    viewModel: RecipeDiscoveryViewModel,
    modifier: Modifier = Modifier,
    onSaveRecipe: (MealDto) -> Unit
) {
    var query by rememberSaveable {
        mutableStateOf("")
    }

    var selectedMeal by remember {
        mutableStateOf<MealDto?>(null)
    }

    val meals by viewModel.meals.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Recipe Discovery",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Discover new recipes from around the world.",
            style = MaterialTheme.typography.bodyMedium
        )

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Search recipes") },
            placeholder = { Text("Chicken, pasta, cake...") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            onClick = {
                viewModel.searchMeals(query)
            },
            enabled = !isLoading && query.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Search Recipes")
        }

        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (meals.isNotEmpty()) {
            Text(
                text = "Results (${meals.size})",
                style = MaterialTheme.typography.titleLarge
            )
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = meals,
                key = { it.id }
            ) { meal ->

                Card(
                    onClick = {
                        selectedMeal = meal
                    },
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
                        RemoteRecipeImage(
                            imageUrl = meal.imageUrl,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )
                        Text(
                            text = meal.title,
                            style = MaterialTheme.typography.titleLarge
                        )


                        Text(
                            text = meal.category,
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        HorizontalDivider()

                        Text(
                            text = "${meal.ingredients.size} ingredients",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Text(
                            text = "View recipe →",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        Text(
            text = "Recipes provided by TheMealDB",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

    selectedMeal?.let { meal ->
        AlertDialog(
            onDismissRequest = {
                selectedMeal = null
            },

            title = {
                Text(meal.title)
            },
            text = {
                Column(
                    modifier = Modifier
                        .heightIn(max = 400.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    RemoteRecipeImage(
                        imageUrl = meal.imageUrl,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Text(
                        text = "Ingredients",
                        style = MaterialTheme.typography.titleMedium
                    )

                    meal.ingredients.forEach { ingredient ->
                        Text("• $ingredient")
                    }

                    HorizontalDivider()

                    Text(
                        text = "Instructions",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(meal.instructions)
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        selectedMeal = null
                        onSaveRecipe(meal)
                    }
                ) {
                    Text("Save to My Recipes")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        selectedMeal = null
                    }
                ) {
                    Text("Close")
                }
            }
        )
    }
}