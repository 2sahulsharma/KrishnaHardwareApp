package com.example.hardwareshop.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sales")
data class Sale(
    @PrimaryKey val id: String,
    val date: Long,
    val total: Double,
    val paymentMethod: String,
    val customerId: String?,
    val updatedAt: Long
)

@Entity(tableName = "sale_items")
data class SaleItem(
    @PrimaryKey val id: String,
    val saleId: String,
    val productId: String,
    val qty: Double,
    val unit: String?,
    val price: Double,
    val lineTotal: Double
)
