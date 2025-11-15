package com.example.hardwareshop.data.dao

import androidx.room.Dao
import androidx.room.Insert
import com.example.hardwareshop.data.entities.Sale
import com.example.hardwareshop.data.entities.SaleItem

@Dao
interface SaleDao {
    @Insert
    suspend fun insertSale(sale: Sale)

    @Insert
    suspend fun insertSaleItem(item: SaleItem)
}
