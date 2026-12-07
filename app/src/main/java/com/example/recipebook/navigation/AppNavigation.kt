    package com.example.recipebook.navigation

    import androidx.activity.compose.BackHandler
    import androidx.compose.foundation.isSystemInDarkTheme
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.padding
    import androidx.compose.material3.*
    import androidx.compose.runtime.*
    import androidx.compose.runtime.saveable.rememberSaveable
    import androidx.compose.ui.Modifier
    import androidx.lifecycle.viewmodel.compose.viewModel
    import com.example.recipebook.ui.components.SideMenu
    import com.example.recipebook.ui.screens.HomeScreen
    import com.example.recipebook.ui.screens.AddRecipeScreen
    import com.example.recipebook.ui.screens.SettingsScreen
    import com.example.recipebook.ui.screens.RecipeDetailsScreen
    import com.example.recipebook.ui.theme.RecipeBookTheme
    import com.example.recipebook.viewmodel.RecipeViewModel
    import kotlinx.coroutines.launch
    import com.example.recipebook.ui.screens.FavoritesScreen
    import android.content.Intent
    import androidx.compose.ui.platform.LocalContext
    import com.example.recipebook.RecipeDiscoveryActivity
    import com.example.recipebook.RecipeBookApplication
    import com.example.recipebook.viewmodel.ViewModelFactory
    import com.example.recipebook.data.local.entity.Recipe

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun AppNavigation() {
        val context = LocalContext.current

        val application =
            context.applicationContext as RecipeBookApplication

        val factory = remember(application) {
            ViewModelFactory(application.container)
        }

        val recipeViewModel: RecipeViewModel =
            viewModel(factory = factory)

        // Theme settings
        var selectedTheme by rememberSaveable {
            mutableStateOf("System default")
        }

        val darkTheme = when (selectedTheme) {
            "Dark mode" -> true
            "Light mode" -> false
            else -> isSystemInDarkTheme()
        }

        RecipeBookTheme(darkTheme = darkTheme) {

            val drawerState = rememberDrawerState(
                initialValue = DrawerValue.Closed
            )

            val scope = rememberCoroutineScope()

            // Navigation state
            var selectedScreen by rememberSaveable {
                mutableStateOf("home")
            }

            var selectedRecipeId by rememberSaveable {
                mutableStateOf<Long?>(null)
            }
            var previousScreen by rememberSaveable {
                mutableStateOf("home")
            }

            val recipes by recipeViewModel.allRecipes.collectAsState(
                initial = emptyList<Recipe>()
            )

            val isBackScreen = selectedScreen in listOf(
                "details",
                "addRecipe",
                "editRecipe"
            )

            // Back navigation
            fun navigateBack() {
                selectedScreen = when (selectedScreen) {
                    "editRecipe" -> "details"
                    "details" -> previousScreen
                    else -> "home"
                }
            }

            // Android system back button
            BackHandler(
                enabled = selectedScreen != "home" && !drawerState.isOpen
            ) {
                navigateBack()
            }

            // Navigation drawer
            ModalNavigationDrawer(
                drawerState = drawerState,
                gesturesEnabled = !isBackScreen,
                drawerContent = {
                    SideMenu(
                        selectedScreen = selectedScreen,
                        onScreenSelected = { screen ->

                            scope.launch {
                                drawerState.close()
                            }

                            if (screen == "discovery") {

                                val intent = Intent(
                                    context,
                                    RecipeDiscoveryActivity::class.java
                                )

                                intent.putExtra(
                                    "selectedTheme",
                                    selectedTheme
                                )

                                context.startActivity(intent)

                            } else {
                                selectedScreen = screen
                            }
                        }
                    )
                }
            ) {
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
                                    onClick = {
                                        if (isBackScreen) {
                                            navigateBack()
                                        } else {
                                            scope.launch {
                                                drawerState.open()
                                            }
                                        }
                                    }
                                ) {
                                    Text(
                                        text = if (isBackScreen) "←" else "☰",
                                        style = MaterialTheme.typography.headlineSmall
                                    )
                                }
                            }
                        )
                    }

                ) { innerPadding ->

                    when (selectedScreen) {

                        // Home screen
                        "home" -> HomeScreen(
                            modifier = Modifier.padding(innerPadding),
                            viewModel = recipeViewModel,
                            onAddRecipeClick = {
                                selectedScreen = "addRecipe"
                            },
                            onRecipeClick = { recipe ->
                                previousScreen = "home"
                                selectedRecipeId = recipe.id
                                selectedScreen = "details"
                            }
                        )

                        // Create recipe
                        "addRecipe" -> AddRecipeScreen(
                            modifier = Modifier.padding(innerPadding),
                            viewModel = recipeViewModel,
                            onRecipeSaved = {
                                selectedScreen = "home"
                            }
                        )

                        // Recipe details
                        "details" -> {
                            val recipe = recipes.find {
                                it.id == selectedRecipeId
                            }

                            if (recipe != null) {
                                RecipeDetailsScreen(
                                    recipe = recipe,
                                    modifier = Modifier.padding(innerPadding),

                                    onEdit = {
                                        selectedScreen = "editRecipe"
                                    },

                                    onDelete = {
                                        recipeViewModel.deleteRecipe(recipe)
                                        selectedRecipeId = null
                                        selectedScreen = previousScreen
                                    }
                                )
                            }
                        }

                        // Edit recipe
                        "editRecipe" -> {
                            val recipe = recipes.find {
                                it.id == selectedRecipeId
                            }

                            if (recipe != null) {
                                AddRecipeScreen(
                                    modifier = Modifier.padding(innerPadding),
                                    viewModel = recipeViewModel,
                                    existingRecipe = recipe,
                                    onRecipeSaved = {
                                        selectedScreen = "details"
                                    }
                                )
                            }
                        }

                        // Settings
                        "settings" -> SettingsScreen(
                            selectedTheme = selectedTheme,
                            onThemeSelected = { theme ->
                                selectedTheme = theme
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                        "favorites" -> FavoritesScreen(
                            modifier = Modifier.padding(innerPadding),
                            viewModel = recipeViewModel,
                            onRecipeClick = { recipe ->
                                previousScreen = "favorites"
                                selectedRecipeId = recipe.id
                                selectedScreen = "details"
                            }
                        )



                    }

                }
            }
        }
    }