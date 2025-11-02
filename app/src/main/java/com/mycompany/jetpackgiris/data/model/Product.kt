package com.mycompany.jetpackgiris.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("product_table")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String
)
