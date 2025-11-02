package com.mycompany.jetpackgiris.presentation.favourites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mycompany.jetpackgiris.data.model.Product
import com.mycompany.jetpackgiris.domain.usecase.DeleteProductUseCase
import com.mycompany.jetpackgiris.domain.usecase.GetAllProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavouriteViewModel @Inject constructor(private val getAllProductsUseCase: GetAllProductsUseCase, private val deleteProductUseCase: DeleteProductUseCase): ViewModel() {

    private val _products = MutableStateFlow(FavouriteState())
    val product: StateFlow<FavouriteState> = _products.asStateFlow()

    init {
        getAllProducts()
    }

    fun getAllProducts(){
        getAllProductsUseCase.getAllProducts().onEach { product ->
            _products.update {
                FavouriteState(products = product)
            }
        }.launchIn(viewModelScope)

    }

    fun deleteProduct(product: Product){
        viewModelScope.launch {
            deleteProductUseCase.deleteProduct(product)
        }
    }
}