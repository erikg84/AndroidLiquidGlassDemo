package com.example.myapplication.data.repository

import android.content.Context
import com.example.myapplication.data.db.dao.ProductDao
import com.example.myapplication.data.db.entity.ProductEntity
import com.example.myapplication.model.Product
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val dao: ProductDao,
) : ProductRepository {

    private val json = Json { ignoreUnknownKeys = true }

    override fun getAllFlow(): Flow<List<Product>> =
        dao.getAllFlow().map { it.map(ProductEntity::toDomain) }

    override fun getByDepartmentFlow(department: String): Flow<List<Product>> =
        dao.getByDepartmentFlow(department).map { it.map(ProductEntity::toDomain) }

    override fun getSavedFlow(): Flow<List<Product>> =
        dao.getSavedFlow().map { it.map(ProductEntity::toDomain) }

    override suspend fun setSaved(id: Int, saved: Boolean) = dao.setSaved(id, saved)

    suspend fun seedIfEmpty() {
        if (dao.count() > 0) return
        val raw = context.assets.open("products.json").bufferedReader().readText()
        val dtos = json.decodeFromString<List<ProductDto>>(raw)
        dao.upsertAll(dtos.map { it.toEntity() })
    }
}

@Serializable
private data class ProductDto(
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
) {
    fun toEntity() = ProductEntity(
        id = id, name = name, category = category, department = department,
        price = price, originalPrice = originalPrice, discountPercent = discountPercent,
        rating = rating, reviewCount = reviewCount, emoji = emoji,
        colorArgb = colorArgb, description = description, isSaved = isSaved,
    )
}
