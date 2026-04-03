package com.senac.restapi.API

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    private val URL = "https://dummyjson.com/"

    val retrofit: Retrofit by lazy {  //so vai ser estabelecido a ser invocado
        Retrofit.Builder()
            .baseUrl(URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val productApi : ProductApi by lazy {
        retrofit.create(ProductApi::class.java)
    }
}