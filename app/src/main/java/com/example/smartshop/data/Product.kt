package com.example.smartshop.data

import androidx.annotation.DrawableRes

data class Product(
    val id: Long,
    val name: String,
    val quantity: Int,
    val price: Double,
    @DrawableRes val imageResId: Int? = null
) {
    val totalValue: Double
        get() = quantity * price
}
