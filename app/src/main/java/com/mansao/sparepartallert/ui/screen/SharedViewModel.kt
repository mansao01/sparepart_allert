package com.mansao.sparepartallert.ui.screen;

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel;

class SharedViewModel : ViewModel() {
    var soId by mutableIntStateOf(0)

    fun updateSoId(newId: Int) {
        soId = newId
    }
}