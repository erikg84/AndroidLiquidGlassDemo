package com.example.myapplication.data.repository

import com.example.myapplication.data.db.dao.CartDao
import com.example.myapplication.data.db.entity.CartItemEntity
import com.example.myapplication.model.CartItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CartRepositoryImpl @Inject constructor(private val dao: CartDao) : CartRepository {

    override fun getCartFlow(): Flow<List<CartItem>> =
        dao.getCartFlow().map { rows ->
            rows.map { row ->
                CartItem(
                    id = row.cartItem.id,
                    product = row.product.toDomain(),
                    quantity = row.cartItem.quantity,
                    addedAt = row.cartItem.addedAt,
                )
            }
        }

    override fun getCartCountFlow(): Flow<Int> = dao.getCartCountFlow()

    override suspend fun addOrIncrement(productId: Int) {
        val existing = dao.getByProductId(productId)
        if (existing != null) dao.updateQuantity(existing.id, existing.quantity + 1)
        else dao.insert(CartItemEntity(productId = productId, quantity = 1))
    }

    override suspend fun updateQuantity(itemId: Int, qty: Int) {
        if (qty <= 0) dao.delete(itemId) else dao.updateQuantity(itemId, qty)
    }

    override suspend fun removeItem(itemId: Int) = dao.delete(itemId)
    override suspend fun clear() = dao.clear()
}
