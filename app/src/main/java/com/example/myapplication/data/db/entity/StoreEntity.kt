package com.example.myapplication.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.myapplication.model.PickupStore

@Entity(tableName = "stores")
data class StoreEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val address: String,
    val city: String,
    val distance: String,
    val stock: String,
    val stockCount: Int,
    val isActive: Boolean,
    val isLowStock: Boolean,
    val readyTime: String,
    val phone: String,
    val hours: String,
) {
    fun toDomain() = PickupStore(
        id = id, name = name, address = address, city = city,
        distance = distance, stock = stock, stockCount = stockCount,
        isActive = isActive, isLowStock = isLowStock, readyTime = readyTime,
        phone = phone, hours = hours,
    )
}
