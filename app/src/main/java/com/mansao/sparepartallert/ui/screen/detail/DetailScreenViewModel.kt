package com.mansao.sparepartallert.ui.screen.detail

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
class DetailScreenViewModel @Inject constructor(
    private val sparepartAllertRepository: SparepartAllertRepository
) : ViewModel() {

    private var _uiState: MutableStateFlow<UiState<SparepartAllertData>> =
        MutableStateFlow(UiState.Standby)
    val uiState: Flow<UiState<SparepartAllertData>> = _uiState
    fun getDetailDataById(id: Int) {
        viewModelScope.launch {
            val result = sparepartAllertRepository.getDetailData(id)
            _uiState.value = UiState.Success(result)
        }
    }
}