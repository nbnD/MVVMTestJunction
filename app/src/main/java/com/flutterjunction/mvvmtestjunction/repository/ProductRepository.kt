package com.flutterjunction.mvvmtestjunction.repository

import com.flutterjunction.mvvmtestjunction.NetworkResult
import com.flutterjunction.mvvmtestjunction.api.ProductsAPI
import com.flutterjunction.mvvmtestjunction.models.ProductListItem

class ProductRepository(private val productsAPI: ProductsAPI) {

    suspend fun getProducts(): NetworkResult<List<ProductListItem>> {
        val response = productsAPI.getProducts()
        return if (response.isSuccessful) {
            val responseBody = response.body()
            if (responseBody != null) {
                NetworkResult.Success(responseBody)
            } else {
                NetworkResult.Error("Something went wrong")
            }
        } else {
            NetworkResult.Error("Something went wrong")
        }
    }
}