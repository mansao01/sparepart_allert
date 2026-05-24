package com.mansao.sparepartallert.ui.common

import com.mansao.sparepartallert.data.local.model.SparepartAllertData

sealed class UiState<out T : Any?> {
    object Standby : UiState<Nothing>()
//    object Loading : UiState<Nothing>()
    data class Success<out T : Any>(val data: T) : UiState<T>()
    data class Error(val errorMessage: String) : UiState<Nothing>()

}