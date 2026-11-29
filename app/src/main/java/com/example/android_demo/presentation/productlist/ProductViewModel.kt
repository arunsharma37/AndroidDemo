package com.example.android_demo.presentation.productlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android_demo.domain.usecase.GetProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject  constructor(
    private val getProductsUseCase: GetProductsUseCase):ViewModel(){

    private val _uiState= MutableStateFlow<ProductUiState>(
        ProductUiState.Loading
    )

    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    init {
        fetchProducts()
    }

    fun fetchProducts(){

        viewModelScope.launch {

            _uiState.value= ProductUiState.Loading

            try{
                val products= getProductsUseCase()

                _uiState.value= ProductUiState.Success(products)
            }catch (e: CancellationException){

                throw e
            }catch (e: Exception){

                _uiState.value= ProductUiState.Error(

                    e.message?: "Something went wrong"
                )
            }
        }
    }
}