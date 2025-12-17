package com.example.smartshop.ui.theme

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartshop.data.AppDatabase
import com.example.smartshop.data.Product
import com.example.smartshop.data.ProductRepository
import com.example.smartshop.data.InitialProducts
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProductViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = ProductRepository(
        AppDatabase.getInstance(app).productDao()
    )

    val products = repo.products.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        emptyList()
    )

    fun seedIfEmpty() {
        viewModelScope.launch {
            if (repo.count() == 0) {
                InitialProducts.list().forEach { repo.add(it.copy(id = 0)) }
            }
        }
    }


    fun add(product: Product) {
        viewModelScope.launch { repo.add(product) }
    }

    fun delete(product: Product) {
        viewModelScope.launch { repo.delete(product) }
    }
    fun update(product: Product) {
        viewModelScope.launch { repo.update(product) }
    }

}
