package com.example.products_app.servicelocator

import android.app.Application
import com.example.di_starterapplication.data.repository.ProductsRepositoryImpl
import com.example.products_app.data.local.ProductsDao
import com.example.products_app.data.local.ProductsDataBase
import com.example.products_app.data.local.ProductsLocalDataSource
import com.example.products_app.data.remote.ProductService
import com.example.products_app.data.remote.ProductsRemoteDataSourceImpl
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ServiceLocator ( private  val application: Application){

    private val retrofit : Retrofit by lazy{
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    fun provideProductDao(): ProductsDao {
        return ProductsDataBase.getInstance(application).getProductsDao()
    }

    fun provideProductService(): ProductService {
        return retrofit.create(ProductService::class.java)
    }

    fun provideProductLocalDataSource(): ProductsLocalDataSource {
        return ProductsLocalDataSource(provideProductDao())
    }

    fun provideProductRemoteDataSource(): ProductsRemoteDataSourceImpl {

        return ProductsRemoteDataSourceImpl(this)
    }

    fun provideProductRepository(): ProductsRepositoryImpl {
        return ProductsRepositoryImpl.getInstance(
            provideProductRemoteDataSource(),
            provideProductLocalDataSource()
        )
    }
}