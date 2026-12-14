package com.android.ecommerce.data.product.repository

import com.android.ecommerce.data.product.model.Product

interface ProductRepository {
    suspend fun getProducts(): Result<List<Product>>
}
