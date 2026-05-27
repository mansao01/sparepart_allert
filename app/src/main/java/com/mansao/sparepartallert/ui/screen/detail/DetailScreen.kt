package com.mansao.sparepartallert.ui.screen.detail

import android.content.Context
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage
import com.mansao.sparepartallert.ui.common.UiState
import com.mansao.sparepartallert.ui.screen.SharedViewModel
import com.mansao.sparepartallert.utils.shareImageIntent

@Composable
fun DetailScreen(
    detailScreenViewModel: DetailScreenViewModel = hiltViewModel(),
    sharedViewModel: SharedViewModel,
    navigateBack: () -> Unit
) {
    val context = LocalContext.current
    val listId = sharedViewModel.soId
    LaunchedEffect(Unit) {
        detailScreenViewModel.getDetailDataById(listId)
    }
    detailScreenViewModel.uiState.collectAsState(UiState.Standby).value.let { uiState ->
        when (uiState) {
            is UiState.Error -> {

            }

            UiState.Standby -> {}
            is UiState.Success -> {
                uiState.data.imageFilePath?.let {
                    DetailScreenContent(
                        navigateBack,
                        imagePath = it,
                        context = context
                    )
                }
            }
        }
    }

}

@Composable
fun DetailScreenContent(navigateBack: () -> Unit, imagePath: String, context: Context) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Scaffold(
            topBar = { DetailTopBar { navigateBack() } }
        ) { scaffoldPadding ->
            Column(Modifier.padding(scaffoldPadding)) {
                AsyncImage(
                    model = imagePath,
                    contentDescription = "Sparepart Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .size(400.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .pointerInput(imagePath) {
                            detectTapGestures(
                                onLongPress = { _ ->
                                    shareImageIntent(context, imagePath)
                                }
                            )
                        }
                )
            }
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailTopBar(
    navigateBack: () -> Unit
) {
    TopAppBar(title = { }, navigationIcon = {
        IconButton(onClick = { navigateBack() }) {
            Icon(imageVector = Icons.Outlined.ArrowBack, contentDescription = null)
        }
    })

}