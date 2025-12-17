package com.example.smartshop.data

import kotlinx.coroutines.flow.Flow

class ProductRepository(private val dao: ProductDao) {

    val products: Flow<List<Product>> = dao.getAll()
    suspend fun count() = dao.count()

    suspend fun add(product: Product) = dao.insert(product)
    suspend fun update(product: Product) = dao.update(product)
    suspend fun delete(product: Product) = dao.delete(product)
}
