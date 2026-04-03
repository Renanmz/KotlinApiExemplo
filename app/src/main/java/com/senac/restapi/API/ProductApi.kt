package com.senac.restapi.API

import retrofit2.http.GET

interface ProductApi {

    @GET("products")   //  endpoint /products
    suspend fun getProducts(): ProductResponse   //Retornar uma lista de produtos


}