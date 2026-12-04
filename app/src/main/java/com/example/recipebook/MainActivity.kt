package com.example.recipebook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import com.example.recipebook.ui.components.SideMenu
import com.example.recipebook.ui.screens.HomeScreen
import com.example.recipebook.ui.screens.SettingsScreen
import com.example.recipebook.ui.theme.RecipeBookTheme
import kotlinx.coroutines.launch
import com.example.recipebook.ui.screens.AddRecipeScreen

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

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

                var selectedScreen by rememberSaveable {
                    mutableStateOf("home")
                }

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        SideMenu(
                            selectedScreen = selectedScreen,
                            onScreenSelected = { screen ->
                                selectedScreen = screen

                                scope.launch {
                                    drawerState.close()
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
                                            scope.launch {
                                                drawerState.open()
                                            }
                                        }
                                    ) {
                                        Text("☰")
                                    }
                                }
                            )
                        }
                    ) { innerPadding ->
                        when (selectedScreen) {
                            "home" -> HomeScreen(
                                modifier = Modifier.padding(innerPadding),
                                onAddRecipeClick = {
                                    selectedScreen = "addRecipe"
                                }
                            )

                            "addRecipe" -> AddRecipeScreen(
                                modifier = Modifier.padding(innerPadding)
                            )

                            "settings" -> SettingsScreen(
                                selectedTheme = selectedTheme,
                                onThemeSelected = { theme ->
                                    selectedTheme = theme
                                },
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                        }
                    }
                }
            }
        }
    }
