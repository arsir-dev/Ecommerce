package com.android.ecommerce.data.product.source

import com.android.ecommerce.data.product.model.Product
import retrofit2.http.GET

interface ProductApiService {
    @GET("products")
    suspend fun getProducts(): List<Product>
}
