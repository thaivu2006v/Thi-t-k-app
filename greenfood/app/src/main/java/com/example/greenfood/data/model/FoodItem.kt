package com.example.greenfood.data.model

data class FoodItem(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val originalPrice: Double? = null,
    val rating: Double,
    val reviewCount: Int,
    val prepTimeMinutes: Int,
    val calories: Int,
    val categoryId: String,
    val emoji: String,
    val isPopular: Boolean = false,
    val isFavorite: Boolean = false,
    val tags: List<String> = emptyList(),
    val sizes: List<FoodSize> = SizePresets.foodSizes,
    val toppings: List<FoodTopping> = emptyList(),
    val iceOptions: List<String> = emptyList()
)

data class FoodSize(
    val name: String,
    val extraPrice: Double
)

data class FoodTopping(
    val name: String,
    val extraPrice: Double
)

// Standard Size Presets (3 Sizes)
object SizePresets {
    val drinkSizes = listOf(
        FoodSize("Nhỏ (350ml)", 0.0),
        FoodSize("Vừa (500ml)", 5000.0),
        FoodSize("Lớn (700ml)", 10000.0)
    )

    val foodSizes = listOf(
        FoodSize("Tiêu Chuẩn (Vừa)", 0.0),
        FoodSize("Gấp Đôi (Lớn)", 15000.0),
        FoodSize("Khổng Lồ (Jumbo)", 25000.0)
    )

    val waterSizes = listOf(
        FoodSize("Chai 350ml", 0.0),
        FoodSize("Chai 500ml", 3000.0),
        FoodSize("Chai 1.5L", 8000.0)
    )
}

// Standard Topping Presets
object ToppingPresets {
    val burgerToppings = listOf(
        FoodTopping("Thêm rau xà lách tươi", 5000.0),
        FoodTopping("Thêm hành tây nướng caramel", 5000.0),
        FoodTopping("Thêm 1 miếng thịt bò Angus", 25000.0),
        FoodTopping("Thêm phô mai Mozzarella / Cheddar", 10000.0),
        FoodTopping("Thêm trứng ốp la", 8000.0),
        FoodTopping("Thêm dưa leo ngâm chua", 5000.0),
        FoodTopping("Thêm sốt bơ tỏi đặc biệt", 5000.0)
    )

    val saladToppings = listOf(
        FoodTopping("Thêm bơ tươi chín mọng", 12000.0),
        FoodTopping("Thêm ức gà nướng thảo mộc", 15000.0),
        FoodTopping("Thêm tôm sú nướng bơ", 20000.0),
        FoodTopping("Rắc hạt điều giòn tan", 8000.0),
        FoodTopping("Sốt mè rang thêm", 5000.0)
    )

    val teaToppings = listOf(
        FoodTopping("Trân châu đen dẻo quánh", 8000.0),
        FoodTopping("Thạch dâu tây tươi mát", 8000.0),
        FoodTopping("Thạch sương sáo giòn", 5000.0),
        FoodTopping("Kem cheese béo ngậy", 10000.0),
        FoodTopping("Pudding trứng mịn màng", 8000.0),
        FoodTopping("Hạt chia ngâm nước dừa", 5000.0)
    )

    val drinkIceOptions = listOf("🧊 Đá riêng", "🚫 Không đá", "🧊 Đá chung")
}
