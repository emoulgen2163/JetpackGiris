package com.mycompany.jetpackgiris.domain.usecase

import com.mycompany.jetpackgiris.data.model.Product
import com.mycompany.jetpackgiris.domain.repository.ProductRepository
import javax.inject.Inject

class DeleteProductUseCase @Inject constructor(private val productRepository: ProductRepository) {

    suspend fun deleteProduct(product: Product) = productRepository.deleteProduct(product)
}