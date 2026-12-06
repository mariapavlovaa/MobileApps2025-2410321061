package com.example.recipebook.utils

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import java.io.File
import java.util.UUID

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
}