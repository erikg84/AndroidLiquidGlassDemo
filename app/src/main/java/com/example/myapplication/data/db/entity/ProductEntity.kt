package com.example.myapplication.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.myapplication.model.Product

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val category: String,
    val department: String,
    val price: Int,
    val originalPrice: Int?,
    val discountPercent: Int?,
    val rating: Float?,
    val reviewCount: Int?,
    val emoji: String,
    val colorArgb: Long,
    val description: String,
    val isSaved: Boolean,
) {
    fun toDomain() = Product(
        id = id, name = name, category = category, department = department,
        price = price, originalPrice = originalPrice, discountPercent = discountPercent,
        rating = rating, reviewCount = reviewCount, emoji = emoji,
        colorArgb = colorArgb, description = description, isSaved = isSaved,
    )
}
