package com.example.myapplication.data.repository

import com.example.myapplication.model.PickupStore
import kotlinx.coroutines.flow.Flow

interface StoreRepository {
    fun getAllFlow(): Flow<List<PickupStore>>
    suspend fun setActive(id: Int)
}
