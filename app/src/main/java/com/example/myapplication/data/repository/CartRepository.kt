package com.example.myapplication.data.repository

import com.example.myapplication.model.CartItem
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    fun getCartFlow(): Flow<List<CartItem>>
    fun getCartCountFlow(): Flow<Int>
    suspend fun addOrIncrement(productId: Int)
    suspend fun updateQuantity(itemId: Int, qty: Int)
    suspend fun removeItem(itemId: Int)
    suspend fun clear()
}
