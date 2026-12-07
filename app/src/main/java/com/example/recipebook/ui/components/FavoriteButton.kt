package com.example.recipebook.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics

@Composable
fun FavoriteButton(
    isFavorite: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier.semantics {
            contentDescription = if (isFavorite)
                "Remove from favorites"
            else
                "Add to favorites"
        }
    ) {
        Text(
            text = if (isFavorite) "♥" else "♡",
            fontSize = 28.sp,
            color = if (isFavorite)
                Color(0xFFE53935)
            else
                MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}