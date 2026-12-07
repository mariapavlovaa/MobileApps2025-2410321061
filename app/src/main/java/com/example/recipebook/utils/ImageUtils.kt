package com.example.recipebook.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.File
import java.util.UUID
import java.net.URL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.CancellationException

object ImageUtils {

    fun saveBitmap(
        context: Context,
        bitmap: Bitmap
    ): String {

        val directory = File(context.filesDir, "recipe_images")
        directory.mkdirs()

        val file = File(
            directory,
            "${UUID.randomUUID()}.jpg"
        )

        file.outputStream().use { output ->
            bitmap.compress(
                Bitmap.CompressFormat.JPEG,
                90,
                output
            )
        }

        return file.absolutePath
    }

    fun saveImageFromUri(
        context: Context,
        uri: Uri
    ): String? {

        val directory = File(context.filesDir, "recipe_images")
        directory.mkdirs()

        val file = File(
            directory,
            UUID.randomUUID().toString()
        )

        val input = context.contentResolver
            .openInputStream(uri) ?: return null

        input.use { inputStream ->
            file.outputStream().use { output ->
                inputStream.copyTo(output)
            }
        }

        return file.absolutePath
    }

    suspend fun saveImageFromUrl(
        context: Context,
        imageUrl: String
    ): String? = withContext(Dispatchers.IO) {

        try {
            val connection = URL(imageUrl).openConnection()

            connection.connectTimeout = 10000
            connection.readTimeout = 10000

            val bitmap = connection.getInputStream().use { input ->
                BitmapFactory.decodeStream(input)
            }

            bitmap?.let {
                saveBitmap(context, it)
            }

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            null
        }
    }
}