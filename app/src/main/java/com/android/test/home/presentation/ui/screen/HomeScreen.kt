package com.android.test.home.presentation.ui.screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.test.home.presentation.viewmodel.HomeVM

@Composable
fun HomeScreen(
    modifier: Modifier,
    homeViewModel: HomeVM = hiltViewModel()
) {
    val productUiState by homeViewModel.productUiState.collectAsStateWithLifecycle()

    when {
        productUiState.isLoading -> {
            CircularProgressIndicator()
        }

        productUiState.error != null -> {
            Text(text = productUiState.error.toString())
        }

        else -> {
            if (productUiState.products.isNullOrEmpty().not()) {
                LazyColumn() {
                    items(productUiState.products!!.size) { index ->
                        Text(text = productUiState.products!![index]?.title.toString())
                    }
                }
            }
        }


    }

}