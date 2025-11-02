package com.mycompany.jetpackgiris.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mycompany.jetpackgiris.data.model.Product
import com.mycompany.jetpackgiris.domain.usecase.InsertProductUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val insertProductUseCase: InsertProductUseCase): ViewModel() {

    fun addProduct(product: Product){
        viewModelScope.launch {
            insertProductUseCase.insertProduct(product)
        }
    }
}