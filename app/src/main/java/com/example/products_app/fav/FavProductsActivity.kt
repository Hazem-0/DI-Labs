package com.example.products_app.fav

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.products_app.ProductApplication

class FavProductsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // enableEdgeToEdge()
        setContent {
            val appContainer = (application as ProductApplication).appContainer
            val viewModel = ViewModelProvider(this, FavProductFactory(appContainer.repository)
            )[FavProductsViewModel::class.java]
            FavProductsScreen(viewModel)
        }
    }
}

