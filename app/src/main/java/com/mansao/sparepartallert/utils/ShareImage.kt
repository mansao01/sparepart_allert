package com.mansao.sparepartallert.utils

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import java.io.File

fun shareImageIntent(context: Context, imagePath: String) {
    if (imagePath.isBlank()) return

    val file = File(imagePath)
    if (!file.exists()) return

    // Create the secure URI using the authority defined in your Manifest
    val authority = "${context.packageName}.fileprovider"
    val uri = FileProvider.getUriForFile(context, authority, file)

    val shareIntent = Intent().apply {
        action = Intent.ACTION_SEND
        putExtra(Intent.EXTRA_STREAM, uri)
        type = "image/*"
        // VERY IMPORTANT: Grants the receiving app permission to read the file
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }

    // Launch the system share sheet
    context.startActivity(Intent.createChooser(shareIntent, "Share Sparepart Image"))
}