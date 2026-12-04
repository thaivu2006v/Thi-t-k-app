package com.example.greenfood.data.model

data class CartItem(
    val foodItem: FoodItem,
    val quantity: Int = 1,
    val selectedSize: FoodSize = foodItem.sizes.firstOrNull() ?: FoodSize("Tiêu chuẩn", 0.0),
    val selectedToppings: List<FoodTopping> = emptyList(),
    val note: String = ""
) {
    val unitPrice: Double
        get() = foodItem.price + selectedSize.extraPrice + selectedToppings.sumOf { it.extraPrice }

    val totalPrice: Double
        get() = unitPrice * quantity
}
