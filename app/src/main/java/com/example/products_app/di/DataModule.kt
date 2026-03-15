package com.example.products_app.di

import android.content.Context
import androidx.room.Room
import com.example.di_starterapplication.data.repository.ProductsRepository
import com.example.di_starterapplication.data.repository.ProductsRepositoryImpl
import com.example.products_app.all.AllProductsViewModel
import com.example.products_app.data.local.LocalDataSource
import com.example.products_app.data.local.ProductsDao
import com.example.products_app.data.local.ProductsDataBase
import com.example.products_app.data.local.ProductsLocalDataSource
import com.example.products_app.data.remote.ProductService
import com.example.products_app.data.remote.ProductsRemoteDataSourceImpl
import com.example.products_app.data.remote.RemoteDataSource
import com.example.products_app.fav.FavProductsViewModel
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


val dataModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = ProductsDataBase::class.java,
            name = "product_room.db"
        ).build()
    }

    single {
        get<ProductsDataBase>().getProductsDao()
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<ProductService> {
        get<Retrofit>().create(ProductService::class.java)
    }

    single<ProductsRepository> { ProductsRepositoryImpl(get(), get()) }
    single<RemoteDataSource> { ProductsRemoteDataSourceImpl(get()) }
    single<LocalDataSource> { ProductsLocalDataSource(get()) }

    viewModel { AllProductsViewModel(get()) }
    viewModel { FavProductsViewModel(get()) }
}