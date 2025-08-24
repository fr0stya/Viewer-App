package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.models.FullProductItem
import com.example.myapplication.domain.models.ProductItem
import com.example.myapplication.domain.products_interactor.IProductsInteractor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent

class DetailsViewModel(
    val interactor: IProductsInteractor,
) : ViewModel(), KoinComponent {
    private val _product = MutableStateFlow<FullProductItem?>(null)
    val product = _product.asStateFlow()

    fun onViewReady(id: Int) {
        viewModelScope.launch {
            _product.emit(interactor.getProduct(id))
        }
    }
}