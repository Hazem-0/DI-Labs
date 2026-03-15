package com.example.products_app.all

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.products_app.ProductApplication
import dagger.hilt.android.AndroidEntryPoint
import org.koin.androidx.compose.koinViewModel



class AllProductsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {


            val viewModel: AllProductsViewModel = koinViewModel()

            AllProductsScreen(viewModel)
        }
    }
}
