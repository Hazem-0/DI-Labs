package com.example.products_app

import android.app.Application
import com.example.products_app.di.dataModule
import dagger.hilt.android.HiltAndroidApp
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class ProductApplication :  Application()
{
  override fun onCreate() {
    super.onCreate()
      startKoin {
          androidContext(this@ProductApplication)
          modules(dataModule)
      }
  }

}