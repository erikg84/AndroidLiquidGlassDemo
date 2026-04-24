package com.example.myapplication.data.repository

import com.example.myapplication.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getAllFlow(): Flow<List<Product>>
    fun getByDepartmentFlow(department: String): Flow<List<Product>>
    fun getSavedFlow(): Flow<List<Product>>
    suspend fun setSaved(id: Int, saved: Boolean)
}
