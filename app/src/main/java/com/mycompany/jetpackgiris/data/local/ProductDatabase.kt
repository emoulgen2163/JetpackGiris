package com.mycompany.jetpackgiris.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mycompany.jetpackgiris.data.model.Product

@Database([Product::class], version = 1)
abstract class ProductDatabase: RoomDatabase() {

    abstract val productDao: ProductDao

    companion object{
        const val DATABASE_NAME = "product_db"
    }
}