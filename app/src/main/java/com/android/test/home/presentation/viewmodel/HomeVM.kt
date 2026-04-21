package com.android.test.home.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.test.base.network.NetworkResult
import com.android.test.home.domain.entity.Product
import com.android.test.home.domain.usecase.GetProductUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeVM @Inject constructor(
    private val getProductUseCase: GetProductUseCase
) : ViewModel() {

    private val _productUiState = MutableStateFlow(ProductUiState())
    val productUiState = _productUiState

    init {
        fetchHomeData()
    }

    fun fetchHomeData() {
        viewModelScope.launch {
            getProductUseCase.invoke().onStart {
                _productUiState.value = ProductUiState(isLoading = true)
            }.collect { result ->

                _productUiState.value = ProductUiState(isLoading = false)
                _productUiState.value = when (result) {
                    is NetworkResult.Success -> {
                        ProductUiState(products = result.data.products)
                    }

                    is NetworkResult.Failure -> {
                        ProductUiState(error = result.errorMessage)

                    }
                }

            }
        }
    }
}

data class ProductUiState(
    val isLoading: Boolean = false,
    val products: List<Product?>? = emptyList(),
    val error: String? = null
)