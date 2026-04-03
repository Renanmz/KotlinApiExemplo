package com.senac.restapi.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.senac.restapi.API.ApiClient
import com.senac.restapi.Model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel: ViewModel() {

    val api = ApiClient.productApi

    private val _products = MutableStateFlow<List<Product>>(
        emptyList()
    )

    val products : StateFlow<List<Product>> = _products.asStateFlow()

    fun loadProducts() {
        viewModelScope.launch {      // lancando um segundo processador
            val response = api.getProducts()
            _products.value = response.products
        }
    }
}