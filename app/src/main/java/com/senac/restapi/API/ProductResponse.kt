package com.senac.restapi.API

import com.senac.restapi.Model.Product

data class ProductResponse(

    val products: List<Product>,
    val total: Int,
    val skip: Int,
    val limit: Int
)
