package com.example.recipebook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipebook.ui.screens.RecipeDiscoveryScreen
import com.example.recipebook.ui.screens.AddRecipeScreen
import com.example.recipebook.ui.theme.RecipeBookTheme
import com.example.recipebook.viewmodel.RecipeDiscoveryViewModel
import com.example.recipebook.viewmodel.RecipeViewModel
import com.example.recipebook.viewmodel.ViewModelFactory

class RecipeDiscoveryActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val selectedTheme = intent.getStringExtra("selectedTheme")

        setContent {

            val darkTheme = when (selectedTheme) {
                "Dark mode" -> true
                "Light mode" -> false
                else -> isSystemInDarkTheme()
            }

            val app = application as RecipeBookApplication

            val factory = remember(app) {
                ViewModelFactory(app.container)
            }

            val discoveryViewModel: RecipeDiscoveryViewModel =
                viewModel(factory = factory)

            val recipeViewModel: RecipeViewModel =
                viewModel(factory = factory)

            var selectedMealId by rememberSaveable {
                mutableStateOf<String?>(null)
            }

            val meals by discoveryViewModel.meals.collectAsState()

            val importedMeal = meals.find {
                it.id == selectedMealId
            }

            fun navigateBack() {
                if (selectedMealId != null) {
                    selectedMealId = null
                } else {
                    finish()
                }
            }

            BackHandler(
                enabled = selectedMealId != null
            ) {
                navigateBack()
            }

            RecipeBookTheme(darkTheme = darkTheme) {

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,

                    topBar = {
                        TopAppBar(
                            title = {},
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.background
                            ),
                            navigationIcon = {
                                IconButton(
                                    onClick = { navigateBack() }
                                ) {
                                    Text(
                                        text = "←",
                                        style = MaterialTheme.typography.headlineSmall
                                    )
                                }
                            }
                        )
                    }

                ) { innerPadding ->

                    if (importedMeal == null) {

                        RecipeDiscoveryScreen(
                            viewModel = discoveryViewModel,
                            modifier = Modifier.padding(innerPadding),
                            onSaveRecipe = { meal ->
                                selectedMealId = meal.id
                            }
                        )

                    } else {

                        AddRecipeScreen(
                            modifier = Modifier.padding(innerPadding),
                            viewModel = recipeViewModel,
                            importedMeal = importedMeal,
                            onRecipeSaved = {
                                finish()
                            }
                        )
                    }
                }
            }
        }
    }
}