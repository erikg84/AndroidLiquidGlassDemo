package com.example.myapplication.model

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val department: String,
    val price: Int,
    val originalPrice: Int? = null,
    val discountPercent: Int? = null,
    val rating: Float? = null,
    val reviewCount: Int? = null,
    val emoji: String = "",
    val colorArgb: Long = 0xFFE8E0D4L,
    val description: String = "",
    val isSaved: Boolean = false,
)
