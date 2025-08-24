package com.example.myapplication.ui.screens.details_screen

import ProductDetailScreen
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.myapplication.ui.viewmodel.DetailsViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun DetailsScreen(
    id: Int, viewModel: DetailsViewModel = koinViewModel()
) {
    val product by viewModel.product.collectAsStateWithLifecycle()
    LaunchedEffect(id) {
        viewModel.onViewReady(id)
    }
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
    ) { innerPadding ->
        product?.let { ProductDetailScreen(it, Modifier.padding(innerPadding)) }
    }
}

