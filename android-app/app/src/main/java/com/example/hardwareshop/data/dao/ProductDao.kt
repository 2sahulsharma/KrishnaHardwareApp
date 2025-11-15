package com.example.hardwareshop.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.hardwareshop.data.entities.Product

@Dao
interface ProductDao {
    @Query("SELECT * FROM products WHERE lower(name) LIKE '%' || lower(:q) || '%' LIMIT 50")
    suspend fun searchLike(q: String): List<Product>

    @Query("SELECT * FROM products WHERE sku = :sku LIMIT 1")
    suspend fun findBySku(sku: String): Product?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(product: Product)
}
