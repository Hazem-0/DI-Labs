package com.example.products_app

import android.app.Application
import com.example.products_app.servicelocator.AppContainer

class ProductApplication :  Application(){
    lateinit var appContainer: AppContainer

    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer(this)

    }

}