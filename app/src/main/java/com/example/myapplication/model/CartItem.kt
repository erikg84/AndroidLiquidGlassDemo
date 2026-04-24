package com.example.myapplication.model

data class CartItem(
    val id: Int,
    val product: Product,
    val quantity: Int,
    val addedAt: Long = System.currentTimeMillis(),
)
