package com.mansao.sparepartallert.utils

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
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

fun copyUriToInternalStorage(context: Context, uri: Uri): String? {
    return try {
        // Generate a clean unique filename for the file system
        val fileName = "img_${UUID.randomUUID()}.jpg"
        val outputFile = File(context.filesDir, fileName)

        // Open input stream from the system URI and write it to our local file
        context.contentResolver.openInputStream(uri)?.use { inputStream ->
            FileOutputStream(outputFile).use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }
        // Return the absolute file path to store in Room
        outputFile.absolutePath
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}