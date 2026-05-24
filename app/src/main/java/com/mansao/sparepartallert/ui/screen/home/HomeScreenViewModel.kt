package com.mansao.sparepartallert.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mansao.sparepartallert.data.SparepartAllertRepository
import com.mansao.sparepartallert.data.local.model.SparepartAllertData
import com.mansao.sparepartallert.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    private val repository: SparepartAllertRepository
) : ViewModel() {
    private var _uiState: MutableStateFlow<UiState<List<SparepartAllertData>>> =
        MutableStateFlow(UiState.Standby)
    val uiState: Flow<UiState<List<SparepartAllertData>>> = _uiState

    init {
        getAllData()
    }

    private fun setLoadingState() {
        _uiState.value = UiState.Standby

    }

    fun getAllData() {
        setLoadingState()
        viewModelScope.launch {
            try {
                val data = repository.getAllData()
                _uiState.value = UiState.Success(data)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message.toString())
            }

        }
    }
}