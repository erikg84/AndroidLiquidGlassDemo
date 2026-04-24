package com.example.myapplication.data.db.dao

import androidx.room.*
import com.example.myapplication.data.db.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Query("SELECT * FROM products ORDER BY name ASC")
    fun getAllFlow(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE department = :dept ORDER BY name ASC")
    fun getByDepartmentFlow(dept: String): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE isSaved = 1 ORDER BY name ASC")
    fun getSavedFlow(): Flow<List<ProductEntity>>

    @Query("SELECT COUNT(*) FROM products")
    suspend fun count(): Int

    @Upsert
    suspend fun upsertAll(products: List<ProductEntity>)

    @Query("UPDATE products SET isSaved = :saved WHERE id = :id")
    suspend fun setSaved(id: Int, saved: Boolean)
}
