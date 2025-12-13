package com.example.smartshop.data

import com.example.smartshop.R

object InitialProducts {
    fun list(): List<Product> = listOf(
        Product(name = "Carottes bio (1 kg)", quantity = 20, price = 2.5, imageResId = R.drawable.carrots),
        Product(name = "Tomates (1 kg)", quantity = 15, price = 3.0),
        Product(name = "Lait demi-écrémé (1L)", quantity = 30, price = 1.2),
        Product(name = "Pain complet", quantity = 25, price = 0.8),
        Product(name = "Œufs (boîte de 12)", quantity = 10, price = 3.5),
        Product(name = "Haricots rouges en conserve (400g)", quantity = 18, price = 1.1),
        Product(name = "Maïs doux en conserve (300g)", quantity = 22, price = 1.0),
        Product(name = "Thon à l'huile (160g)", quantity = 16, price = 2.3),
        Product(name = "Sardines en conserve (125g)", quantity = 20, price = 1.8),
        Product(name = "Soupe de légumes (bocal 500ml)", quantity = 12, price = 2.9),
        Product(name = "Chips nature (150g)", quantity = 25, price = 1.5),
        Product(name = "Biscuits au chocolat (200g)", quantity = 30, price = 2.0),
        Product(name = "Barres céréalières (pack de 6)", quantity = 18, price = 2.6),
        Product(name = "Eau minérale (1.5L)", quantity = 40, price = 0.6),
        Product(name = "Soda cola (1L)", quantity = 20, price = 1.3),
        Product(name = "Jus d'orange (1L)", quantity = 22, price = 2.1),
        Product(name = "Pizza surgelée", quantity = 12, price = 4.5),
        Product(name = "Frites surgelées (1kg)", quantity = 15, price = 2.7),
        Product(name = "Liquide vaisselle (500ml)", quantity = 20, price = 1.9),
        Product(name = "Essuie-tout (rouleau)", quantity = 18, price = 1.4),
        Product(name = "Shampooing (250ml)", quantity = 15, price = 3.8),
        Product(name = "Savon (100g)", quantity = 25, price = 0.9)
    )
}
