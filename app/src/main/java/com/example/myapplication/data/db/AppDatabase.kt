package com.example.myapplication.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.myapplication.data.db.dao.CartDao
import com.example.myapplication.data.db.dao.ProductDao
import com.example.myapplication.data.db.dao.StoreDao
import com.example.myapplication.data.db.entity.CartItemEntity
import com.example.myapplication.data.db.entity.ProductEntity
import com.example.myapplication.data.db.entity.StoreEntity

@Database(
    entities = [ProductEntity::class, CartItemEntity::class, StoreEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun cartDao(): CartDao
    abstract fun storeDao(): StoreDao

    companion object {
        fun create(context: Context): AppDatabase =
            Room.databaseBuilder(context, AppDatabase::class.java, "wrenchworks.db").build()
    }
}
