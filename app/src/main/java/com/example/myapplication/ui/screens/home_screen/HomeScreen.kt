package com.example.myapplication.ui.screens.home_screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.myapplication.ui.viewmodel.MainViewModel
import com.example.myapplication.ui.raw.HeaderProductItem
import com.example.myapplication.ui.raw.ProductItemView
import com.example.myapplication.ui.screens.Screens
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(navController: NavController, viewModel: MainViewModel = koinViewModel()) {
    val list by viewModel.productList.collectAsStateWithLifecycle()
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .systemBarsPadding(),
        floatingActionButton = {
            FloatingActionButton(onClick = { viewModel.onViewReady() }) {
                Icon(Icons.Default.Refresh, null)
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = innerPadding
        ) {
            item { HeaderProductItem() }
            items(list) { item ->
                ProductItemView(item) { navController.navigate(Screens.DetailScreen(it)) }
            }
        }
    }
}