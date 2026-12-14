package com.android.ecommerce.data.product.repository

import com.android.ecommerce.data.product.model.Product
import com.android.ecommerce.data.product.source.ProductApiService
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val apiService: ProductApiService
) : ProductRepository {
    override suspend fun getProducts(): Result<List<Product>> {
        return try {
            val response = apiService.getProducts()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
