package com.example.myapplication.di

import android.content.Context
import com.example.myapplication.data.db.AppDatabase
import com.example.myapplication.data.db.dao.CartDao
import com.example.myapplication.data.db.dao.ProductDao
import com.example.myapplication.data.db.dao.StoreDao
import com.example.myapplication.data.repository.*
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): AppDatabase = AppDatabase.create(ctx)
    @Provides @Singleton
    fun provideProductDao(db: AppDatabase): ProductDao = db.productDao()
    @Provides @Singleton
    fun provideCartDao(db: AppDatabase): CartDao = db.cartDao()
    @Provides @Singleton
    fun provideStoreDao(db: AppDatabase): StoreDao = db.storeDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton
    abstract fun bindProductRepository(impl: ProductRepositoryImpl): ProductRepository
    @Binds @Singleton
    abstract fun bindCartRepository(impl: CartRepositoryImpl): CartRepository
    @Binds @Singleton
    abstract fun bindStoreRepository(impl: StoreRepositoryImpl): StoreRepository
}
