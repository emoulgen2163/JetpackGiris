package com.mycompany.jetpackgiris.data.repository

import com.mycompany.jetpackgiris.data.local.ProductDao
import com.mycompany.jetpackgiris.data.model.Product
import com.mycompany.jetpackgiris.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductRepositoryImplementation @Inject constructor(private val dao: ProductDao): ProductRepository {

    override fun getAllProducts() = dao.getAllProducts()

    override suspend fun addProduct(product: Product) = dao.addProduct(product)

    override suspend fun deleteProduct(product: Product) = dao.deleteProduct(product)
}