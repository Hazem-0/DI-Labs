package com.example.products_app.all

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.products_app.ProductApplication

class AllProductsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val appContiner =(application as ProductApplication).appContainer
            val viewModel = ViewModelProvider(this, AllProductFactory(appContiner.repository))[AllProductsViewModel::class.java]

            AllProductsScreen(viewModel)
        }
    }
}
