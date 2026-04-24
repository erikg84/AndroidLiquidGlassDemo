package com.example.myapplication.data.db.dao

import androidx.room.*
import com.example.myapplication.data.db.entity.CartItemEntity
import com.example.myapplication.data.db.entity.CartItemWithProduct
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Transaction
    @Query("SELECT * FROM cart_items ORDER BY addedAt DESC")
    fun getCartFlow(): Flow<List<CartItemWithProduct>>

    @Query("SELECT COUNT(*) FROM cart_items")
    fun getCartCountFlow(): Flow<Int>

    @Query("SELECT * FROM cart_items WHERE productId = :productId LIMIT 1")
    suspend fun getByProductId(productId: Int): CartItemEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: CartItemEntity)

    @Query("UPDATE cart_items SET quantity = :qty WHERE id = :id")
    suspend fun updateQuantity(id: Int, qty: Int)

    @Query("DELETE FROM cart_items WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("DELETE FROM cart_items")
    suspend fun clear()
}
