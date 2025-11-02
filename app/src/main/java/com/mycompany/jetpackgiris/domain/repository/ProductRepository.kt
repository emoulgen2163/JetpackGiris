package com.mycompany.jetpackgiris.domain.repository

import com.mycompany.jetpackgiris.data.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {

    fun getAllProducts(): Flow<List<Product>>
    suspend fun addProduct(product: Product)
    suspend fun deleteProduct(product: Product)
}