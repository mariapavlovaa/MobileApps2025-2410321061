package com.example.recipebook.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    selectedTheme: String,
    onThemeSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(20.dp)
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Appearance",
            modifier = Modifier.padding(top = 24.dp),
            style = MaterialTheme.typography.titleMedium
        )

        val themes = listOf(
            "System default",
            "Light mode",
            "Dark mode"
        )

        themes.forEach { theme ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = theme == selectedTheme,
                    onClick = {
                        onThemeSelected(theme)
                    }
                )

                Text(text = theme)
            }
        }
    }
}