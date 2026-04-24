package com.example.myapplication.data.db.dao

import androidx.room.*
import com.example.myapplication.data.db.entity.StoreEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StoreDao {
    @Query("SELECT * FROM stores ORDER BY distance ASC")
    fun getAllFlow(): Flow<List<StoreEntity>>

    @Query("SELECT COUNT(*) FROM stores")
    suspend fun count(): Int

    @Upsert
    suspend fun upsertAll(stores: List<StoreEntity>)

    @Query("UPDATE stores SET isActive = (id = :id)")
    suspend fun setActive(id: Int)
}
