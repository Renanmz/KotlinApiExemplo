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
    private val _isLoading = MutableStateFlow(false)

    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    val products : StateFlow<List<Product>> = _products.asStateFlow()

    fun loadProducts() {
        viewModelScope.launch {
            _isLoading.value = true

            val startTime = System.currentTimeMillis()

            try {
                val response = api.getProducts()
                _products.value = response.products
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                val elapsed = System.currentTimeMillis() - startTime
                val minTime = 500L

                if (elapsed < minTime) {
                    kotlinx.coroutines.delay(minTime - elapsed)
                }

                _isLoading.value = false
            }
        }
    }
}