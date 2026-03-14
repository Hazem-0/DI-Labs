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

class AppContainer (private  val application: Application){

    private val retrofit : Retrofit by lazy{
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val productService: ProductService by lazy {
        retrofit.create(ProductService::class.java)
    }
    private val dao: ProductsDao by lazy {
        ProductsDataBase.getInstance(application).getProductsDao()
    }
    private val localDataSource: ProductsLocalDataSource by lazy {
        ProductsLocalDataSource(dao)
    }
    private val remoteDataSource: ProductsRemoteDataSourceImpl by lazy {
        ProductsRemoteDataSourceImpl(productService)
    }
     val repository: ProductsRepositoryImpl by lazy {
        ProductsRepositoryImpl.getInstance(remoteDataSource, localDataSource)
    }


}