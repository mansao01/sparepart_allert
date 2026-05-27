package com.mansao.sparepartallert.ui.screen.home

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.mansao.sparepartallert.data.local.model.SparepartAllertData
import com.mansao.sparepartallert.ui.common.UiState
import com.mansao.sparepartallert.ui.coponent.SoListItem
import com.mansao.sparepartallert.ui.screen.SharedViewModel

@Composable
fun HomeScreen(
    navigateToAdd: () -> Unit,
    navigateToDetail: () -> Unit,
    sharedViewModel: SharedViewModel,
    homeScreenViewModel: HomeScreenViewModel = hiltViewModel()
) {
    homeScreenViewModel.getAllData()
    Scaffold(
        floatingActionButton = { AddListFAB(navigateToAdd) }
    ) { scaffoldPadding ->
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(Modifier.padding(scaffoldPadding)) {

                homeScreenViewModel.uiState.collectAsState(initial = UiState.Standby).value.let { uiState ->
                    when (uiState) {
                        is UiState.Error -> {}
                        UiState.Standby -> {}
                        is UiState.Success -> {
                            HomeScreenContent(
                                dataList = uiState.data,
                                navigateToDetail = navigateToDetail,
                                sharedViewModel = sharedViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun HomeScreenContent(
    dataList: List<SparepartAllertData>,
    navigateToDetail: () -> Unit,
    sharedViewModel: SharedViewModel
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        items(dataList) {
            SoListItem(
                sparepartAllertData = it,
               modifier = Modifier.clickable{
                   navigateToDetail()
                   it.id?.let { newId  ->sharedViewModel.updateSoId(newId) }
               }
            )
        }
    }

}

@Composable
fun AddListFAB(
    navigateToAdd: () -> Unit
) {
    FloatingActionButton(
        onClick = {
            navigateToAdd()
        },
    ) {
        Icon(imageVector = Icons.Default.Add, contentDescription = "Add   Icon")
    }
}