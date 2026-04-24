package com.example.myapplication.data.repository

import android.content.Context
import com.example.myapplication.data.db.dao.StoreDao
import com.example.myapplication.data.db.entity.StoreEntity
import com.example.myapplication.model.PickupStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StoreRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val dao: StoreDao,
) : StoreRepository {

    private val json = Json { ignoreUnknownKeys = true }

    override fun getAllFlow(): Flow<List<PickupStore>> =
        dao.getAllFlow().map { it.map(StoreEntity::toDomain) }

    override suspend fun setActive(id: Int) = dao.setActive(id)

    suspend fun seedIfEmpty() {
        if (dao.count() > 0) return
        val raw = context.assets.open("stores.json").bufferedReader().readText()
        val dtos = json.decodeFromString<List<StoreDto>>(raw)
        dao.upsertAll(dtos.map { it.toEntity() })
    }
}

@Serializable
private data class StoreDto(
    val id: Int,
    val name: String,
    val address: String,
    val city: String,
    val distance: String,
    val stock: String,
    val stockCount: Int,
    val isActive: Boolean = false,
    val isLowStock: Boolean = false,
    val readyTime: String,
    val phone: String,
    val hours: String,
) {
    fun toEntity() = StoreEntity(
        id = id, name = name, address = address, city = city,
        distance = distance, stock = stock, stockCount = stockCount,
        isActive = isActive, isLowStock = isLowStock, readyTime = readyTime,
        phone = phone, hours = hours,
    )
}
