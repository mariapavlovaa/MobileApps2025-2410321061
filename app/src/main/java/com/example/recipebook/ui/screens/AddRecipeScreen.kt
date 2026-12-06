package com.example.recipebook.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.Alignment
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.recipebook.viewmodel.RecipeViewModel
import com.example.recipebook.data.local.entity.Recipe

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecipeScreen(
    modifier: Modifier = Modifier,
    viewModel: RecipeViewModel,
    onRecipeSaved: () -> Unit,
    existingRecipe: Recipe? = null
) {

    var errorMessage by rememberSaveable {
        mutableStateOf("")
    }

    var title by rememberSaveable {
        mutableStateOf(existingRecipe?.title ?: "")
    }

    var description by rememberSaveable {
        mutableStateOf(existingRecipe?.description ?: "")
    }

    var ingredients by rememberSaveable {
        mutableStateOf(existingRecipe?.ingredients ?: "")
    }

    var instructions by rememberSaveable {
        mutableStateOf(existingRecipe?.instructions ?: "")
    }

    var cookingTime by rememberSaveable {
        mutableStateOf(existingRecipe?.cookingTime?.toString() ?: "")
    }

    var servings by rememberSaveable {
        mutableStateOf(existingRecipe?.servings?.toString() ?: "")
    }

    var difficulty by rememberSaveable {
        mutableStateOf(existingRecipe?.difficulty ?: "Easy")
    }

    var category by rememberSaveable {
        mutableStateOf("")
    }

    var expanded by remember {
        mutableStateOf(false)
    }

    val savedCategories by viewModel.allCategories.collectAsState(
        initial = emptyList()
    )

    LaunchedEffect(existingRecipe?.id, savedCategories) {
        if (existingRecipe != null && category.isBlank()) {
            category = savedCategories.find {
                it.id == existingRecipe.categoryId
            }?.name ?: ""
        }
    }

    val difficulties = listOf("Easy", "Medium", "Hard")

    val categories = listOf(
        "Breakfast",
        "Lunch",
        "Dinner",
        "Dessert",
        "Salad",
        "Soup",
        "Snack",
        "Other"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = if (existingRecipe == null)
                "New Recipe"
            else
                "Edit Recipe",
            style = MaterialTheme.typography.headlineLarge
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondary
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Add a photo",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Show your delicious creation",
                    style = MaterialTheme.typography.bodyMedium
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(onClick = {}) {
                        Text("Camera")
                    }

                    OutlinedButton(onClick = {}) {
                        Text("Gallery")
                    }
                }
            }
        }

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Recipe name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it }
        ) {
            OutlinedTextField(
                value = category,
                onValueChange = {},
                readOnly = true,
                label = { Text("Category") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = expanded
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                categories.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(item) },
                        onClick = {
                            category = item
                            expanded = false
                        }
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = cookingTime,
                onValueChange = { cookingTime = it },
                label = { Text("Time (min)") },
                modifier = Modifier.weight(1f),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                singleLine = true
            )

            OutlinedTextField(
                value = servings,
                onValueChange = { servings = it },
                label = { Text("Servings") },
                modifier = Modifier.weight(1f),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                singleLine = true
            )
        }

        Text(
            text = "Difficulty",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            difficulties.forEach { item ->
                FilterChip(
                    selected = difficulty == item,
                    onClick = { difficulty = item },
                    label = { Text(item) }
                )
            }
        }

        OutlinedTextField(
            value = ingredients,
            onValueChange = { ingredients = it },
            label = { Text("Ingredients") },
            placeholder = { Text("Enter ingredients...") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 4
        )

        OutlinedTextField(
            value = instructions,
            onValueChange = { instructions = it },
            label = { Text("Instructions") },
            placeholder = { Text("Describe the preparation...") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 5
        )

        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            onClick = {
                val time = cookingTime.toIntOrNull()
                val portions = servings.toIntOrNull()

                if (
                    title.isBlank() ||
                    category.isBlank() ||
                    ingredients.isBlank() ||
                    instructions.isBlank()
                ) {
                    errorMessage = "Please fill in all required fields."
                } else if (
                    time == null || time <= 0 ||
                    portions == null || portions <= 0
                ) {
                    errorMessage = "Enter valid cooking time and servings."
                } else {
                    errorMessage = ""

                    if (existingRecipe == null) {

                        viewModel.addRecipe(
                            title = title.trim(),
                            description = description.trim(),
                            ingredients = ingredients.trim(),
                            instructions = instructions.trim(),
                            category = category,
                            cookingTime = time,
                            servings = portions,
                            difficulty = difficulty,
                            onSuccess = onRecipeSaved
                        )

                    } else {

                        val updatedRecipe = existingRecipe.copy(
                            title = title.trim(),
                            description = description.trim(),
                            ingredients = ingredients.trim(),
                            instructions = instructions.trim(),
                            cookingTime = time,
                            servings = portions,
                            difficulty = difficulty
                        )

                        viewModel.updateRecipe(
                            recipe = updatedRecipe,
                            category = category,
                            onSuccess = onRecipeSaved
                        )
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = if (existingRecipe == null)
                    "Save Recipe"
                else
                    "Save Changes",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}