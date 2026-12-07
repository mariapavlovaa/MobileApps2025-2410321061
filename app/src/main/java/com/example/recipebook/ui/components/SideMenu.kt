package com.example.recipebook.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SideMenu(
    selectedScreen: String,
    onScreenSelected: (String) -> Unit
) {
    ModalDrawerSheet {

        Text(
            text = "RecipeBook",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(24.dp)
        )

        HorizontalDivider()

        NavigationDrawerItem(
            label = { Text("My Recipes") },
            selected = selectedScreen == "home",
            onClick = { onScreenSelected("home") }
        )

        NavigationDrawerItem(
            label = { Text("Favorites") },
            selected = selectedScreen == "favorites",
            onClick = { onScreenSelected("favorites") }
        )

        NavigationDrawerItem(
            label = { Text("Recipe Discovery") },
            selected = selectedScreen == "discovery",
            onClick = {
                onScreenSelected("discovery")
            }
        )

        HorizontalDivider()

        NavigationDrawerItem(
            label = { Text("Settings") },
            selected = selectedScreen == "settings",
            onClick = { onScreenSelected("settings") }
        )
    }
}