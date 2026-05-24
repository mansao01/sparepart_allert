package com.mansao.sparepartallert.ui.screen.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mansao.sparepartallert.data.local.model.SparepartAllertData
import com.mansao.sparepartallert.ui.common.UiState
import com.mansao.sparepartallert.ui.coponent.SoListItem

@Composable
fun HomeScreen(
    navigateToAdd: () -> Unit,
    homeScreenViewModel: HomeScreenViewModel = hiltViewModel()
) {
    homeScreenViewModel.getAllData()
    Scaffold (
            floatingActionButton = { AddListFAB(navigateToAdd) }
            ) { scaffoldPadding ->
        Column(Modifier.padding(scaffoldPadding)) {

            homeScreenViewModel.uiState.collectAsState(initial = UiState.Standby).value.let { uiState ->
                when (uiState) {
                    is UiState.Error -> {}
                    UiState.Standby -> {}
                    is UiState.Success -> {
                        HomeScreenContent(uiState.data)
                    }
                }
            }
        }
    }
}


@Composable
fun HomeScreenContent(dataList: List<SparepartAllertData>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        items(dataList) {
            SoListItem(sparepartAllertData = it)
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