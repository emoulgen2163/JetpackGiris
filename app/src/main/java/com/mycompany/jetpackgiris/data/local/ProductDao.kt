package com.mycompany.jetpackgiris.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.mycompany.jetpackgiris.data.model.Product
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {

    @Query("SELECT * FROM product_table")
    fun getAllProducts(): Flow<List<Product>>

    @Insert()
    suspend fun addProduct(product: Product)

    @Delete
    suspend fun deleteProduct(product: Product)
}