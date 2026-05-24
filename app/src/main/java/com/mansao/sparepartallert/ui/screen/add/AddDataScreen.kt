package com.mansao.sparepartallert.ui.screen.add

import android.R.attr.timeZone
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mansao.sparepartallert.ui.common.UiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@Composable
fun AddDataScreen(
    navigateBack: () -> Unit,
    addDataViewModel: AddDataViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    AddDataContent(navigateBack, addDataViewModel)

    // Quick tip: Changed to LaunchedEffect for side effects like Toasts or Navigation.
    // Tying Toasts directly into a raw composable block can trigger multiple times during re-compositions!
    val uiState by addDataViewModel.uiState.collectAsState(initial = UiState.Standby)
    LaunchedEffect(uiState) {
        when (uiState) {
            is UiState.Error -> Toast.makeText(context, "Failed to save", Toast.LENGTH_SHORT).show()
            UiState.Standby -> {}
            is UiState.Success -> navigateBack()
        }
    }
}

@Composable
fun AddDataContent(
    navigateBack: () -> Unit,
    addDataViewModel: AddDataViewModel
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    // 1. Observe all form states from the ViewModel
    val soNumber by addDataViewModel.soNumber.collectAsStateWithLifecycle()
    val date by addDataViewModel.date.collectAsStateWithLifecycle()
    val bank by addDataViewModel.bank.collectAsStateWithLifecycle()
    val machineType by addDataViewModel.machineType.collectAsStateWithLifecycle()
    val machineId by addDataViewModel.machineId.collectAsStateWithLifecycle()
    val note by addDataViewModel.note.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { AddDataTopBar { navigateBack() } }
    ) { scaffoldPadding ->
        Column(
            Modifier
                .padding(scaffoldPadding)
                .padding(horizontal = 12.dp)
        ) {

            OutlinedTextField(
                value = soNumber,
                onValueChange = { addDataViewModel.onSoNumberChanged(it) }, // Pass data to VM
                label = { Text(text = "soNumber") },
                placeholder = { Text(text = "soNumber") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = null
                    )
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                shape = RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                keyboardActions = KeyboardActions(onDone = {
                    if (valueChecker(
                            soNumber,
                            machineId,
                            note
                        )
                    ) keyboardController?.hide()
                })
            )

            FormDatePicker(
                selectedDate = date,
                onDateSelected = { chosenDate -> addDataViewModel.onDateChanged(chosenDate) },
                label = "Date",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            )

            // --- Form Dropdown Component BANK
            FormDropDown(
                selectedOption = bank,
                options = addDataViewModel.bankOptions,
                onOptionSelected = { chosenBank -> addDataViewModel.onBankChanged(chosenBank) },
                dropdownUsage = "Bank",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            )

            FormDropDown(
                selectedOption = machineType,
                options = addDataViewModel.machineOptions,
                onOptionSelected = { chosenMachineType ->
                    addDataViewModel.onMachineTypeChanged(
                        chosenMachineType
                    )
                },
                dropdownUsage = "Machine Type",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            )

            OutlinedTextField(
                value = machineId,
                onValueChange = { addDataViewModel.onMachineIdChanged(it) }, // Pass data to VM
                label = { Text(text = "machineId") },
                placeholder = { Text(text = "machineId") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = null
                    )
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                shape = RoundedCornerShape(16.dp)
            )

            OutlinedTextField(
                value = note,
                onValueChange = { addDataViewModel.onNoteChanged(it) }, // Pass data to VM
                label = { Text(text = "note") },
                placeholder = { Text(text = "note") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = null
                    )
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                shape = RoundedCornerShape(16.dp)
            )

            Button(
                modifier = Modifier
                    .padding(top = 12.dp)
                    .fillMaxWidth(),
                onClick = {
                    // No need to create the object here anymore! ViewModel manages its own fields.
                    addDataViewModel.insertData()
                }
            ) {
                Text("Save")
            }
        }
    }
}

fun valueChecker(
    soNumber: String?,
    machineId: String?,
    note: String?,
): Boolean {
    // Put all arguments into a list and check if any of them meet the empty condition
    return listOf(soNumber, machineId, note).any {
        it.isNullOrBlank()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormDatePicker(
    selectedDate: String,
    onDateSelected: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    // Transient UI State to handle showing/hiding the DatePickerDialog popup
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    // --- Date Picker Dialog UI Logic ---
    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    val selectedMillis = datePickerState.selectedDateMillis
                    if (selectedMillis != null) {
                        // Format the timestamp nicely into a readable text format (UTC safe)
                        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).apply {
                            timeZone = TimeZone.getTimeZone("UTC")
                        }
                        val formattedDate = formatter.format(Date(selectedMillis))

                        // Notify parent layout of state change
                        onDateSelected(formattedDate)
                    }
                    showDatePicker = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    // --- Visual Text Input Trigger ---
    Box(modifier = modifier) {
        OutlinedTextField(
            value = selectedDate.ifEmpty { "Select Date" },
            onValueChange = { },
            label = { Text(text = label) },
            readOnly = true, // Prevents software keyboard input
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.DateRange,
                    contentDescription = null
                )
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        // Invisible touch interceptor over the text field
        Box(
            modifier = Modifier
                .matchParentSize()
                .clickable { showDatePicker = true }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormDropDown(
    selectedOption: String,
    options: List<String>,
    dropdownUsage: String,
    onOptionSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
    ) {
        OutlinedTextField(
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth(),
            readOnly = true,
            value = selectedOption.ifEmpty { "Select a $dropdownUsage" },
            onValueChange = { },
            label = { Text(dropdownUsage) },
            leadingIcon = { Icon(imageVector = Icons.Outlined.Person, contentDescription = null) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { selectionOption ->
                DropdownMenuItem(
                    text = { Text(selectionOption) },
                    onClick = {
                        onOptionSelected(selectionOption)
                        expanded = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddDataTopBar(
    navigateBack: () -> Unit
) {
    TopAppBar(title = { }, navigationIcon = {
        IconButton(onClick = { navigateBack() }) {
            Icon(imageVector = Icons.Outlined.ArrowBack, contentDescription = null)
        }
    })

}