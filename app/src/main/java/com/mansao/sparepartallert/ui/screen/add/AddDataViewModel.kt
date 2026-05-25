package com.mansao.sparepartallert.ui.screen.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mansao.sparepartallert.data.SparepartAllertRepository
import com.mansao.sparepartallert.data.local.model.SparepartAllertData
import com.mansao.sparepartallert.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddDataViewModel @Inject constructor(
    val repository: SparepartAllertRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<String>>(UiState.Standby)
    val uiState: StateFlow<UiState<String>> = _uiState.asStateFlow()

    private val _soNumber = MutableStateFlow("")
    val soNumber: StateFlow<String> = _soNumber.asStateFlow()

    private val _date = MutableStateFlow("")
    val date: StateFlow<String> = _date.asStateFlow()

    private val _bank = MutableStateFlow("")
    val bank: StateFlow<String> = _bank.asStateFlow()

    private val _machineType = MutableStateFlow("")
    val machineType: StateFlow<String> = _machineType.asStateFlow()

    private val _machineId = MutableStateFlow("")
    val machineId: StateFlow<String> = _machineId.asStateFlow()

    private val _note = MutableStateFlow("")
    val note: StateFlow<String> = _note.asStateFlow()

    private val _imagePath = MutableStateFlow("")
    val imagePath: StateFlow<String> = _imagePath.asStateFlow()

    val bankOptions = listOf("BCA", "BRI", "BDI", "BNI", "BTN", "BSI")
    val machineOptions = listOf("SR", "VS")

    // --- State Update Functions (Events) ---
    fun onSoNumberChanged(newValue: String) {
        _soNumber.value = newValue.trim()
    }

    fun onDateChanged(newValue: String) {
        _date.value = newValue.trim()
    }

    fun onBankChanged(newValue: String) {
        _bank.value = newValue
    }

    fun onMachineTypeChanged(newValue: String) {
        _machineType.value = newValue.trim()
    }

    fun onMachineIdChanged(newValue: String) {
        _machineId.value = newValue.trim()
    }

    fun onNoteChanged(newValue: String) {
        _note.value = newValue.trim()
    }

    fun onImagePathChanged(newValue: String){
        _imagePath.value = newValue.trim()
    }

    // --- Database Operation ---
    fun insertData() {
        viewModelScope.launch {
            try {
                // Collect the current snapshot of all fields from our state flows
                val data = SparepartAllertData(
                    soNumber = _soNumber.value,
                    date = _date.value,
                    bank = _bank.value,
                    machineId = _machineId.value,
                    machineType = _machineType.value,
                    note = _note.value,
                    imageFilePath = _imagePath.value
                )
                repository.insertData(data)
                _uiState.value = UiState.Success("Success")
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message.toString())
            }
        }
    }
}