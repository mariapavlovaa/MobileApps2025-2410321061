package com.example.recipebook.ui.components

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale

@Composable
fun RecipeImage(
    imagePath: String?,
    modifier: Modifier = Modifier
) {
    val bitmap = remember(imagePath) {
        imagePath?.let {
            BitmapFactory.decodeFile(it)?.asImageBitmap()
        }
    }

    if (bitmap != null) {
        Image(
            bitmap = bitmap,
            contentDescription = "Recipe photo",
            modifier = modifier,
            contentScale = ContentScale.Crop
        )
    }
}