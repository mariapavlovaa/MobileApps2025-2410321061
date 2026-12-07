package com.example.recipebook.ui.components

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URL

@Composable
fun RemoteRecipeImage(
    imageUrl: String,
    modifier: Modifier = Modifier
) {
    var imageBitmap by remember(imageUrl) {
        mutableStateOf<ImageBitmap?>(null)
    }

    var isLoading by remember(imageUrl) {
        mutableStateOf(true)
    }

    LaunchedEffect(imageUrl) {
        try {
            imageBitmap = withContext(Dispatchers.IO) {
                val connection = URL(imageUrl).openConnection()

                connection.connectTimeout = 10000
                connection.readTimeout = 10000

                connection.getInputStream().use { input ->
                    BitmapFactory.decodeStream(input)?.asImageBitmap()
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            imageBitmap = null
        } finally {
            isLoading = false
        }
    }

    val bitmap = imageBitmap

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        if (bitmap != null) {
            Image(
                bitmap = bitmap,
                contentDescription = "Recipe photo",
                modifier = Modifier.matchParentSize(),
                contentScale = ContentScale.Crop
            )
        } else if (isLoading) {
            CircularProgressIndicator()
        } else {
            Text("Image unavailable")
        }
    }
}