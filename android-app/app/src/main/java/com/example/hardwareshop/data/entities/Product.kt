package com.example.hardwareshop.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey val id: String,
    val sku: String?,
    val name: String,
    val description: String?,
    val category: String?,
    val costPrice: Double,
    val salePrice: Double,
    val taxRate: Double,
    val stockQty: Int,
    val reorderLevel: Int,
    val imagePath: String?,
    val updatedAt: Long
)
