package com.mansao.sparepartallert.ui.screen.detail

import android.util.Log
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mansao.sparepartallert.ui.screen.SharedViewModel

@Composable
fun DetailScreen(sharedViewModel: SharedViewModel) {
    val listId = sharedViewModel.soId

    Log.d("List ID", listId.toString())
}