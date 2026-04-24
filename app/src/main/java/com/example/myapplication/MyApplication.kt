package com.example.myapplication

import android.app.Application
import com.example.myapplication.data.repository.ProductRepositoryImpl
import com.example.myapplication.data.repository.StoreRepositoryImpl
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class MyApplication : Application() {
    @Inject lateinit var productRepo: ProductRepositoryImpl
    @Inject lateinit var storeRepo: StoreRepositoryImpl

    override fun onCreate() {
        super.onCreate()
        CoroutineScope(Dispatchers.IO).launch {
            productRepo.seedIfEmpty()
            storeRepo.seedIfEmpty()
        }
    }
}
