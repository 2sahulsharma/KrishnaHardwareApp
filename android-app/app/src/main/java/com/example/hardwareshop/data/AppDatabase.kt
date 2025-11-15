package com.example.hardwareshop.data

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import com.example.hardwareshop.data.entities.Product
import com.example.hardwareshop.data.entities.Sale
import com.example.hardwareshop.data.entities.SaleItem
import com.example.hardwareshop.data.dao.ProductDao
import com.example.hardwareshop.data.dao.SaleDao

@Database(entities = [Product::class, Sale::class, SaleItem::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun saleDao(): SaleDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "hardwareshop.db").build().also { INSTANCE = it }
            }
    }
}
