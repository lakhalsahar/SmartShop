package com.example.smartshop.data

import com.example.smartshop.R

object ProductRepository {

    fun getInitialProducts(): List<Product> = listOf(
        Product(id = 1, name = "Carottes bio (1 kg)", quantity = 20, price = 2.5, imageResId = R.drawable.carrots),
        Product(id = 2, name = "Tomates (1 kg)", quantity = 15, price = 3.0),
        Product(id = 3, name = "Lait demi-écrémé (1L)", quantity = 30, price = 1.2),
        Product(id = 4, name = "Pain complet", quantity = 25, price = 0.8),
        Product(id = 5, name = "Œufs (boîte de 12)", quantity = 10, price = 3.5),
        Product(id = 6, name = "Haricots rouges en conserve (400g)", quantity = 18, price = 1.1),
        Product(id = 7, name = "Maïs doux en conserve (300g)", quantity = 22, price = 1.0),
        Product(id = 8, name = "Thon à l'huile (160g)", quantity = 16, price = 2.3),
        Product(id = 9, name = "Sardines en conserve (125g)", quantity = 20, price = 1.8),
        Product(id = 10, name = "Soupe de légumes (bocal 500ml)", quantity = 12, price = 2.9),
        Product(id = 11, name = "Chips nature (150g)", quantity = 25, price = 1.5),
        Product(id = 12, name = "Biscuits au chocolat (200g)", quantity = 30, price = 2.0),
        Product(id = 13, name = "Barres céréalières (pack de 6)", quantity = 18, price = 2.6),
        Product(id = 14, name = "Eau minérale (1.5L)", quantity = 40, price = 0.6),
        Product(id = 15, name = "Soda cola (1L)", quantity = 20, price = 1.3),
        Product(id = 16, name = "Jus d'orange (1L)", quantity = 22, price = 2.1),
        Product(id = 17, name = "Pizza surgelée", quantity = 12, price = 4.5),
        Product(id = 18, name = "Frites surgelées (1kg)", quantity = 15, price = 2.7),
        Product(id = 19, name = "Liquide vaisselle (500ml)", quantity = 20, price = 1.9),
        Product(id = 20, name = "Essuie-tout (rouleau)", quantity = 18, price = 1.4),
        Product(id = 21, name = "Shampooing (250ml)", quantity = 15, price = 3.8),
        Product(id = 22, name = "Savon (100g)", quantity = 25, price = 0.9)
    )

}
