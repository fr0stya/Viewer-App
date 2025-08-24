package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.products_interactor.IProductsInteractor
import com.example.myapplication.domain.models.ProductItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent

class MainViewModel(
    val interactor: IProductsInteractor,
): ViewModel(), KoinComponent {
    private val _product = MutableStateFlow<List<ProductItem>>(emptyList())

    val productList = _product.asStateFlow()

    fun onViewReady(){
        viewModelScope.launch {
            _product.emit(interactor.getProductList())
        }
    }
}

