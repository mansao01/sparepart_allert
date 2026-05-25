package com.mansao.sparepartallert.utils

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

fun saveImageToInternalStorage(context: Context, bitmap: Bitmap): String {
    // Generate a unique file name so images don't overwrite each other
    val filename = "img_${UUID.randomUUID()}.png"

    // Target the app's internal private directory
    val file = File(context.filesDir, filename)

    FileOutputStream(file).use { outputStream ->
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream)
    }

    // Return the absolute path string to store in Room (e.g., "/data/user/0/your.package/files/img_abc123.png")
    return file.absolutePath
}

suspend fun copyUriToInternalStorage(context: Context, uri: Uri): String? {
    return withContext(Dispatchers.IO) { // Forces work onto background IO thread pool
        try {
            val fileName = "img_${UUID.randomUUID()}.jpg"
            val outputFile = File(context.filesDir, fileName)

            context.contentResolver.openInputStream(uri)?.use { inputStream ->
                FileOutputStream(outputFile).use { outputStream ->
                    inputStream.copyTo(outputStream)
                }
            }
            outputFile.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}