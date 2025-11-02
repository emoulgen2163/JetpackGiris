package com.mycompany.jetpackgiris.presentation.favourites

import com.mycompany.jetpackgiris.data.model.Product

data class FavouriteState(
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = false,
    val error: String = ""
)
